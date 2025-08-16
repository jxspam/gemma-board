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
import com.clipboardai.utils.ClipboardEventBus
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
                    // Get the actual source app package name
                    val sourceApp = getSourceAppName()
                    serviceScope.launch(Dispatchers.IO) {
                        processClipboardText(text, sourceApp)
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
                Log.d(TAG, "Text already exists, updating access count...")
                withContext(Dispatchers.IO) {
                    database.clipboardDao().incrementAccessCount(existing.id, Date())
                }
                // Still show notification for re-copied item
                withContext(Dispatchers.Main) {
                    updateNotification("Re-captured: ${existing.category.name} (accessed ${existing.accessCount + 1} times)")
                }
                return
            }
            
            // Smart categorization
            val category = when {
                // URL detection
                text.contains("http", ignoreCase = true) || 
                text.contains("www.", ignoreCase = true) || 
                text.matches(Regex(".*\\.(com|org|net|edu|gov|io|co|uk|ca|au|de|fr|jp|cn|in|br|mx|ru|it|es|nl|se|no|fi|dk|pl|kr|tw|hk|sg|my|th|vn|id|ph|nz|za|ar|cl|pe|co\\.uk|com\\.au)\\b.*", RegexOption.IGNORE_CASE)) -> ClipboardCategory.LINK
                
                // Financial detection (credit cards, amounts, etc)
                text.matches(Regex(".*\\d{4}[\\s-]?\\d{4}[\\s-]?\\d{4}[\\s-]?\\d{4}.*")) || 
                text.matches(Regex(".*\\$\\s?\\d+.*")) || 
                text.matches(Regex(".*\\d+\\.\\d{2}\\s?(USD|EUR|GBP|CAD|AUD|JPY|CNY|INR).*", RegexOption.IGNORE_CASE)) -> ClipboardCategory.FINANCIAL
                
                // Code detection
                text.contains("function") || text.contains("class") || 
                text.contains("import") || text.contains("export") || 
                text.contains("{") && text.contains("}") ||
                text.contains("def ") || text.contains("public ") || 
                text.contains("private ") || text.contains("const ") -> ClipboardCategory.CODE
                
                // Schedule/Date detection
                text.contains(Regex("\\b\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}\\b")) ||
                text.contains(Regex("\\b(monday|tuesday|wednesday|thursday|friday|saturday|sunday|jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)\\b", RegexOption.IGNORE_CASE)) ||
                text.contains(Regex("\\b\\d{1,2}:\\d{2}\\s?(am|pm)?\\b", RegexOption.IGNORE_CASE)) -> ClipboardCategory.SCHEDULE
                
                // Contact detection (only if it looks like contact info, not just any email)
                (text.contains("@") && (
                    text.contains(Regex("\\b(phone|tel|mobile|cell|contact|email|mail)\\b", RegexOption.IGNORE_CASE)) ||
                    text.contains(Regex("\\+?\\d{1,3}[\\s.-]?\\(?\\d{1,4}\\)?[\\s.-]?\\d{1,4}[\\s.-]?\\d{1,4}")) ||
                    text.split("\\s+".toRegex()).size <= 5 // Short text with email is likely contact
                )) -> ClipboardCategory.CONTACT
                
                // If contains email but doesn't look like contact info, check for password patterns
                text.contains("@") && (
                    text.contains(Regex("\\b(password|pwd|pass|login|signin|credential)\\b", RegexOption.IGNORE_CASE)) ||
                    text.length > 50 // Long text with email is likely credentials or general text
                ) -> ClipboardCategory.GENERAL
                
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
            val newItemId = withContext(Dispatchers.IO) {
                database.clipboardDao().insert(entity)
            }
            
            val processingTime = System.currentTimeMillis() - startTime
            Log.d(TAG, "Saved in ${processingTime}ms: $category with ID: $newItemId")
            
            // Emit event for real-time UI update
            ClipboardEventBus.emit(ClipboardEventBus.Event.ItemAdded(newItemId))
            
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
    
    private fun getSourceAppName(): String {
        try {
            // Note: primaryClipSource is not available in current API level
            // Skipping this check
            // Try UsageStatsManager first for better accuracy
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
                val usageStatsManager = getSystemService(Context.USAGE_STATS_SERVICE) as? android.app.usage.UsageStatsManager
                if (usageStatsManager != null) {
                    val endTime = System.currentTimeMillis()
                    val beginTime = endTime - 10000 // Last 10 seconds
                    val usageEvents = usageStatsManager.queryEvents(beginTime, endTime)
                    
                    var lastAppPackage: String? = null
                    while (usageEvents.hasNextEvent()) {
                        val event = android.app.usage.UsageEvents.Event()
                        usageEvents.getNextEvent(event)
                        if (event.eventType == android.app.usage.UsageEvents.Event.ACTIVITY_RESUMED ||
                            event.eventType == android.app.usage.UsageEvents.Event.MOVE_TO_FOREGROUND) {
                            // Skip our own app
                            if (!event.packageName.contains("clipboardai")) {
                                lastAppPackage = event.packageName
                            }
                        }
                    }
                    
                    if (!lastAppPackage.isNullOrEmpty()) {
                        return try {
                            val appInfo = packageManager.getApplicationInfo(lastAppPackage, 0)
                            val appName = packageManager.getApplicationLabel(appInfo).toString()
                            Log.d(TAG, "Source app detected: $appName ($lastAppPackage)")
                            appName
                        } catch (e: Exception) {
                            formatPackageName(lastAppPackage)
                        }
                    }
                }
            }
            
            // Fallback to ActivityManager
            val activityManager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                // Try getAppTasks for newer versions
                val appTasks = activityManager.appTasks
                if (appTasks.isNotEmpty()) {
                    val recentTaskInfo = appTasks[0].taskInfo
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        recentTaskInfo.topActivity?.packageName?.let { pkgName ->
                            if (!pkgName.contains("clipboardai")) {
                                return getAppNameFromPackage(pkgName)
                            }
                        }
                    }
                }
            }
            
            // Last resort - deprecated but sometimes works
            @Suppress("DEPRECATION")
            val tasks = activityManager.getRunningTasks(5)
            for (task in tasks) {
                val packageName = task.topActivity?.packageName
                if (!packageName.isNullOrEmpty() && !packageName.contains("clipboardai")) {
                    return getAppNameFromPackage(packageName)
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error getting source app", e)
        }
        return "Unknown"
    }
    
    private fun getAppNameFromPackage(packageName: String): String {
        return try {
            val appInfo = packageManager.getApplicationInfo(packageName, 0)
            packageManager.getApplicationLabel(appInfo).toString()
        } catch (e: Exception) {
            formatPackageName(packageName)
        }
    }
    
    private fun formatPackageName(packageName: String): String {
        // Better formatting for package names
        return when {
            // Samsung apps
            packageName.contains("samsung.notes") -> "Samsung Notes"
            packageName.contains("samsung.editor") -> "Samsung Notes"
            
            // Microsoft apps
            packageName.contains("microsoft.office.outlook") -> "Outlook"
            packageName.contains("com.microsoft.office.outlook") -> "Outlook"
            packageName.contains("outlook") -> "Outlook"
            packageName.contains("microsoft.office.excel") -> "Excel"
            packageName.contains("microsoft.office.word") -> "Word"
            packageName.contains("microsoft.teams") -> "Microsoft Teams"
            
            // Google apps
            packageName.contains("google.android.apps.docs.editors.sheets") -> "Google Sheets"
            packageName.contains("google.android.apps.docs.editors.docs") -> "Google Docs"
            packageName.contains("google.android.apps.docs") -> "Google Drive"
            packageName.contains("android.apps.docs") -> "Google Apps"
            packageName.contains("com.google.android.gm") -> "Gmail"
            packageName.contains("google.android.keep") -> "Google Keep"
            
            // Social media
            packageName.contains("linkedin") -> "LinkedIn"
            packageName.contains("instagram") -> "Instagram"
            packageName.contains("whatsapp") -> "WhatsApp"
            packageName.contains("telegram") -> "Telegram"
            packageName.contains("twitter") -> "Twitter"
            packageName.contains("facebook") -> "Facebook"
            packageName.contains("youtube") -> "YouTube"
            packageName.contains("discord") -> "Discord"
            packageName.contains("slack") -> "Slack"
            
            // Browsers
            packageName.contains("chrome") -> "Chrome"
            packageName.contains("firefox") -> "Firefox"
            packageName.contains("opera") -> "Opera"
            packageName.contains("brave") -> "Brave"
            packageName.contains("samsung.internet") -> "Samsung Internet"
            
            // HTML viewer and system apps
            packageName.contains("android.htmlviewer") -> "Web Content"
            packageName.contains("htmlviewer") -> "Web Content"
            packageName.contains("webview") -> "Web View"
            
            // Default formatting
            else -> packageName.substringAfterLast(".").replaceFirstChar { it.uppercase() }
        }
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "onStartCommand - ensuring service stays alive")
        // START_STICKY ensures the service restarts if killed
        return START_STICKY
    }
    
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Service onDestroy - will restart automatically")
        
        clipboardListener?.let {
            clipboardManager.removePrimaryClipChangedListener(it)
        }
        
        serviceScope.cancel()
        
        // Schedule restart using alarm manager for better persistence
        val restartIntent = Intent(this, ClipboardMonitorService::class.java)
        val pendingIntent = PendingIntent.getService(
            this, 1, restartIntent,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
            } else {
                PendingIntent.FLAG_ONE_SHOT
            }
        )
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.set(
            AlarmManager.RTC_WAKEUP,
            System.currentTimeMillis() + 1000, // Restart after 1 second
            pendingIntent
        )
    }
}
