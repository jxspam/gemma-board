package com.clipboardai.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.google.gson.Gson
import java.util.Date

@Entity(tableName = "clipboard_items")
@TypeConverters(Converters::class)
data class ClipboardEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    // Core fields
    val rawText: String,
    val cleanedText: String,
    val textHash: String, // For deduplication
    
    // AI Classification
    val category: ClipboardCategory = ClipboardCategory.GENERAL,
    val categoryConfidence: Float,
    val subCategory: String? = null,
    
    // Extracted structured data (JSON)
    val extractedData: String? = null,
    val enrichedData: String? = null, // JSON string of enriched content
    val embedding: FloatArray? = null, // Text embedding for semantic search
    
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
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as ClipboardEntity

        if (id != other.id) return false
        if (textHash != other.textHash) return false
        if (embedding != null) {
            if (other.embedding == null) return false
            if (!embedding.contentEquals(other.embedding)) return false
        } else if (other.embedding != null) return false

        return true
    }

    override fun hashCode(): Int {
        var result = id.hashCode()
        result = 31 * result + textHash.hashCode()
        result = 31 * result + (embedding?.contentHashCode() ?: 0)
        return result
    }
}

/**
 * Type converters for Room database
 */
class Converters {
    private val gson = Gson()
    
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
    
    @TypeConverter
    fun fromCategory(category: ClipboardCategory): String {
        return category.name
    }
    
    @TypeConverter
    fun toCategory(categoryString: String): ClipboardCategory {
        return ClipboardCategory.fromString(categoryString)
    }
    
    @TypeConverter
    fun fromFloatArray(array: FloatArray?): String? {
        return array?.let { gson.toJson(it) }
    }
    
    @TypeConverter
    fun toFloatArray(json: String?): FloatArray? {
        return json?.let {
            gson.fromJson(it, FloatArray::class.java)
        }
    }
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
