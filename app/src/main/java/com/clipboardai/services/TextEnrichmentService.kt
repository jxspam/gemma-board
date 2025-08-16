package com.clipboardai.services

import com.clipboardai.ai.GemmaModel
import com.clipboardai.data.ClipboardCategory
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import java.util.regex.Pattern

/**
 * Service for enriching clipboard text with AI-powered extraction
 */
class TextEnrichmentService(private val gemmaModel: GemmaModel) {
    
    private val gson = Gson()
    
    data class EnrichedContent(
        val originalText: String,
        val phoneNumbers: List<String>,
        val emails: List<String>,
        val urls: List<String>,
        val addresses: List<String>,
        val dates: List<String>,
        val amounts: List<String>,
        val category: ClipboardCategory,
        val summary: String? = null,
        val confidence: Float = 0f
    )
    
    data class GemmaAnalysis(
        @SerializedName("addresses")
        val addresses: List<String> = emptyList(),
        
        @SerializedName("dates")
        val dates: List<String> = emptyList(),
        
        @SerializedName("amounts")
        val amounts: List<String> = emptyList(),
        
        @SerializedName("summary")
        val summary: String = "",
        
        @SerializedName("category")
        val category: String = "GENERAL"
    )
    
    suspend fun enrichText(text: String): EnrichedContent {
        // Use regex for basic extraction
        val phoneNumbers = extractPhoneNumbers(text)
        val emails = extractEmails(text)
        val urls = extractUrls(text)
        
        // Use Gemma for advanced extraction
        val gemmaAnalysis = analyzeWithGemma(text)
        
        // Determine category based on extracted content
        val category = determineCategory(text, phoneNumbers, emails, urls, gemmaAnalysis)
        
        return EnrichedContent(
            originalText = text,
            phoneNumbers = phoneNumbers,
            emails = emails,
            urls = urls,
            addresses = gemmaAnalysis.addresses,
            dates = gemmaAnalysis.dates,
            amounts = gemmaAnalysis.amounts,
            category = category,
            summary = if (text.length > 200) gemmaAnalysis.summary else null,
            confidence = calculateConfidence(phoneNumbers, emails, urls, gemmaAnalysis)
        )
    }
    
    private suspend fun analyzeWithGemma(text: String): GemmaAnalysis {
        return try {
            val prompt = """
            Analyze this text and extract:
            1. Addresses or locations
            2. Dates and times
            3. Monetary amounts
            4. Generate a brief summary (if text is long)
            5. Categorize the content
            
            Text: $text
            
            Return in JSON format:
            {
                "addresses": [],
                "dates": [],
                "amounts": [],
                "summary": "",
                "category": ""
            }
            """.trimIndent()
            
            val response = gemmaModel.analyzeText(prompt)
            gson.fromJson(response, GemmaAnalysis::class.java)
        } catch (e: Exception) {
            GemmaAnalysis()
        }
    }
    
    private fun extractPhoneNumbers(text: String): List<String> {
        val pattern = Pattern.compile(
            "(?:\\+?[1-9]\\d{0,2})?[\\s.-]?\\(?\\d{1,4}\\)?[\\s.-]?\\d{1,4}[\\s.-]?\\d{1,4}[\\s.-]?\\d{0,4}"
        )
        val matcher = pattern.matcher(text)
        val results = mutableListOf<String>()
        
        while (matcher.find()) {
            val match = matcher.group()
            if (match.length >= 10) { // Filter out short sequences
                results.add(match)
            }
        }
        
        return results.distinct()
    }
    
    private fun extractEmails(text: String): List<String> {
        val pattern = Pattern.compile(
            "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"
        )
        val matcher = pattern.matcher(text)
        val results = mutableListOf<String>()
        
        while (matcher.find()) {
            results.add(matcher.group())
        }
        
        return results.distinct()
    }
    
    private fun extractUrls(text: String): List<String> {
        val pattern = Pattern.compile(
            "https?://[\\w\\-._~:/?#\\[\\]@!$&'()*+,;=.]+[\\w/]"
        )
        val matcher = pattern.matcher(text)
        val results = mutableListOf<String>()
        
        while (matcher.find()) {
            results.add(matcher.group())
        }
        
        // Also check for www. URLs without protocol
        val wwwPattern = Pattern.compile("www\\.[\\w\\-._~:/?#\\[\\]@!$&'()*+,;=.]+[\\w/]")
        val wwwMatcher = wwwPattern.matcher(text)
        
        while (wwwMatcher.find()) {
            results.add("https://${wwwMatcher.group()}")
        }
        
        return results.distinct()
    }
    
    private fun determineCategory(
        text: String,
        phoneNumbers: List<String>,
        emails: List<String>,
        urls: List<String>,
        gemmaAnalysis: GemmaAnalysis
    ): ClipboardCategory {
        // Priority-based category determination
        return when {
            phoneNumbers.isNotEmpty() || emails.isNotEmpty() -> ClipboardCategory.CONTACT
            urls.isNotEmpty() -> ClipboardCategory.LINK
            gemmaAnalysis.addresses.isNotEmpty() -> ClipboardCategory.ADDRESS
            gemmaAnalysis.amounts.isNotEmpty() -> ClipboardCategory.FINANCIAL
            gemmaAnalysis.dates.isNotEmpty() -> ClipboardCategory.SCHEDULE
            isCode(text) -> ClipboardCategory.CODE
            isIdentity(text) -> ClipboardCategory.IDENTITY
            isProduct(text) -> ClipboardCategory.PRODUCT
            text.length > 100 -> ClipboardCategory.MESSAGE
            else -> ClipboardCategory.GENERAL
        }
    }
    
    private fun isCode(text: String): Boolean {
        // Check for patterns that look like codes
        val codePatterns = listOf(
            "^[A-Z0-9]{4,8}$", // Simple alphanumeric codes
            "^\\d{6}$", // 6-digit OTP
            "^[A-Z]{2,3}-\\d{3,6}$", // Formatted codes
            ".*order.*#\\d+.*", // Order numbers
            ".*tracking.*\\d+.*" // Tracking numbers
        )
        
        return codePatterns.any { pattern ->
            text.matches(Regex(pattern, RegexOption.IGNORE_CASE))
        }
    }
    
    private fun isIdentity(text: String): Boolean {
        val identityKeywords = listOf(
            "passport", "license", "id", "ssn", "social security",
            "driver", "identification", "document"
        )
        
        val lowerText = text.lowercase()
        return identityKeywords.any { keyword ->
            lowerText.contains(keyword)
        }
    }
    
    private fun isProduct(text: String): Boolean {
        val productPatterns = listOf(
            ".*sku.*", ".*model.*", ".*product.*",
            ".*item.*#.*", ".*serial.*"
        )
        
        return productPatterns.any { pattern ->
            text.matches(Regex(pattern, RegexOption.IGNORE_CASE))
        }
    }
    
    private fun calculateConfidence(
        phoneNumbers: List<String>,
        emails: List<String>,
        urls: List<String>,
        gemmaAnalysis: GemmaAnalysis
    ): Float {
        var confidence = 0.5f // Base confidence
        
        // Increase confidence based on extracted entities
        if (phoneNumbers.isNotEmpty()) confidence += 0.1f
        if (emails.isNotEmpty()) confidence += 0.1f
        if (urls.isNotEmpty()) confidence += 0.1f
        if (gemmaAnalysis.addresses.isNotEmpty()) confidence += 0.1f
        if (gemmaAnalysis.amounts.isNotEmpty()) confidence += 0.1f
        
        return confidence.coerceIn(0f, 1f)
    }
}
