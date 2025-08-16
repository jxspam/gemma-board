package com.clipboardai.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.switchMap
import androidx.lifecycle.asLiveData
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.repository.ClipboardRepository
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val clipboardRepository: ClipboardRepository
) : ViewModel() {
    
    private val _showFavoritesOnly = MutableLiveData(false)
    val showFavoritesOnly: LiveData<Boolean> = _showFavoritesOnly
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    val clipboardItems = _showFavoritesOnly.switchMap { showFavorites ->
        if (showFavorites) {
            clipboardRepository.getFavoriteItems().asLiveData()
        } else {
            clipboardRepository.getAllItems().asLiveData()
        }
    }
    
    fun toggleFavoriteFilter() {
        _showFavoritesOnly.value = !(_showFavoritesOnly.value ?: false)
    }
    
    fun toggleItemFavorite(itemId: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                clipboardRepository.toggleFavorite(itemId)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteItem(itemId: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                clipboardRepository.deleteItem(itemId)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun pinItem(itemId: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                clipboardRepository.togglePin(itemId)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun refreshItems() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Force refresh from repository
                clipboardRepository.refreshItems()
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
}
