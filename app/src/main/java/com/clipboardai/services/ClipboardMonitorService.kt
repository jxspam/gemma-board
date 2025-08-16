package com.clipboardai.services

import android.app.*
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.clipboardai.MainActivity
import com.clipboardai.R
import com.clipboardai.ai.GemmaProcessor
import com.clipboardai.data.ClipboardCategory
import com.clipboardai.data.ClipboardDatabase
import com.clipboardai.data.ClipboardEntity
import com.google.gson.Gson
import kotlinx.coroutines.*
import java.security.MessageDigest
import java.util.Date

class ClipboardMonitorService : Service() {
    
    companion object {
        private const val TAG = "ClipboardMonitor"
        private const val CHANNEL_ID = "clipboard_monitor_channel"
        private const val NOTIFICATION_ID = 1001
    }
    
    private lateinit var clipboardManager: ClipboardManager
    private lateinit var database: ClipboardDatabase
    private lateinit var gemmaProcessor: GemmaProcessor
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    
    private var lastClipboardText: String? = null
    private var clipboardListener: ClipboardManager.OnPrimaryClipChangedListener? = null
    
    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Service onCreate")
        
        try {
            clipboardManager = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            database = ClipboardDatabase.getInstance(this)
            gemmaProcessor = GemmaProcessor(this)
            
            createNotificationChannel()
            startForeground(NOTIFICATION_ID, createNotification())
            
            startClipboardMonitoring()
            
            Log.d(TAG, "Service initialized successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate", e)
        }
    }
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Clipboard Monitor",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Monitors clipboard for AI processing"
                setShowBadge(false)
            }
            
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager?.createNotificationChannel(channel)
        }
    }
    
    private fun createNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            } else {
                PendingIntent.FLAG_UPDATE_CURRENT
            }
        )
        
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Gemma Board")
            .setContentText("Monitoring clipboard...")
            .setSmallIcon(android.R.drawable.ic_menu_manage)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .build()
    }
    
    private fun startClipboardMonitoring() {
        Log.d(TAG, "Starting clipboard monitoring")
        
        clipboardListener = ClipboardManager.OnPrimaryClipChangedListener {
            Log.d(TAG, "Clipboard changed!")
            handleClipboardChange()
        }
        
        clipboardListener?.let {
            clipboardManager.addPrimaryClipChangedListener(it)
            Log.d(TAG, "Listener registered")
        }
        
        // Check current clipboard
        handleClipboardChange()
    }
    
    private fun handleClipboardChange() {
        try {
            val clip = clipboardManager.primaryClip
            if (clip != null && clip.itemCount > 0) {
                val item = clip.getItemAt(0)
                val text = item.text?.toString()
                
                if (!text.isNullOrEmpty() && text != lastClipboardText) {
                    lastClipboardText = text
                    Log.d(TAG, "New clipboard text: ${text.take(50)}...")
                    
                    // Process immediately for faster response
                    serviceScope.launch(Dispatchers.IO) {
                        processClipboardText(text, clip.description?.label?.toString())
                    }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error handling clipboard", e)
        }
    }
    
    private suspend fun processClipboardText(text: String, sourceApp: String?) {
        val startTime = System.currentTimeMillis()
        try {
            Log.d(TAG, "Processing text immediately...")
            
            val hash = generateHash(text)
            
            // Quick check if already exists
            val existing = withContext(Dispatchers.IO) {
                database.clipboardDao().findByHash(hash)
            }
            
            if (existing != null) {
                Log.d(TAG, "Text already exists, updating...")
                withContext(Dispatchers.IO) {
                    database.clipboardDao().incrementAccessCount(existing.id, Date())
                }
                return
            }
            
            // Fast categorization
            val category = when {
                text.contains("http", ignoreCase = true) || text.contains("www.", ignoreCase = true) -> ClipboardCategory.LINK
                text.contains("@") -> ClipboardCategory.CONTACT
                text.matches(Regex(".*\\d{4}[\\s-]?\\d{4}[\\s-]?\\d{4}[\\s-]?\\d{4}.*")) -> ClipboardCategory.FINANCIAL
                text.contains(Regex("\\b\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}\\b")) -> ClipboardCategory.SCHEDULE
                else -> ClipboardCategory.GENERAL
            }
            
            // Create entity quickly
            val entity = ClipboardEntity(
                rawText = text,
                cleanedText = text.trim().take(5000), // Limit for performance
                textHash = hash,
                category = category,
                categoryConfidence = 0.9f,
                extractedData = "{}",
                sourceApp = sourceApp ?: "Unknown",
                timestamp = Date(),
                isSensitive = category == ClipboardCategory.FINANCIAL,
                searchTokens = text.lowercase().take(500),
                autoDeleteAt = null
            )
            
            // Fast database insert
            withContext(Dispatchers.IO) {
                database.clipboardDao().insert(entity)
            }
            
            val processingTime = System.currentTimeMillis() - startTime
            Log.d(TAG, "Saved in ${processingTime}ms: $category")
            
            // Quick UI feedback
            withContext(Dispatchers.Main) {
                updateNotification("Captured: $category")
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "Error processing text", e)
        }
    }
    
    private fun updateNotification(text: String) {
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Gemma Board Active")
            .setContentText(text)
            .setSmallIcon(android.R.drawable.ic_menu_manage)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .build()
        
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager?.notify(NOTIFICATION_ID, notification)
    }
    
    private fun generateHash(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(text.toByteArray())
        return hashBytes.fold("") { str, it -> str + "%02x".format(it) }
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "onStartCommand")
        return START_STICKY
    }
    
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Service onDestroy")
        
        clipboardListener?.let {
            clipboardManager.removePrimaryClipChangedListener(it)
        }
        
        serviceScope.cancel()
    }
}
