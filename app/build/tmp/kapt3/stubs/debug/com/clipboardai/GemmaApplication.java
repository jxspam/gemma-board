package com.clipboardai;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0015"}, d2 = {"Lcom/clipboardai/GemmaApplication;", "Landroid/app/Application;", "()V", "applicationScope", "Lkotlinx/coroutines/CoroutineScope;", "<set-?>", "Lcom/clipboardai/data/ClipboardDatabase;", "database", "getDatabase", "()Lcom/clipboardai/data/ClipboardDatabase;", "Lcom/clipboardai/ai/GemmaModel;", "gemmaModel", "getGemmaModel", "()Lcom/clipboardai/ai/GemmaModel;", "Lcom/clipboardai/repository/ClipboardRepository;", "repository", "getRepository", "()Lcom/clipboardai/repository/ClipboardRepository;", "onCreate", "", "Companion", "app_debug"})
public final class GemmaApplication extends android.app.Application {
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.CoroutineScope applicationScope = null;
    private com.clipboardai.ai.GemmaModel gemmaModel;
    private com.clipboardai.data.ClipboardDatabase database;
    private com.clipboardai.repository.ClipboardRepository repository;
    @kotlin.jvm.Volatile
    @org.jetbrains.annotations.Nullable
    private static volatile com.clipboardai.GemmaApplication instance;
    @org.jetbrains.annotations.NotNull
    public static final com.clipboardai.GemmaApplication.Companion Companion = null;
    
    public GemmaApplication() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.clipboardai.ai.GemmaModel getGemmaModel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.clipboardai.data.ClipboardDatabase getDatabase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.clipboardai.repository.ClipboardRepository getRepository() {
        return null;
    }
    
    @java.lang.Override
    public void onCreate() {
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/clipboardai/GemmaApplication$Companion;", "", "()V", "instance", "Lcom/clipboardai/GemmaApplication;", "getInstance", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.clipboardai.GemmaApplication getInstance() {
            return null;
        }
    }
}