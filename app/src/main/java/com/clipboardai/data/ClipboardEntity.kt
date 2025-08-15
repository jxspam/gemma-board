package com.clipboardai.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.util.Date

@Entity(tableName = "clipboard_items")
data class ClipboardEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    // Core fields
    val rawText: String,
    val cleanedText: String,
    val textHash: String, // For deduplication
    
    // AI Classification
    val category: Category,
    val categoryConfidence: Float,
    val subCategory: String? = null,
    
    // Extracted structured data (JSON)
    val extractedData: String? = null,
    
    // Metadata
    val sourceApp: String? = null,
    val timestamp: Date,
    val lastAccessedAt: Date? = null,
    val accessCount: Int = 0,
    
    // User interaction
    val isFavorite: Boolean = false,
    val isPinned: Boolean = false,
    val userNote: String? = null,
    
    // Security
    val isSensitive: Boolean = false,
    val autoDeleteAt: Date? = null,
    
    // Search optimization
    val searchTokens: String? = null // Space-separated tokens for FTS
)

enum class Category {
    CONTACT,    // Phone, email, social handles
    ADDRESS,    // Physical locations, GPS
    LINK,       // URLs, websites
    CODE,       // OTP, passwords, tracking numbers
    MESSAGE,    // Notes, drafts, quotes
    FINANCIAL,  // Prices, account numbers, transactions
    SCHEDULE,   // Dates, times, appointments
    IDENTITY,   // IDs, passports, licenses
    PRODUCT,    // Items, models, shopping
    GENERAL     // Uncategorized
}

// Data class for extracted structured information
data class ExtractedInfo(
    val phones: List<String> = emptyList(),
    val emails: List<String> = emptyList(),
    val urls: List<String> = emptyList(),
    val addresses: List<String> = emptyList(),
    val dates: List<String> = emptyList(),
    val times: List<String> = emptyList(),
    val prices: List<String> = emptyList(),
    val codes: List<String> = emptyList(),
    val names: List<String> = emptyList(),
    val numbers: List<String> = emptyList()
)
