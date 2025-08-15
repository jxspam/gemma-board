package com.clipboardai.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date

class ClipboardRepository(
    private val dao: ClipboardDao
) {
    
    fun getAllItems(): Flow<List<ClipboardEntity>> = dao.getAllItems()
    
    fun getItemsByCategory(category: Category): Flow<List<ClipboardEntity>> = 
        dao.getItemsByCategory(category)
    
    fun getFavorites(): Flow<List<ClipboardEntity>> = dao.getFavorites()
    
    fun searchItems(query: String): Flow<List<ClipboardEntity>> = dao.searchItems(query)
    
    suspend fun toggleFavorite(id: Long) {
        val item = dao.findById(id)
        item?.let {
            dao.update(it.copy(isFavorite = !it.isFavorite))
        }
    }
    
    suspend fun deleteItem(item: ClipboardEntity) {
        dao.delete(item)
    }
    
    suspend fun deleteOldItems(daysToKeep: Int) {
        val cutoffDate = Date(System.currentTimeMillis() - (daysToKeep * 24 * 60 * 60 * 1000L))
        dao.deleteOldItems(cutoffDate)
    }
    
    suspend fun getCategoryStatistics(): List<CategoryCount> {
        return dao.getCategoryCounts()
    }
    
    fun getRecentItems(limit: Int): Flow<List<ClipboardEntity>> {
        return dao.getAllItems().map { items ->
            items.take(limit)
        }
    }
    
    suspend fun markAsAccessed(id: Long) {
        dao.incrementAccessCount(id, Date())
    }
    
    suspend fun updateNote(id: Long, note: String) {
        val item = dao.findById(id)
        item?.let {
            dao.update(it.copy(userNote = note))
        }
    }
}
