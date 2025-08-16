package com.clipboardai.repository

import com.clipboardai.data.ClipboardDao
import com.clipboardai.data.ClipboardEntity
import kotlinx.coroutines.flow.Flow
import java.util.Date

/**
 * Repository for clipboard data operations
 */
class ClipboardRepository(private val clipboardDao: ClipboardDao) {
    
    fun getAllItems(): Flow<List<ClipboardEntity>> = clipboardDao.getAllItems()
    
    fun getFavoriteItems(): Flow<List<ClipboardEntity>> = clipboardDao.getFavorites()
    
    fun searchItems(query: String): Flow<List<ClipboardEntity>> = clipboardDao.searchItems(query)
    
    suspend fun insert(item: ClipboardEntity): Long = clipboardDao.insert(item)
    
    suspend fun update(item: ClipboardEntity) = clipboardDao.update(item)
    
    suspend fun delete(item: ClipboardEntity) = clipboardDao.delete(item)
    
    suspend fun findByHash(hash: String): ClipboardEntity? = clipboardDao.findByHash(hash)
    
    suspend fun incrementAccessCount(id: Long, accessTime: Date) = 
        clipboardDao.incrementAccessCount(id, accessTime)
    
    suspend fun deleteExpiredItems(currentTime: Date) = 
        clipboardDao.deleteExpiredItems(currentTime)
    
    suspend fun getRecentItems(limit: Int): List<ClipboardEntity> {
        // This is a simplified implementation
        // In the actual implementation, we'd add a limit query to the DAO
        return emptyList()
    }
    
    suspend fun getAllItemsWithEmbeddings(): List<ClipboardEntity> {
        // This would return all items with their embeddings
        // For now returning empty list
        return emptyList()
    }
    
    suspend fun toggleFavorite(itemId: Long) {
        val item = clipboardDao.findById(itemId)
        item?.let {
            clipboardDao.update(it.copy(isFavorite = !it.isFavorite))
        }
    }
    
    suspend fun togglePin(itemId: Long) {
        val item = clipboardDao.findById(itemId)
        item?.let {
            clipboardDao.update(it.copy(isPinned = !it.isPinned))
        }
    }
    
    fun getItemById(itemId: Long): Flow<ClipboardEntity?> {
        return clipboardDao.getItemById(itemId)
    }
    
    suspend fun deleteItem(itemId: Long) {
        val item = clipboardDao.findById(itemId)
        item?.let {
            clipboardDao.delete(it)
        }
    }
    
    suspend fun updateItemText(itemId: Long, newText: String) {
        val item = clipboardDao.findById(itemId)
        item?.let {
            clipboardDao.update(it.copy(rawText = newText, cleanedText = newText.trim()))
        }
    }
    
    suspend fun searchByText(query: String): List<ClipboardEntity> {
        return clipboardDao.searchByText("%$query%")
    }
    
    suspend fun refreshItems() {
        // In a real implementation, this might refresh from a remote source
        // For now, it's a no-op since we're using local storage
    }
}
