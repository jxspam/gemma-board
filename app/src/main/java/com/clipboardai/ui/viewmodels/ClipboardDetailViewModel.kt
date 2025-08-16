package com.clipboardai.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clipboardai.ai.GemmaModel
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.repository.ClipboardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ClipboardDetailViewModel(
    private val clipboardRepository: ClipboardRepository,
    private val gemmaModel: GemmaModel
) : ViewModel() {
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _aiResponse = MutableLiveData<String>()
    val aiResponse: LiveData<String> = _aiResponse
    
    private val _isProcessingAI = MutableLiveData<Boolean>()
    val isProcessingAI: LiveData<Boolean> = _isProcessingAI
    
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage
    
    fun getItem(itemId: Long): Flow<ClipboardEntity?> {
        return clipboardRepository.getItemById(itemId)
    }
    
    fun updateItem(itemId: Long, newText: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                clipboardRepository.updateItemText(itemId, newText)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "Failed to update item: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun toggleFavorite(itemId: Long) {
        viewModelScope.launch {
            try {
                clipboardRepository.toggleFavorite(itemId)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "Failed to toggle favorite: ${e.message}"
            }
        }
    }
    
    fun processWithAI(text: String, userQuery: String) {
        _isProcessingAI.value = true
        _aiResponse.value = ""
        
        // viewModelScope.launch {
        //     try {
        //         val prompt = buildAIPrompt(text, userQuery)
        //         val response = gemmaModel.generateText(prompt)
        //         _aiResponse.value = response
        //         _errorMessage.value = null
        //     } catch (e: Exception) {
        //         _errorMessage.value = "AI processing failed: ${e.message}"
        //         _aiResponse.value = ""
        //     } finally {
        //         _isProcessingAI.value = false
        //     }
        // }
    }
    
    private fun buildAIPrompt(text: String, userQuery: String): String {
        return when {
            userQuery.contains("summarize", ignoreCase = true) -> {
                "Please provide a concise summary of this text:\n\n$text"
            }
            userQuery.contains("grammar", ignoreCase = true) || userQuery.contains("fix", ignoreCase = true) -> {
                "Please fix the grammar and spelling in this text while maintaining its original meaning:\n\n$text"
            }
            userQuery.contains("formal", ignoreCase = true) -> {
                "Please rewrite this text in a more formal tone:\n\n$text"
            }
            userQuery.contains("translate", ignoreCase = true) -> {
                "Please translate this text. If no target language is specified, translate to Spanish:\n\nQuery: $userQuery\nText: $text"
            }
            userQuery.contains("explain", ignoreCase = true) -> {
                "Please explain what this text means in simple terms:\n\n$text"
            }
            userQuery.contains("expand", ignoreCase = true) -> {
                "Please expand on this text with more details:\n\n$text"
            }
            userQuery.contains("shorten", ignoreCase = true) -> {
                "Please make this text more concise:\n\n$text"
            }
            else -> {
                "Based on this request: \"$userQuery\"\n\nPlease modify or analyze this text accordingly:\n\n$text"
            }
        }
    }
    
    fun clearAIResponse() {
        _aiResponse.value = ""
    }
    
    fun clearError() {
        _errorMessage.value = null
    }
}
