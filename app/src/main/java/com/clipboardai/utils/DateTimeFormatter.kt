package com.clipboardai.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Utility object for formatting timestamps into human-readable relative time strings
 */
object DateTimeFormatter {
    
    fun formatDateTime(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        
        return when {
            diff < 60_000 -> "Just now"
            diff < 3600_000 -> {
                val minutes = diff / 60_000
                if (minutes == 1L) "1 min ago" else "$minutes min ago"
            }
            diff < 86400_000 -> {
                val hours = diff / 3600_000
                if (hours == 1L) "1 hour ago" else "$hours hours ago"
            }
            diff < 172800_000 -> "Yesterday ${formatTime(timestamp)}"
            diff < 604800_000 -> {
                val days = diff / 86400_000
                "$days days ago"
            }
            else -> formatFullDateTime(timestamp)
        }
    }
    
    fun formatDateTime(date: Date): String {
        return formatDateTime(date.time)
    }
    
    fun formatTime(timestamp: Long): String {
        val formatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        return formatter.format(Date(timestamp))
    }
    
    fun formatTime(date: Date): String {
        return formatTime(date.time)
    }
    
    fun formatFullDateTime(timestamp: Long): String {
        val formatter = SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault())
        return formatter.format(Date(timestamp))
    }
    
    fun formatFullDateTime(date: Date): String {
        return formatFullDateTime(date.time)
    }
    
    fun formatDate(timestamp: Long): String {
        val formatter = SimpleDateFormat("yyyy/MM/dd", Locale.getDefault())
        return formatter.format(Date(timestamp))
    }
    
    fun formatDate(date: Date): String {
        return formatDate(date.time)
    }
    
    /**
     * Get a more detailed relative time format
     */
    fun formatDetailedRelativeTime(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        
        return when {
            diff < 1000 -> "Just now"
            diff < 60_000 -> "${diff / 1000}s ago"
            diff < 3600_000 -> "${diff / 60_000}m ago"
            diff < 86400_000 -> "${diff / 3600_000}h ago"
            diff < 2592000_000 -> "${diff / 86400_000}d ago"
            diff < 31536000_000 -> "${diff / 2592000_000} months ago"
            else -> "${diff / 31536000_000} years ago"
        }
    }
    
    /**
     * Check if timestamp is from today
     */
    fun isToday(timestamp: Long): Boolean {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val itemDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(timestamp))
        return today == itemDate
    }
    
    /**
     * Check if timestamp is from this week
     */
    fun isThisWeek(timestamp: Long): Boolean {
        val now = System.currentTimeMillis()
        val weekAgo = now - 604800_000 // 7 days in milliseconds
        return timestamp > weekAgo
    }
    
    /**
     * Format for grouping items by time periods
     */
    fun getTimeGroupLabel(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        
        return when {
            diff < 86400_000 -> "Today"
            diff < 172800_000 -> "Yesterday"
            diff < 604800_000 -> "This Week"
            diff < 2592000_000 -> "This Month"
            diff < 31536000_000 -> "This Year"
            else -> "Older"
        }
    }
}
