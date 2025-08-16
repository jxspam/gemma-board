package com.clipboardai

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.compose.setContent
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.FragmentActivity
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.clipboardai.ai.GemmaModel
import com.clipboardai.data.ClipboardDatabase
import com.clipboardai.navigation.AppNavigation
import com.clipboardai.repository.ClipboardRepository
import com.clipboardai.services.TextEnrichmentService

class MainActivity : FragmentActivity() {
    
    // In a real app, these would be properly injected with Dagger/Hilt
    private lateinit var database: ClipboardDatabase
    private lateinit var clipboardRepository: ClipboardRepository
    private lateinit var gemmaModel: GemmaModel
    private lateinit var textEnrichmentService: TextEnrichmentService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize dependencies
        initializeDependencies()
        
        setContent {
            GemmaBoardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    AppNavigation(
                        navController = navController,
                        clipboardRepository = clipboardRepository,
                        gemmaModel = gemmaModel,
                        textEnrichmentService = textEnrichmentService
                    )
                }
            }
        }

        // Check and request accessibility service permission
        checkAccessibilityService()
        
        // Always ensure clipboard monitor service is running
        startClipboardMonitorService()
    }
    
    private fun initializeDependencies() {
        // Initialize Room database
        database = Room.databaseBuilder(
            applicationContext,
            ClipboardDatabase::class.java,
            "clipboard_database"
        ).build()
        
        // Initialize repository
        clipboardRepository = ClipboardRepository(database.clipboardDao())
        
        // Initialize AI models and services
        gemmaModel = GemmaModel.getInstance(this)
        textEnrichmentService = TextEnrichmentService(gemmaModel)
    }

    private fun checkAccessibilityService() {
        // Check if accessibility service is enabled
        val enabled = Settings.Secure.getString(
            contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        )?.contains(packageName) == true

        if (!enabled) {
            AlertDialog.Builder(this)
                .setTitle("Enable Accessibility Service")
                .setMessage("To monitor clipboard, please enable Gemma Board in Accessibility settings.")
                .setPositiveButton("Open Settings") { _, _ ->
                    startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                }
                .setNegativeButton("Later", null)
                .setCancelable(false)
                .show()
        }
        
        // Also check for Usage Stats permission for better app detection
        checkUsageStatsPermission()
    }
    
    private fun checkUsageStatsPermission() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            val appOps = getSystemService(Context.APP_OPS_SERVICE) as android.app.AppOpsManager
            val mode = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                appOps.unsafeCheckOpNoThrow(
                    android.app.AppOpsManager.OPSTR_GET_USAGE_STATS,
                    android.os.Process.myUid(),
                    packageName
                )
            } else {
                @Suppress("DEPRECATION")
                appOps.checkOpNoThrow(
                    android.app.AppOpsManager.OPSTR_GET_USAGE_STATS,
                    android.os.Process.myUid(),
                    packageName
                )
            }
            
            val granted = mode == android.app.AppOpsManager.MODE_ALLOWED
            
            if (!granted) {
                AlertDialog.Builder(this)
                    .setTitle("Enable Usage Access")
                    .setMessage("To accurately detect source apps (Samsung Notes, Outlook, LinkedIn, etc.), please grant Usage Access permission.")
                    .setPositiveButton("Grant Permission") { _, _ ->
                        startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
                    }
                    .setNegativeButton("Skip", null)
                    .show()
            }
        }
    }
    
    private fun startClipboardMonitorService() {
        val serviceIntent = Intent(this, com.clipboardai.services.ClipboardMonitorService::class.java)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent)
        } else {
            startService(serviceIntent)
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Clean up resources
        if (::database.isInitialized) {
            database.close()
        }
    }
}

@Composable
fun GemmaBoardTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    GemmaBoardTheme {
        Text("Gemma Board")
    }
}
