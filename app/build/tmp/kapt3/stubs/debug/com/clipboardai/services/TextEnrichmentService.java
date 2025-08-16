package com.clipboardai.services;

/**
 * Service for enriching clipboard text with AI-powered extraction
 */
@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ:\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0012\u001a\u00020\bH\u0002JB\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006 "}, d2 = {"Lcom/clipboardai/services/TextEnrichmentService;", "", "gemmaModel", "Lcom/clipboardai/ai/GemmaModel;", "(Lcom/clipboardai/ai/GemmaModel;)V", "gson", "Lcom/google/gson/Gson;", "analyzeWithGemma", "Lcom/clipboardai/services/TextEnrichmentService$GemmaAnalysis;", "text", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateConfidence", "", "phoneNumbers", "", "emails", "urls", "gemmaAnalysis", "determineCategory", "Lcom/clipboardai/data/ClipboardCategory;", "enrichText", "Lcom/clipboardai/services/TextEnrichmentService$EnrichedContent;", "extractEmails", "extractPhoneNumbers", "extractUrls", "isCode", "", "isIdentity", "isProduct", "EnrichedContent", "GemmaAnalysis", "app_debug"})
public final class TextEnrichmentService {
    @org.jetbrains.annotations.NotNull
    private final com.clipboardai.ai.GemmaModel gemmaModel = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    
    public TextEnrichmentService(@org.jetbrains.annotations.NotNull
    com.clipboardai.ai.GemmaModel gemmaModel) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object enrichText(@org.jetbrains.annotations.NotNull
    java.lang.String text, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.clipboardai.services.TextEnrichmentService.EnrichedContent> $completion) {
        return null;
    }
    
    private final java.lang.Object analyzeWithGemma(java.lang.String text, kotlin.coroutines.Continuation<? super com.clipboardai.services.TextEnrichmentService.GemmaAnalysis> $completion) {
        return null;
    }
    
    private final java.util.List<java.lang.String> extractPhoneNumbers(java.lang.String text) {
        return null;
    }
    
    private final java.util.List<java.lang.String> extractEmails(java.lang.String text) {
        return null;
    }
    
    private final java.util.List<java.lang.String> extractUrls(java.lang.String text) {
        return null;
    }
    
    private final com.clipboardai.data.ClipboardCategory determineCategory(java.lang.String text, java.util.List<java.lang.String> phoneNumbers, java.util.List<java.lang.String> emails, java.util.List<java.lang.String> urls, com.clipboardai.services.TextEnrichmentService.GemmaAnalysis gemmaAnalysis) {
        return null;
    }
    
    private final boolean isCode(java.lang.String text) {
        return false;
    }
    
    private final boolean isIdentity(java.lang.String text) {
        return false;
    }
    
    private final boolean isProduct(java.lang.String text) {
        return false;
    }
    
    private final float calculateConfidence(java.util.List<java.lang.String> phoneNumbers, java.util.List<java.lang.String> emails, java.util.List<java.lang.String> urls, com.clipboardai.services.TextEnrichmentService.GemmaAnalysis gemmaAnalysis) {
        return 0.0F;
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u000fH\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010\'\u001a\u00020\fH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0093\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012\u00a8\u00060"}, d2 = {"Lcom/clipboardai/services/TextEnrichmentService$EnrichedContent;", "", "originalText", "", "phoneNumbers", "", "emails", "urls", "addresses", "dates", "amounts", "category", "Lcom/clipboardai/data/ClipboardCategory;", "summary", "confidence", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/clipboardai/data/ClipboardCategory;Ljava/lang/String;F)V", "getAddresses", "()Ljava/util/List;", "getAmounts", "getCategory", "()Lcom/clipboardai/data/ClipboardCategory;", "getConfidence", "()F", "getDates", "getEmails", "getOriginalText", "()Ljava/lang/String;", "getPhoneNumbers", "getSummary", "getUrls", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class EnrichedContent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String originalText = null;
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> phoneNumbers = null;
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> emails = null;
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> urls = null;
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> addresses = null;
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> dates = null;
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> amounts = null;
        @org.jetbrains.annotations.NotNull
        private final com.clipboardai.data.ClipboardCategory category = null;
        @org.jetbrains.annotations.Nullable
        private final java.lang.String summary = null;
        private final float confidence = 0.0F;
        
        public EnrichedContent(@org.jetbrains.annotations.NotNull
        java.lang.String originalText, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> phoneNumbers, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> emails, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> urls, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> addresses, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> dates, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> amounts, @org.jetbrains.annotations.NotNull
        com.clipboardai.data.ClipboardCategory category, @org.jetbrains.annotations.Nullable
        java.lang.String summary, float confidence) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getOriginalText() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getPhoneNumbers() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getEmails() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getUrls() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getAddresses() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getDates() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getAmounts() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.clipboardai.data.ClipboardCategory getCategory() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String getSummary() {
            return null;
        }
        
        public final float getConfidence() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        public final float component10() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component7() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.clipboardai.data.ClipboardCategory component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.clipboardai.services.TextEnrichmentService.EnrichedContent copy(@org.jetbrains.annotations.NotNull
        java.lang.String originalText, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> phoneNumbers, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> emails, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> urls, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> addresses, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> dates, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> amounts, @org.jetbrains.annotations.NotNull
        com.clipboardai.data.ClipboardCategory category, @org.jetbrains.annotations.Nullable
        java.lang.String summary, float confidence) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0004H\u00c6\u0003JM\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0004H\u00d6\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u001d"}, d2 = {"Lcom/clipboardai/services/TextEnrichmentService$GemmaAnalysis;", "", "addresses", "", "", "dates", "amounts", "summary", "category", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAddresses", "()Ljava/util/List;", "getAmounts", "getCategory", "()Ljava/lang/String;", "getDates", "getSummary", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class GemmaAnalysis {
        @com.google.gson.annotations.SerializedName(value = "addresses")
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> addresses = null;
        @com.google.gson.annotations.SerializedName(value = "dates")
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> dates = null;
        @com.google.gson.annotations.SerializedName(value = "amounts")
        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> amounts = null;
        @com.google.gson.annotations.SerializedName(value = "summary")
        @org.jetbrains.annotations.NotNull
        private final java.lang.String summary = null;
        @com.google.gson.annotations.SerializedName(value = "category")
        @org.jetbrains.annotations.NotNull
        private final java.lang.String category = null;
        
        public GemmaAnalysis(@org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> addresses, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> dates, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> amounts, @org.jetbrains.annotations.NotNull
        java.lang.String summary, @org.jetbrains.annotations.NotNull
        java.lang.String category) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getAddresses() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getDates() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> getAmounts() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getSummary() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getCategory() {
            return null;
        }
        
        public GemmaAnalysis() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<java.lang.String> component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.clipboardai.services.TextEnrichmentService.GemmaAnalysis copy(@org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> addresses, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> dates, @org.jetbrains.annotations.NotNull
        java.util.List<java.lang.String> amounts, @org.jetbrains.annotations.NotNull
        java.lang.String summary, @org.jetbrains.annotations.NotNull
        java.lang.String category) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
}