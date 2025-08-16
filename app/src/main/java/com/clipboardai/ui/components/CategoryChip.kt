package com.clipboardai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clipboardai.data.ClipboardCategory

@Composable
fun CategoryChip(
    category: ClipboardCategory,
    modifier: Modifier = Modifier,
    showIcon: Boolean = true,
    showText: Boolean = true
) {
    val backgroundColor = when (category) {
        ClipboardCategory.CONTACT -> MaterialTheme.colorScheme.primaryContainer
        ClipboardCategory.ADDRESS -> MaterialTheme.colorScheme.secondaryContainer
        ClipboardCategory.LINK -> MaterialTheme.colorScheme.tertiaryContainer
        ClipboardCategory.CODE -> MaterialTheme.colorScheme.errorContainer
        ClipboardCategory.MESSAGE -> MaterialTheme.colorScheme.surfaceVariant
        ClipboardCategory.FINANCIAL -> Color(0xFFFFF8E1) // Light amber
        ClipboardCategory.SCHEDULE -> Color(0xFFE8F5E8) // Light green
        ClipboardCategory.IDENTITY -> Color(0xFFFFEBEE) // Light red
        ClipboardCategory.PRODUCT -> Color(0xFFF3E5F5) // Light purple
        ClipboardCategory.GENERAL -> MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
    }
    
    val contentColor = when (category) {
        ClipboardCategory.CONTACT -> MaterialTheme.colorScheme.onPrimaryContainer
        ClipboardCategory.ADDRESS -> MaterialTheme.colorScheme.onSecondaryContainer
        ClipboardCategory.LINK -> MaterialTheme.colorScheme.onTertiaryContainer
        ClipboardCategory.CODE -> MaterialTheme.colorScheme.onErrorContainer
        ClipboardCategory.MESSAGE -> MaterialTheme.colorScheme.onSurfaceVariant
        ClipboardCategory.FINANCIAL -> Color(0xFF663C00) // Dark amber
        ClipboardCategory.SCHEDULE -> Color(0xFF1B5E20) // Dark green
        ClipboardCategory.IDENTITY -> Color(0xFFB71C1C) // Dark red
        ClipboardCategory.PRODUCT -> Color(0xFF4A148C) // Dark purple
        ClipboardCategory.GENERAL -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    
    Row(
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clip(RoundedCornerShape(12.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showIcon) {
            Text(
                text = category.icon,
                fontSize = 14.sp,
                modifier = Modifier.size(16.dp)
            )
        }
        
        if (showIcon && showText) {
            Spacer(modifier = Modifier.width(4.dp))
        }
        
        if (showText) {
            Text(
                text = category.displayName,
                color = contentColor,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                fontSize = 10.sp
            )
        }
    }
}
