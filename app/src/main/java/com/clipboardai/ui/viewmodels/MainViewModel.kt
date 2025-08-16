package com.clipboardai.ui.viewmodels

import androidx.lifecycle.*
import com.clipboardai.data.ClipboardCategory
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.repository.ClipboardRepository
import com.clipboardai.utils.ClipboardEventBus
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Date

class MainViewModel(
    private val clipboardRepository: ClipboardRepository
) : ViewModel() {
    
    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading
    
    // Force refresh trigger and items cache
    private val _refreshTrigger = MutableStateFlow(0L)
    private val _forceRefreshItems = MutableLiveData<List<ClipboardEntity>?>(null)
    
    init {
        // Listen to event bus for real-time updates
        viewModelScope.launch {
            ClipboardEventBus.events.collect { event ->
                when (event) {
                    is ClipboardEventBus.Event.ItemAdded,
                    is ClipboardEventBus.Event.ItemUpdated,
                    is ClipboardEventBus.Event.ItemDeleted,
                    is ClipboardEventBus.Event.RefreshAll -> {
                        // Force immediate refresh from database
                        _refreshTrigger.value = System.currentTimeMillis()
                        // Also force a manual refresh
                        forceLoadItems()
                    }
                }
            }
        }
    }
    
    private fun forceLoadItems() {
        viewModelScope.launch {
            try {
                // Force load from database immediately
                clipboardRepository.getAllItems().collect { items ->
                    _forceRefreshItems.postValue(items)
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    // Filter states
    private val _selectedCategory = MutableStateFlow<ClipboardCategory?>(null)
    val selectedCategory: StateFlow<ClipboardCategory?> = _selectedCategory.asStateFlow()
    
    private val _showFavoritesOnly = MutableStateFlow(false)
    val showFavoritesOnly: StateFlow<Boolean> = _showFavoritesOnly.asStateFlow()
    
    private val _sortOrder = MutableStateFlow(SortOrder.DATE_DESC)
    val sortOrder: StateFlow<SortOrder> = _sortOrder.asStateFlow()
    
    // Combine all filters and sorting with refresh trigger
    private val _flowItems = combine(
        clipboardRepository.getAllItems(),
        _selectedCategory,
        _showFavoritesOnly,
        _sortOrder,
        _refreshTrigger
    ) { items, category, favoritesOnly, order, _ ->
        var filteredItems = items
        
        // Apply category filter
        if (category != null) {
            filteredItems = filteredItems.filter { it.category == category }
        }
        
        // Apply favorites filter
        if (favoritesOnly) {
            filteredItems = filteredItems.filter { it.isFavorite }
        }
        
        // Apply sorting
        when (order) {
            SortOrder.DATE_DESC -> filteredItems.sortedByDescending { it.timestamp }
            SortOrder.DATE_ASC -> filteredItems.sortedBy { it.timestamp }
            SortOrder.ACCESS_COUNT -> filteredItems.sortedByDescending { it.accessCount }
            SortOrder.ALPHABETICAL -> filteredItems.sortedBy { it.cleanedText }
        }
    }.asLiveData()
    
    // Expose combined items with force refresh capability
    val clipboardItems: LiveData<List<ClipboardEntity>> = MediatorLiveData<List<ClipboardEntity>>().apply {
        addSource(_flowItems) { value = it }
        addSource(_forceRefreshItems) { items ->
            if (items != null) {
                value = items
                _forceRefreshItems.value = null // Reset after applying
            }
        }
    }
    
    fun setCategory(category: ClipboardCategory?) {
        _selectedCategory.value = category
    }
    
    fun toggleFavoritesOnly() {
        _showFavoritesOnly.value = !_showFavoritesOnly.value
    }
    
    fun setSortOrder(order: SortOrder) {
        _sortOrder.value = order
    }
    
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
    
    fun incrementAccessCount(itemId: Long) {
        viewModelScope.launch {
            try {
                clipboardRepository.incrementAccessCount(itemId, Date())
                // Emit event to refresh UI
                ClipboardEventBus.emit(ClipboardEventBus.Event.ItemUpdated(itemId))
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun searchItems(query: String): LiveData<List<ClipboardEntity>> {
        return clipboardRepository.searchItems(query).asLiveData()
    }
}

enum class SortOrder {
    DATE_DESC,
    DATE_ASC,
    ACCESS_COUNT,
    ALPHABETICAL
}
