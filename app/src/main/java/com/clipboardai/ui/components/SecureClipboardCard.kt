package com.clipboardai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.clipboardai.auth.BiometricAuthManager
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.services.TextEnrichmentService
import com.clipboardai.utils.DateTimeFormatter

@Composable
fun SecureClipboardCard(
    item: ClipboardEntity,
    enrichedContent: TextEnrichmentService.EnrichedContent?,
    biometricAuthManager: BiometricAuthManager,
    modifier: Modifier = Modifier,
    onFavoriteClick: () -> Unit = {},
    onCardClick: () -> Unit = {}
) {
    val context = LocalContext.current
    var isUnlocked by remember { mutableStateOf(false) }
    val isSensitive = biometricAuthManager.isSensitiveCategory(item.category)
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                if (isSensitive && !isUnlocked) {
                    if (context is FragmentActivity) {
                        biometricAuthManager.authenticateForSensitiveContent(
                            activity = context,
                            category = item.category,
                            onSuccess = { isUnlocked = true },
                            onError = { /* Handle error - could show snackbar */ }
                        )
                    }
                } else {
                    onCardClick()
                }
            }
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSensitive && !isUnlocked) {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CategoryChip(category = item.category)
                    if (isSensitive) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = if (isUnlocked) {
                                Icons.Default.LockOpen
                            } else {
                                Icons.Default.Lock
                            },
                            contentDescription = "Security Status",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = DateTimeFormatter.formatDateTime(item.timestamp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    IconButton(
                        onClick = onFavoriteClick,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (item.isFavorite) Icons.Filled.Star else Icons.Default.StarBorder,
                            contentDescription = "Favorite",
                            tint = if (item.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            if (isSensitive && !isUnlocked) {
                // Blurred/Hidden Content
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            Icons.Default.Lock,
                            contentDescription = "Locked",
                            modifier = Modifier.size(24.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "🔒 Tap to unlock sensitive content",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "Requires ${if (biometricAuthManager.isAuthenticationAvailable()) "biometric" else "device"} authentication",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // Show actual content using EnrichedClipboardCard content
                Text(
                    text = enrichedContent?.summary?.takeIf { it.isNotBlank() } 
                        ?: item.rawText.take(150).let { if (item.rawText.length > 150) "$it..." else it },
                    style = MaterialTheme.typography.bodyMedium
                )
                
                // Show enriched content if available
                enrichedContent?.let { enriched ->
                    val hasExtractedData = enriched.phoneNumbers.isNotEmpty() || 
                                        enriched.emails.isNotEmpty() ||
                                        enriched.addresses.isNotEmpty() ||
                                        enriched.amounts.isNotEmpty()
                    
                    if (hasExtractedData) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f)
                            )
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(
                                    "Sensitive data detected",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    "Authentication required for full details",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
