package com.clipboardai

import android.app.Application
import com.clipboardai.ai.GemmaModel
import com.clipboardai.data.ClipboardDatabase
import com.clipboardai.repository.ClipboardRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class GemmaApplication : Application() {
    
    // Application scope for background tasks
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    
    // Singleton instances
    lateinit var gemmaModel: GemmaModel
        private set
    
    lateinit var database: ClipboardDatabase
        private set
    
    lateinit var repository: ClipboardRepository
        private set
    
    override fun onCreate() {
        super.onCreate()
        instance = this
        
        // Initialize database
        database = ClipboardDatabase.getInstance(this)
        
        // Initialize repository
        repository = ClipboardRepository(database.clipboardDao())
        
        // Initialize Gemma model in background
        applicationScope.launch {
            try {
                gemmaModel = GemmaModel.getInstance(this@GemmaApplication)
                gemmaModel.initialize()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    
    companion object {
        @Volatile
        private var instance: GemmaApplication? = null
        
        fun getInstance(): GemmaApplication {
            return instance ?: throw IllegalStateException("Application not initialized")
        }
    }
}
