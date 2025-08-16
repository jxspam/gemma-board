package com.clipboardai.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.services.TextEnrichmentService
import com.clipboardai.utils.DateTimeFormatter

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EnrichedClipboardCard(
    item: ClipboardEntity,
    enrichedContent: TextEnrichmentService.EnrichedContent?,
    modifier: Modifier = Modifier,
    onFavoriteClick: () -> Unit = {},
    onCardClick: () -> Unit = {},
    onCopyClick: () -> Unit = {}
) {
    val clipboardManager = LocalClipboardManager.current
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCardClick() }
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Category and Time
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CategoryChip(category = item.category)
                Text(
                    text = DateTimeFormatter.formatDateTime(item.timestamp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Original Text or Summary
            Text(
                text = enrichedContent?.summary?.takeIf { it.isNotBlank() } 
                    ?: item.rawText.take(150).let { if (item.rawText.length > 150) "$it..." else it },
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            
            // AI-Identified Fields
            enrichedContent?.let { enriched ->
                val hasExtractedData = enriched.phoneNumbers.isNotEmpty() || 
                                    enriched.emails.isNotEmpty() ||
                                    enriched.urls.isNotEmpty() ||
                                    enriched.addresses.isNotEmpty() ||
                                    enriched.amounts.isNotEmpty()
                
                if (hasExtractedData) {
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.AutoAwesome,
                                    contentDescription = "AI",
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    "AI Identified Fields",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                enriched.phoneNumbers.forEach { phone ->
                                    FieldChip(
                                        icon = Icons.Default.Phone,
                                        label = "Phone",
                                        value = phone
                                    )
                                }
                                
                                enriched.emails.forEach { email ->
                                    FieldChip(
                                        icon = Icons.Default.Email,
                                        label = "Email",
                                        value = email
                                    )
                                }
                                
                                enriched.addresses.forEach { address ->
                                    FieldChip(
                                        icon = Icons.Default.LocationOn,
                                        label = "Address",
                                        value = address
                                    )
                                }
                                
                                enriched.amounts.forEach { amount ->
                                    FieldChip(
                                        icon = Icons.Default.AutoAwesome,
                                        label = "Amount",
                                        value = amount
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            // Action Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row {
                    TextButton(
                        onClick = {
                            onCopyClick()
                            clipboardManager.setText(AnnotatedString(item.rawText))
                        }
                    ) {
                        Icon(
                            Icons.Default.ContentCopy,
                            contentDescription = "Copy",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Copy")
                    }
                }
                
                IconButton(onClick = onFavoriteClick) {
                    Icon(
                        imageVector = if (item.isFavorite) Icons.Filled.Star else Icons.Default.StarBorder,
                        contentDescription = "Favorite",
                        tint = if (item.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
