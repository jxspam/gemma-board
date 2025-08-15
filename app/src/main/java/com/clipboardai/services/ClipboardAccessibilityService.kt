package com.clipboardai.services

import android.accessibilityservice.AccessibilityService
import android.content.ClipboardManager
import android.content.Context
import android.view.accessibility.AccessibilityEvent
import com.clipboardai.ai.GemmaProcessor
import com.clipboardai.data.ClipboardDatabase
import com.clipboardai.data.ClipboardEntity
import com.google.gson.Gson
import kotlinx.coroutines.*
import java.security.MessageDigest
import java.util.Date

class ClipboardAccessibilityService : AccessibilityService() {
    
    private lateinit var clipboardManager: ClipboardManager
    private lateinit var database: ClipboardDatabase
    private lateinit var gemmaProcessor: GemmaProcessor
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    
    private var lastClipboardText: String? = null
    
    override fun onServiceConnected() {
        super.onServiceConnected()
        
        clipboardManager = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        database = ClipboardDatabase.getInstance(this)
        gemmaProcessor = GemmaProcessor(this)
        
        // Start monitoring clipboard
        startClipboardMonitoring()
        
        // TODO: Show notification that service is running
    }
    
    private fun startClipboardMonitoring() {
        clipboardManager.addPrimaryClipChangedListener {
            handleClipboardChange()
        }
    }
    
    private fun handleClipboardChange() {
        val clip = clipboardManager.primaryClip
        if (clip != null && clip.itemCount > 0) {
            val text = clip.getItemAt(0).text?.toString() ?: return
            
            // Skip if same as last
            if (text == lastClipboardText) return
            lastClipboardText = text
            
            // Get source app if possible
            val sourceApp = clip.description?.label?.toString()
            
            // Process in background
            serviceScope.launch {
                processClipboardText(text, sourceApp)
            }
        }
    }
    
    private suspend fun processClipboardText(text: String, sourceApp: String?) {
        try {
            // Generate hash for deduplication
            val hash = generateHash(text)
            
            // Check if already exists
            val existing = database.clipboardDao().findByHash(hash)
            if (existing != null) {
                // Update access count instead of creating duplicate
                database.clipboardDao().incrementAccessCount(existing.id, Date())
                return
            }
            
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
            
            // TODO: Show notification for sensitive items
            
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    private fun generateHash(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(text.toByteArray())
        return hashBytes.fold("") { str, it -> str + "%02x".format(it) }
    }
    
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Not needed for clipboard monitoring
    }
    
    override fun onInterrupt() {
        // Handle interruption
    }
    
    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
    }
}
