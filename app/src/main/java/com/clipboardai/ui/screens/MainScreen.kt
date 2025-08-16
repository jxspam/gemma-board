package com.clipboardai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.clipboardai.auth.BiometricAuthManager
import com.clipboardai.services.TextEnrichmentService
import com.clipboardai.ui.components.EnrichedClipboardCard
import com.clipboardai.ui.components.SecureClipboardCard
import com.clipboardai.ui.viewmodels.FavoriteViewModel
import com.google.gson.Gson

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    favoriteViewModel: FavoriteViewModel,
    textEnrichmentService: TextEnrichmentService,
    onNavigateToSearch: () -> Unit = {},
    onNavigateToDetail: (Long) -> Unit = {},
    onNavigateToCategories: () -> Unit = {}
) {
    val showFavoritesOnly by favoriteViewModel.showFavoritesOnly.observeAsState(false)
    val clipboardItems by favoriteViewModel.clipboardItems.observeAsState(emptyList())
    val isLoading by favoriteViewModel.isLoading.observeAsState(false)
    
    val context = LocalContext.current
    val biometricAuthManager = remember { BiometricAuthManager(context) }
    val gson = remember { Gson() }
    
    Scaffold() { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (isLoading && clipboardItems.isEmpty()) {
                // Show loading indicator when initially loading
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.padding(8.dp))
                        Text("Loading clipboard items...")
                    }
                }
            } else if (clipboardItems.isEmpty()) {
                // Show empty state
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(32.dp)
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.padding(16.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            if (showFavoritesOnly) "No favorites yet" else "No clipboard items yet",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.padding(4.dp))
                        Text(
                            if (showFavoritesOnly) {
                                "Star items to add them to your favorites"
                            } else {
                                "Copy some text to get started with AI-powered clipboard management"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    // Show favorites-only banner
                    if (showFavoritesOnly) {
                        item {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Filled.Star,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "Showing favorite items only",
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                    
                    items(clipboardItems, key = { it.id }) { item ->
                        // Parse enriched content if available
                        val enrichedContent = try {
                            item.enrichedData?.let { 
                                gson.fromJson(it, TextEnrichmentService.EnrichedContent::class.java)
                            }
                        } catch (e: Exception) {
                            null
                        }
                        
                        // Use appropriate card based on sensitivity
                        if (biometricAuthManager.isSensitiveCategory(item.category)) {
                            SecureClipboardCard(
                                item = item,
                                enrichedContent = enrichedContent,
                                biometricAuthManager = biometricAuthManager,
                                onFavoriteClick = { favoriteViewModel.toggleItemFavorite(item.id) },
                                onCardClick = { onNavigateToDetail(item.id) }
                            )
                        } else {
                            EnrichedClipboardCard(
                                item = item,
                                enrichedContent = enrichedContent,
                                onFavoriteClick = { favoriteViewModel.toggleItemFavorite(item.id) },
                                onCardClick = { onNavigateToDetail(item.id) },
                                onCopyClick = { /* Analytics or feedback */ }
                            )
                        }
                    }
                    
                    // Add some bottom padding for better scrolling
                    item {
                        Spacer(modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }
}
