package com.clipboardai.ui.viewmodels

import androidx.lifecycle.*
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.repository.ClipboardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.util.Date

class MainViewModel(
    private val clipboardRepository: ClipboardRepository
) : ViewModel() {
    
    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading
    
    // Directly observe all items from repository
    val clipboardItems: LiveData<List<ClipboardEntity>> = 
        clipboardRepository.getAllItems().asLiveData()
    
    fun refreshItems() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Force refresh from database
                clipboardRepository.refreshItems()
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteItem(itemId: Long) {
        viewModelScope.launch {
            try {
                clipboardRepository.deleteItem(itemId)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun toggleFavorite(itemId: Long) {
        viewModelScope.launch {
            try {
                clipboardRepository.toggleFavorite(itemId)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun searchItems(query: String): LiveData<List<ClipboardEntity>> {
        return clipboardRepository.searchItems(query).asLiveData()
    }
}
