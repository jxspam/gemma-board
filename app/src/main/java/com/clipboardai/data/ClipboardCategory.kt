package com.clipboardai.data

/**
 * Categories for clipboard items with display names and metadata
 */
enum class ClipboardCategory(
    val displayName: String,
    val icon: String,
    val colorResId: Int = 0
) {
    CONTACT("Contacts", "📞"),
    ADDRESS("Addresses", "📍"),
    LINK("Links", "🔗"),
    CODE("Codes", "🔑"),
    MESSAGE("Messages", "💬"),
    FINANCIAL("Financial", "💰"),
    SCHEDULE("Schedule", "📅"),
    IDENTITY("Identity", "🆔"),
    PRODUCT("Products", "📦"),
    GENERAL("General", "📋");
    
    /**
     * Check if this category contains sensitive information
     */
    fun isSensitive(): Boolean {
        return this in listOf(CODE, IDENTITY, FINANCIAL, SCHEDULE)
    }
    
    companion object {
        /**
         * Get category from string value
         */
        fun fromString(value: String): ClipboardCategory {
            return values().find { 
                it.displayName.equals(value, ignoreCase = true) ||
                it.name.equals(value, ignoreCase = true)
            } ?: GENERAL
        }
    }
}
