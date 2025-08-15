package com.clipboardai.data

import android.content.Context
import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import com.google.gson.Gson
import java.util.Date

@Database(
    entities = [ClipboardEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class ClipboardDatabase : RoomDatabase() {
    
    abstract fun clipboardDao(): ClipboardDao
    
    companion object {
        @Volatile
        private var INSTANCE: ClipboardDatabase? = null
        
        fun getInstance(context: Context): ClipboardDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ClipboardDatabase::class.java,
                    "clipboard_database"
                )
                .addCallback(DatabaseCallback())
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
    
    class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            // Create FTS table for better search
            db.execSQL("""
                CREATE VIRTUAL TABLE IF NOT EXISTS clipboard_fts USING fts4(
                    content TEXT,
                    tokenize=porter
                )
            """)
        }
    }
}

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
    fun fromCategory(category: Category): String {
        return category.name
    }
    
    @TypeConverter
    fun toCategory(category: String): Category {
        return Category.valueOf(category)
    }
    
    @TypeConverter
    fun fromExtractedInfo(info: ExtractedInfo?): String? {
        return info?.let { gson.toJson(it) }
    }
    
    @TypeConverter
    fun toExtractedInfo(json: String?): ExtractedInfo? {
        return json?.let {
            gson.fromJson(it, ExtractedInfo::class.java)
        }
    }
}
