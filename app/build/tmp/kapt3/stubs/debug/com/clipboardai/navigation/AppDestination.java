package com.clipboardai.navigation;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/clipboardai/navigation/AppDestination;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Categories", "Detail", "Main", "Search", "Lcom/clipboardai/navigation/AppDestination$Categories;", "Lcom/clipboardai/navigation/AppDestination$Detail;", "Lcom/clipboardai/navigation/AppDestination$Main;", "Lcom/clipboardai/navigation/AppDestination$Search;", "app_debug"})
public abstract class AppDestination {
    @org.jetbrains.annotations.NotNull
    private final java.lang.String route = null;
    
    private AppDestination(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/clipboardai/navigation/AppDestination$Categories;", "Lcom/clipboardai/navigation/AppDestination;", "()V", "app_debug"})
    public static final class Categories extends com.clipboardai.navigation.AppDestination {
        @org.jetbrains.annotations.NotNull
        public static final com.clipboardai.navigation.AppDestination.Categories INSTANCE = null;
        
        private Categories() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/clipboardai/navigation/AppDestination$Detail;", "Lcom/clipboardai/navigation/AppDestination;", "()V", "createRoute", "", "itemId", "", "app_debug"})
    public static final class Detail extends com.clipboardai.navigation.AppDestination {
        @org.jetbrains.annotations.NotNull
        public static final com.clipboardai.navigation.AppDestination.Detail INSTANCE = null;
        
        private Detail() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(long itemId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/clipboardai/navigation/AppDestination$Main;", "Lcom/clipboardai/navigation/AppDestination;", "()V", "app_debug"})
    public static final class Main extends com.clipboardai.navigation.AppDestination {
        @org.jetbrains.annotations.NotNull
        public static final com.clipboardai.navigation.AppDestination.Main INSTANCE = null;
        
        private Main() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/clipboardai/navigation/AppDestination$Search;", "Lcom/clipboardai/navigation/AppDestination;", "()V", "app_debug"})
    public static final class Search extends com.clipboardai.navigation.AppDestination {
        @org.jetbrains.annotations.NotNull
        public static final com.clipboardai.navigation.AppDestination.Search INSTANCE = null;
        
        private Search() {
        }
    }
}