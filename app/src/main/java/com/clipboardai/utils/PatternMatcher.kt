package com.clipboardai.utils

object PatternMatcher {
    
    // Phone patterns for various formats
    private val phonePatterns = listOf(
        Regex("\\+?[1-9]\\d{0,3}[\\s.-]?\\(?\\d{1,4}\\)?[\\s.-]?\\d{1,4}[\\s.-]?\\d{1,9}"),
        Regex("\\(\\d{3}\\)[\\s.-]?\\d{3}[\\s.-]?\\d{4}"),
        Regex("\\d{3}[\\s.-]?\\d{3}[\\s.-]?\\d{4}")
    )
    
    // Email pattern
    private val emailPattern = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
    
    // URL pattern
    private val urlPattern = Regex("https?://[^\\s]+|www\\.[^\\s]+")
    
    // Price patterns
    private val pricePatterns = listOf(
        Regex("\\$\\d+\\.?\\d*"),
        Regex("\\d+\\.?\\d*\\s*(USD|EUR|GBP|JPY|CNY)"),
        Regex("(?i)price:?\\s*\\$?\\d+\\.?\\d*")
    )
    
    // Date patterns
    private val datePatterns = listOf(
        Regex("\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}"),
        Regex("\\d{4}[/-]\\d{1,2}[/-]\\d{1,2}"),
        Regex("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)\\s+\\d{1,2},?\\s+\\d{2,4}"),
        Regex("\\d{1,2}\\s+(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)\\s+\\d{2,4}", RegexOption.IGNORE_CASE)
    )
    
    // Time patterns
    private val timePatterns = listOf(
        Regex("\\d{1,2}:\\d{2}\\s?(AM|PM|am|pm)?"),
        Regex("\\d{1,2}\\s?(AM|PM|am|pm)")
    )
    
    // Code patterns (OTP, tracking, reference numbers)
    private val codePatterns = listOf(
        Regex("\\b[A-Z0-9]{4,8}\\b"), // General codes
        Regex("\\b\\d{6}\\b"), // 6-digit OTP
        Regex("#[A-Z0-9]{6,}"), // Reference numbers with #
        Regex("(?i)(code|ref|order|tracking):?\\s*[A-Z0-9]+")
    )
    
    fun extractPhones(text: String): List<String> {
        return phonePatterns.flatMap { pattern ->
            pattern.findAll(text).map { it.value.trim() }
        }.distinct()
    }
    
    fun extractEmails(text: String): List<String> {
        return emailPattern.findAll(text)
            .map { it.value.lowercase().trim() }
            .distinct()
            .toList()
    }
    
    fun extractUrls(text: String): List<String> {
        return urlPattern.findAll(text)
            .map { it.value.trim() }
            .distinct()
            .toList()
    }
    
    fun extractPrices(text: String): List<String> {
        return pricePatterns.flatMap { pattern ->
            pattern.findAll(text).map { it.value.trim() }
        }.distinct()
    }
    
    fun extractDates(text: String): List<String> {
        return datePatterns.flatMap { pattern ->
            pattern.findAll(text).map { it.value.trim() }
        }.distinct()
    }
    
    fun extractTimes(text: String): List<String> {
        return timePatterns.flatMap { pattern ->
            pattern.findAll(text).map { it.value.trim() }
        }.distinct()
    }
    
    fun extractCodes(text: String): List<String> {
        return codePatterns.flatMap { pattern ->
            pattern.findAll(text).map { it.value.trim() }
        }
        .filter { it.length >= 4 } // Filter out too short codes
        .distinct()
    }
}
