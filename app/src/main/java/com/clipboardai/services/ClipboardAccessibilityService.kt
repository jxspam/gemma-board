package com.clipboardai.services

import android.accessibilityservice.AccessibilityService
import android.content.ClipboardManager
import android.content.Context
import android.view.accessibility.AccessibilityEvent
import android.util.Log
import android.widget.Toast
import com.clipboardai.ai.GemmaProcessor
import com.clipboardai.data.ClipboardDatabase
import com.clipboardai.data.ClipboardEntity
import com.google.gson.Gson
import kotlinx.coroutines.*
import java.security.MessageDigest
import java.util.Date

class ClipboardAccessibilityService : AccessibilityService() {
    
    companion object {
        private const val TAG = "ClipboardService"
    }
    
    private lateinit var clipboardManager: ClipboardManager
    private lateinit var database: ClipboardDatabase
    private lateinit var gemmaProcessor: GemmaProcessor
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    
    private var lastClipboardText: String? = null
    private var clipboardListener: ClipboardManager.OnPrimaryClipChangedListener? = null
    
    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.d(TAG, "Service connected")
        
        try {
            clipboardManager = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            database = ClipboardDatabase.getInstance(this)
            gemmaProcessor = GemmaProcessor(this)
            
            // Start monitoring clipboard
            startClipboardMonitoring()
            
            // Show toast to confirm service is running
            serviceScope.launch(Dispatchers.Main) {
                Toast.makeText(this@ClipboardAccessibilityService, 
                    "Clipboard monitoring started", Toast.LENGTH_SHORT).show()
            }
            
            Log.d(TAG, "Clipboard monitoring initialized")
        } catch (e: Exception) {
            Log.e(TAG, "Error initializing service", e)
        }
    }
    
    private fun startClipboardMonitoring() {
        // Create the listener
        clipboardListener = ClipboardManager.OnPrimaryClipChangedListener {
            Log.d(TAG, "Clipboard changed detected")
            handleClipboardChange()
        }
        
        // Add the listener
        clipboardListener?.let {
            clipboardManager.addPrimaryClipChangedListener(it)
            Log.d(TAG, "Clipboard listener registered")
        }
        
        // Check current clipboard content immediately
        handleClipboardChange()
    }
    
    private fun handleClipboardChange() {
        try {
            val clip = clipboardManager.primaryClip
            Log.d(TAG, "Checking clipboard: has clip = ${clip != null}, item count = ${clip?.itemCount ?: 0}")
            
            if (clip != null && clip.itemCount > 0) {
                val item = clip.getItemAt(0)
                val text = item.text?.toString()
                
                if (text.isNullOrEmpty()) {
                    Log.d(TAG, "Clipboard text is empty or null")
                    return
                }
                
                Log.d(TAG, "Clipboard text: ${text.take(50)}...")
                
                // Skip if same as last
                if (text == lastClipboardText) {
                    Log.d(TAG, "Skipping duplicate text")
                    return
                }
                lastClipboardText = text
                
                // Get source app if possible
                val sourceApp = clip.description?.label?.toString()
                Log.d(TAG, "Source app: $sourceApp")
                
                // Show toast for debugging
                serviceScope.launch(Dispatchers.Main) {
                    Toast.makeText(this@ClipboardAccessibilityService, 
                        "Captured: ${text.take(30)}...", Toast.LENGTH_SHORT).show()
                }
                
                // Process in background
                serviceScope.launch {
                    processClipboardText(text, sourceApp)
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error handling clipboard change", e)
        }
    }
    
    private suspend fun processClipboardText(text: String, sourceApp: String?) {
        try {
            Log.d(TAG, "Processing clipboard text: ${text.take(50)}...")
            
            // Generate hash for deduplication
            val hash = generateHash(text)
            
            // Check if already exists
            val existing = database.clipboardDao().findByHash(hash)
            if (existing != null) {
                Log.d(TAG, "Text already exists in database, updating access count")
                // Update access count instead of creating duplicate
                database.clipboardDao().incrementAccessCount(existing.id, Date())
                return
            }
            
            Log.d(TAG, "Processing with Gemma...")
            // Process with Gemma
            val processed = gemmaProcessor.processClipboardItem(text)
            
            // Create entity
            val entity = ClipboardEntity(
                rawText = text,
                cleanedText = processed.cleanedText,
                textHash = hash,
                category = processed.category.category,
                categoryConfidence = processed.category.confidence,
                extractedData = Gson().toJson(processed.extractedInfo),
                sourceApp = sourceApp,
                timestamp = Date(),
                isSensitive = processed.isSensitive,
                searchTokens = processed.searchTokens,
                autoDeleteAt = if (processed.isSensitive) {
                    Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000) // 24 hours
                } else null
            )
            
            // Save to database
            database.clipboardDao().insert(entity)
            Log.d(TAG, "Saved to database: category=${processed.category.category}")
            
            // Show notification for debugging
            withContext(Dispatchers.Main) {
                Toast.makeText(this@ClipboardAccessibilityService, 
                    "Saved: ${processed.category.category}", Toast.LENGTH_SHORT).show()
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "Error processing clipboard text", e)
            e.printStackTrace()
        }
    }
    
    private fun generateHash(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(text.toByteArray())
        return hashBytes.fold("") { str, it -> str + "%02x".format(it) }
    }
    
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // We can also detect clipboard changes through accessibility events
        // This acts as a backup method
        if (event?.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_SELECTION_CHANGED ||
            event?.eventType == AccessibilityEvent.TYPE_VIEW_CLICKED) {
            // Check clipboard when user interacts with text
            handleClipboardChange()
        }
    }
    
    override fun onInterrupt() {
        Log.d(TAG, "Service interrupted")
    }
    
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Service destroyed")
        
        // Remove clipboard listener
        clipboardListener?.let {
            clipboardManager.removePrimaryClipChangedListener(it)
        }
        
        serviceScope.cancel()
    }
}
