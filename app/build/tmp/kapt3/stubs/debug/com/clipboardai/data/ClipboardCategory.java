package com.clipboardai.data;

/**
 * Categories for clipboard items with display names and metadata
 */
@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018\u00a8\u0006\u001a"}, d2 = {"Lcom/clipboardai/data/ClipboardCategory;", "", "displayName", "", "icon", "colorResId", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getColorResId", "()I", "getDisplayName", "()Ljava/lang/String;", "getIcon", "isSensitive", "", "CONTACT", "ADDRESS", "LINK", "CODE", "MESSAGE", "FINANCIAL", "SCHEDULE", "IDENTITY", "PRODUCT", "GENERAL", "Companion", "app_debug"})
public enum ClipboardCategory {
    /*public static final*/ CONTACT /* = new CONTACT(null, null, 0) */,
    /*public static final*/ ADDRESS /* = new ADDRESS(null, null, 0) */,
    /*public static final*/ LINK /* = new LINK(null, null, 0) */,
    /*public static final*/ CODE /* = new CODE(null, null, 0) */,
    /*public static final*/ MESSAGE /* = new MESSAGE(null, null, 0) */,
    /*public static final*/ FINANCIAL /* = new FINANCIAL(null, null, 0) */,
    /*public static final*/ SCHEDULE /* = new SCHEDULE(null, null, 0) */,
    /*public static final*/ IDENTITY /* = new IDENTITY(null, null, 0) */,
    /*public static final*/ PRODUCT /* = new PRODUCT(null, null, 0) */,
    /*public static final*/ GENERAL /* = new GENERAL(null, null, 0) */;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String displayName = null;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String icon = null;
    private final int colorResId = 0;
    @org.jetbrains.annotations.NotNull
    public static final com.clipboardai.data.ClipboardCategory.Companion Companion = null;
    
    ClipboardCategory(java.lang.String displayName, java.lang.String icon, int colorResId) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getIcon() {
        return null;
    }
    
    public final int getColorResId() {
        return 0;
    }
    
    /**
     * Check if this category contains sensitive information
     */
    public final boolean isSensitive() {
        return false;
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/clipboardai/data/ClipboardCategory$Companion;", "", "()V", "fromString", "Lcom/clipboardai/data/ClipboardCategory;", "value", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Get category from string value
         */
        @org.jetbrains.annotations.NotNull
        public final com.clipboardai.data.ClipboardCategory fromString(@org.jetbrains.annotations.NotNull
        java.lang.String value) {
            return null;
        }
    }
}