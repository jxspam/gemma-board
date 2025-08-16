package com.clipboardai.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface ClipboardDao {
    
    // Insert operations
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: ClipboardEntity): Long
    
    @Update
    suspend fun update(item: ClipboardEntity)
    
    // Query operations
    @Query("SELECT * FROM clipboard_items ORDER BY timestamp DESC")
    fun getAllItems(): Flow<List<ClipboardEntity>>
    
    @Query("SELECT * FROM clipboard_items WHERE category = :category ORDER BY timestamp DESC")
    fun getItemsByCategory(category: ClipboardCategory): Flow<List<ClipboardEntity>>
    
    @Query("SELECT * FROM clipboard_items WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavorites(): Flow<List<ClipboardEntity>>
    
    @Query("SELECT * FROM clipboard_items WHERE isPinned = 1 ORDER BY timestamp DESC")
    fun getPinnedItems(): Flow<List<ClipboardEntity>>
    
    @Query("""
        SELECT * FROM clipboard_items 
        WHERE searchTokens LIKE '%' || :query || '%' 
        OR cleanedText LIKE '%' || :query || '%'
        ORDER BY timestamp DESC
    """)
    fun searchItems(query: String): Flow<List<ClipboardEntity>>
    
    @Query("SELECT * FROM clipboard_items WHERE textHash = :hash LIMIT 1")
    suspend fun findByHash(hash: String): ClipboardEntity?
    
    @Query("SELECT * FROM clipboard_items WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): ClipboardEntity?
    
    @Query("""
        SELECT * FROM clipboard_items 
        WHERE timestamp BETWEEN :startDate AND :endDate 
        ORDER BY timestamp DESC
    """)
    fun getItemsBetweenDates(startDate: Date, endDate: Date): Flow<List<ClipboardEntity>>
    
    @Query("SELECT * FROM clipboard_items WHERE isSensitive = 1")
    suspend fun getSensitiveItems(): List<ClipboardEntity>
    
    // Delete operations
    @Delete
    suspend fun delete(item: ClipboardEntity)
    
    @Query("DELETE FROM clipboard_items WHERE timestamp < :beforeDate AND isPinned = 0")
    suspend fun deleteOldItems(beforeDate: Date)
    
    @Query("DELETE FROM clipboard_items WHERE autoDeleteAt <= :now")
    suspend fun deleteExpiredItems(now: Date)
    
    // Statistics
    @Query("SELECT category, COUNT(*) as count FROM clipboard_items GROUP BY category")
    suspend fun getCategoryCounts(): List<CategoryCount>
    
    @Query("UPDATE clipboard_items SET accessCount = accessCount + 1, lastAccessedAt = :now WHERE id = :id")
    suspend fun incrementAccessCount(id: Long, now: Date)
    
    @Query("SELECT * FROM clipboard_items WHERE id = :id")
    fun getItemById(id: Long): Flow<ClipboardEntity?>
    
    @Query("""
        SELECT * FROM clipboard_items 
        WHERE rawText LIKE :query OR cleanedText LIKE :query
        ORDER BY timestamp DESC
    """)
    suspend fun searchByText(query: String): List<ClipboardEntity>
}

data class CategoryCount(
    val category: ClipboardCategory,
    val count: Int
)
