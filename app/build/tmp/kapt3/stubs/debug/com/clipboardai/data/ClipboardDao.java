package com.clipboardai.data;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u0016H\'J\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0017H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u0016H\'J\u0018\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\'J$\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00162\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\'J\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00162\u0006\u0010!\u001a\u00020\"H\'J\u0014\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u0016H\'J\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001aJ!\u0010%\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010&J\u0019\u0010\'\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010)\u001a\u00020\u000fH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00162\u0006\u0010)\u001a\u00020\u000fH\'J\u0019\u0010+\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006,"}, d2 = {"Lcom/clipboardai/data/ClipboardDao;", "", "delete", "", "item", "Lcom/clipboardai/data/ClipboardEntity;", "(Lcom/clipboardai/data/ClipboardEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteExpiredItems", "now", "Ljava/util/Date;", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteOldItems", "beforeDate", "findByHash", "hash", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllItems", "Lkotlinx/coroutines/flow/Flow;", "", "getCategoryCounts", "Lcom/clipboardai/data/CategoryCount;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "getItemById", "getItemsBetweenDates", "startDate", "endDate", "getItemsByCategory", "category", "Lcom/clipboardai/data/ClipboardCategory;", "getPinnedItems", "getSensitiveItems", "incrementAccessCount", "(JLjava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "searchByText", "query", "searchItems", "update", "app_debug"})
@androidx.room.Dao
public abstract interface ClipboardDao {
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull
    com.clipboardai.data.ClipboardEntity item, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull
    com.clipboardai.data.ClipboardEntity item, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.clipboardai.data.ClipboardEntity>> getAllItems();
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE category = :category ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.clipboardai.data.ClipboardEntity>> getItemsByCategory(@org.jetbrains.annotations.NotNull
    com.clipboardai.data.ClipboardCategory category);
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE isFavorite = 1 ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.clipboardai.data.ClipboardEntity>> getFavorites();
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE isPinned = 1 ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.clipboardai.data.ClipboardEntity>> getPinnedItems();
    
    @androidx.room.Query(value = "\n        SELECT * FROM clipboard_items \n        WHERE searchTokens LIKE \'%\' || :query || \'%\' \n        OR cleanedText LIKE \'%\' || :query || \'%\'\n        ORDER BY timestamp DESC\n    ")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.clipboardai.data.ClipboardEntity>> searchItems(@org.jetbrains.annotations.NotNull
    java.lang.String query);
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE textHash = :hash LIMIT 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object findByHash(@org.jetbrains.annotations.NotNull
    java.lang.String hash, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.clipboardai.data.ClipboardEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE id = :id LIMIT 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object findById(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.clipboardai.data.ClipboardEntity> $completion);
    
    @androidx.room.Query(value = "\n        SELECT * FROM clipboard_items \n        WHERE timestamp BETWEEN :startDate AND :endDate \n        ORDER BY timestamp DESC\n    ")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.clipboardai.data.ClipboardEntity>> getItemsBetweenDates(@org.jetbrains.annotations.NotNull
    java.util.Date startDate, @org.jetbrains.annotations.NotNull
    java.util.Date endDate);
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE isSensitive = 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getSensitiveItems(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.clipboardai.data.ClipboardEntity>> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull
    com.clipboardai.data.ClipboardEntity item, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM clipboard_items WHERE timestamp < :beforeDate AND isPinned = 0")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteOldItems(@org.jetbrains.annotations.NotNull
    java.util.Date beforeDate, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM clipboard_items WHERE autoDeleteAt <= :now")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteExpiredItems(@org.jetbrains.annotations.NotNull
    java.util.Date now, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT category, COUNT(*) as count FROM clipboard_items GROUP BY category")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getCategoryCounts(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.clipboardai.data.CategoryCount>> $completion);
    
    @androidx.room.Query(value = "UPDATE clipboard_items SET accessCount = accessCount + 1, lastAccessedAt = :now WHERE id = :id")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object incrementAccessCount(long id, @org.jetbrains.annotations.NotNull
    java.util.Date now, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM clipboard_items WHERE id = :id")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.clipboardai.data.ClipboardEntity> getItemById(long id);
    
    @androidx.room.Query(value = "\n        SELECT * FROM clipboard_items \n        WHERE rawText LIKE :query OR cleanedText LIKE :query\n        ORDER BY timestamp DESC\n    ")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object searchByText(@org.jetbrains.annotations.NotNull
    java.lang.String query, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.clipboardai.data.ClipboardEntity>> $completion);
}