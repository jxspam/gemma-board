package com.clipboardai.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clipboardai.ai.GemmaModel
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.repository.ClipboardRepository
import kotlinx.coroutines.launch
import kotlin.math.sqrt

class SearchViewModel(
    private val clipboardRepository: ClipboardRepository,
    private val gemmaModel: GemmaModel
) : ViewModel() {
    
    private val _searchResults = MutableLiveData<List<ClipboardEntity>>()
    val searchResults: LiveData<List<ClipboardEntity>> = _searchResults
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _searchQuery = MutableLiveData<String>()
    val searchQuery: LiveData<String> = _searchQuery
    
    fun searchWithAI(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }
        
        _searchQuery.value = query
        _isLoading.value = true
        
        viewModelScope.launch {
            try {
                // Generate embeddings for the search query
                val queryEmbedding = gemmaModel.generateEmbedding(query)
                
                // Get all clipboard items with their embeddings
                val allItems = clipboardRepository.getAllItemsWithEmbeddings()
                
                // Calculate semantic similarity
                val rankedResults = allItems.mapNotNull { item ->
                    val embedding = item.embedding
                    if (embedding != null) {
                        val similarity = cosineSimilarity(queryEmbedding, embedding)
                        if (similarity > 0.3) { // Lower threshold for broader results
                            item to similarity
                        } else null
                    } else {
                        // Fallback to text matching if no embedding
                        val textSimilarity = calculateTextSimilarity(query, item.rawText)
                        if (textSimilarity > 0.5) {
                            item to textSimilarity
                        } else null
                    }
                }
                .sortedByDescending { it.second }
                .take(50) // Limit results
                .map { it.first }
                
                _searchResults.value = rankedResults
            } catch (e: Exception) {
                // Fallback to simple text search
                performTextSearch(query)
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    private suspend fun performTextSearch(query: String) {
        val items = clipboardRepository.searchByText(query)
        _searchResults.value = items
    }
    
    private fun calculateTextSimilarity(query: String, text: String): Float {
        val queryWords = query.lowercase().split("\\s+".toRegex())
        val textWords = text.lowercase().split("\\s+".toRegex())
        
        val matchingWords = queryWords.count { queryWord ->
            textWords.any { textWord -> 
                textWord.contains(queryWord) || queryWord.contains(textWord)
            }
        }
        
        return if (queryWords.isNotEmpty()) {
            matchingWords.toFloat() / queryWords.size
        } else 0f
    }
    
    private fun cosineSimilarity(vec1: FloatArray, vec2: FloatArray): Float {
        if (vec1.size != vec2.size) return 0f
        
        var dotProduct = 0f
        var norm1 = 0f
        var norm2 = 0f
        
        for (i in vec1.indices) {
            dotProduct += vec1[i] * vec2[i]
            norm1 += vec1[i] * vec1[i]
            norm2 += vec2[i] * vec2[i]
        }
        
        val denominator = sqrt(norm1) * sqrt(norm2)
        return if (denominator > 0) dotProduct / denominator else 0f
    }
    
    fun clearSearch() {
        _searchQuery.value = ""
        _searchResults.value = emptyList()
    }
}
