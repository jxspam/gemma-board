package com.clipboardai.utils

import java.security.MessageDigest
import kotlin.math.min

/**
 * Engine for detecting and managing duplicate clipboard items
 * Uses multiple strategies: exact hash matching, fuzzy matching, and semantic similarity
 */
class DeduplicationEngine {
    
    companion object {
        private const val SIMILARITY_THRESHOLD = 0.85f // 85% similarity to consider duplicate
        private const val FUZZY_THRESHOLD = 0.90f // 90% for fuzzy text matching
    }
    
    /**
     * Check if two clipboard items are duplicates
     */
    fun isDuplicate(text1: String, text2: String): Boolean {
        // Quick exact match
        if (text1 == text2) return true
        
        // Check hash match (for exact duplicates)
        if (generateHash(text1) == generateHash(text2)) return true
        
        // Fuzzy matching for near-duplicates
        val similarity = calculateSimilarity(text1, text2)
        return similarity >= FUZZY_THRESHOLD
    }
    
    /**
     * Calculate similarity score between two texts (0.0 to 1.0)
     */
    fun calculateSimilarity(text1: String, text2: String): Float {
        // Normalize texts for comparison
        val normalized1 = normalizeText(text1)
        val normalized2 = normalizeText(text2)
        
        // Use Levenshtein distance for similarity
        val distance = levenshteinDistance(normalized1, normalized2)
        val maxLength = maxOf(normalized1.length, normalized2.length)
        
        return if (maxLength == 0) 1.0f else 1.0f - (distance.toFloat() / maxLength)
    }
    
    /**
     * Group similar items together
     */
    fun groupSimilarItems(items: List<String>): Map<String, List<String>> {
        val groups = mutableMapOf<String, MutableList<String>>()
        
        items.forEach { item ->
            var addedToGroup = false
            
            // Check if item belongs to existing group
            for ((key, group) in groups) {
                if (calculateSimilarity(key, item) >= SIMILARITY_THRESHOLD) {
                    group.add(item)
                    addedToGroup = true
                    break
                }
            }
            
            // Create new group if not added to existing
            if (!addedToGroup) {
                groups[item] = mutableListOf(item)
            }
        }
        
        return groups
    }
    
    /**
     * Clean duplicate items, keeping the most complete version
     */
    fun deduplicateItems(items: List<ClipboardItemData>): List<ClipboardItemData> {
        val groups = mutableMapOf<String, MutableList<ClipboardItemData>>()
        
        // Group similar items
        items.forEach { item ->
            val groupKey = findGroupKey(groups.keys, item.text)
            if (groupKey != null) {
                groups[groupKey]?.add(item)
            } else {
                groups[item.text] = mutableListOf(item)
            }
        }
        
        // Keep best item from each group
        return groups.values.map { group ->
            selectBestItem(group)
        }
    }
    
    /**
     * Find which group a text belongs to
     */
    private fun findGroupKey(keys: Set<String>, text: String): String? {
        return keys.firstOrNull { key ->
            calculateSimilarity(key, text) >= SIMILARITY_THRESHOLD
        }
    }
    
    /**
     * Select the best item from a group (most complete, most recent)
     */
    private fun selectBestItem(group: List<ClipboardItemData>): ClipboardItemData {
        return group.maxByOrNull { item ->
            // Score based on: recency (40%), completeness (40%), confidence (20%)
            val recencyScore = item.timestamp / 1000000.0 // Normalize timestamp
            val completenessScore = item.text.length / 1000.0 // Normalize length
            val confidenceScore = item.categoryConfidence
            
            (recencyScore * 0.4) + (completenessScore * 0.4) + (confidenceScore * 0.2)
        } ?: group.first()
    }
    
    /**
     * Normalize text for comparison (remove extra whitespace, lowercase, etc.)
     */
    private fun normalizeText(text: String): String {
        return text
            .trim()
            .lowercase()
            .replace(Regex("\\s+"), " ") // Replace multiple spaces with single space
            .replace(Regex("[^a-z0-9\\s]"), "") // Remove special characters
    }
    
    /**
     * Calculate Levenshtein distance between two strings
     */
    private fun levenshteinDistance(s1: String, s2: String): Int {
        val len1 = s1.length
        val len2 = s2.length
        
        val dp = Array(len1 + 1) { IntArray(len2 + 1) }
        
        for (i in 0..len1) dp[i][0] = i
        for (j in 0..len2) dp[0][j] = j
        
        for (i in 1..len1) {
            for (j in 1..len2) {
                val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
                dp[i][j] = minOf(
                    dp[i - 1][j] + 1,     // deletion
                    dp[i][j - 1] + 1,     // insertion
                    dp[i - 1][j - 1] + cost // substitution
                )
            }
        }
        
        return dp[len1][len2]
    }
    
    /**
     * Generate SHA-256 hash for exact duplicate detection
     */
    private fun generateHash(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(text.toByteArray())
        return hashBytes.fold("") { str, it -> str + "%02x".format(it) }
    }
    
    /**
     * Data class for clipboard items
     */
    data class ClipboardItemData(
        val text: String,
        val timestamp: Long,
        val category: String,
        val categoryConfidence: Float,
        val hash: String
    )
}
