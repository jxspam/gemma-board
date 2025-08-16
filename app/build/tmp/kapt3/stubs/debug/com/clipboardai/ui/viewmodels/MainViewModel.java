package com.clipboardai.ui.viewmodels;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010J\b\u0010%\u001a\u00020#H\u0002J\u000e\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010\'\u001a\u00020#J\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010\u0012J\u000e\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0015J\u000e\u0010/\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010J\u0006\u00100\u001a\u00020#R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d\u00a8\u00061"}, d2 = {"Lcom/clipboardai/ui/viewmodels/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "clipboardRepository", "Lcom/clipboardai/repository/ClipboardRepository;", "(Lcom/clipboardai/repository/ClipboardRepository;)V", "_flowItems", "Landroidx/lifecycle/LiveData;", "", "Lcom/clipboardai/data/ClipboardEntity;", "_forceRefreshItems", "Landroidx/lifecycle/MutableLiveData;", "_isLoading", "", "kotlin.jvm.PlatformType", "_refreshTrigger", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_selectedCategory", "Lcom/clipboardai/data/ClipboardCategory;", "_showFavoritesOnly", "_sortOrder", "Lcom/clipboardai/ui/viewmodels/SortOrder;", "clipboardItems", "getClipboardItems", "()Landroidx/lifecycle/LiveData;", "isLoading", "selectedCategory", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedCategory", "()Lkotlinx/coroutines/flow/StateFlow;", "showFavoritesOnly", "getShowFavoritesOnly", "sortOrder", "getSortOrder", "deleteItem", "", "itemId", "forceLoadItems", "incrementAccessCount", "refreshItems", "searchItems", "query", "", "setCategory", "category", "setSortOrder", "order", "toggleFavorite", "toggleFavoritesOnly", "app_debug"})
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.clipboardai.repository.ClipboardRepository clipboardRepository = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _isLoading = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.Boolean> isLoading = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> _refreshTrigger = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.clipboardai.data.ClipboardEntity>> _forceRefreshItems = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.clipboardai.data.ClipboardCategory> _selectedCategory = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.clipboardai.data.ClipboardCategory> selectedCategory = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _showFavoritesOnly = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showFavoritesOnly = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.clipboardai.ui.viewmodels.SortOrder> _sortOrder = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.clipboardai.ui.viewmodels.SortOrder> sortOrder = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.clipboardai.data.ClipboardEntity>> _flowItems = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.clipboardai.data.ClipboardEntity>> clipboardItems = null;
    
    public MainViewModel(@org.jetbrains.annotations.NotNull
    com.clipboardai.repository.ClipboardRepository clipboardRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.Boolean> isLoading() {
        return null;
    }
    
    private final void forceLoadItems() {
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.clipboardai.data.ClipboardCategory> getSelectedCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowFavoritesOnly() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.clipboardai.ui.viewmodels.SortOrder> getSortOrder() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.clipboardai.data.ClipboardEntity>> getClipboardItems() {
        return null;
    }
    
    public final void setCategory(@org.jetbrains.annotations.Nullable
    com.clipboardai.data.ClipboardCategory category) {
    }
    
    public final void toggleFavoritesOnly() {
    }
    
    public final void setSortOrder(@org.jetbrains.annotations.NotNull
    com.clipboardai.ui.viewmodels.SortOrder order) {
    }
    
    public final void refreshItems() {
    }
    
    public final void deleteItem(long itemId) {
    }
    
    public final void toggleFavorite(long itemId) {
    }
    
    public final void incrementAccessCount(long itemId) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.clipboardai.data.ClipboardEntity>> searchItems(@org.jetbrains.annotations.NotNull
    java.lang.String query) {
        return null;
    }
}