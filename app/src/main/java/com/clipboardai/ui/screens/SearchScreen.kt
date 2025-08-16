package com.clipboardai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.unit.dp
import com.clipboardai.auth.BiometricAuthManager
import com.clipboardai.services.TextEnrichmentService
import com.clipboardai.ui.components.EnrichedClipboardCard
import com.clipboardai.ui.components.SecureClipboardCard
import com.clipboardai.ui.viewmodels.SearchViewModel
import com.google.gson.Gson

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onNavigateBack: () -> Unit = {},
    onNavigateToDetail: (Long) -> Unit = {},
    onFavoriteToggle: (Long) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    val searchResults by viewModel.searchResults.observeAsState(emptyList())
    val isLoading by viewModel.isLoading.observeAsState(false)
    
    val context = LocalContext.current
    val biometricAuthManager = remember { BiometricAuthManager(context) }
    val gson = remember { Gson() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Search") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // AI-Powered Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { 
                    searchQuery = it
                    viewModel.searchWithAI(it)
                },
                label = { Text("AI Search (e.g., 'find all addresses')") },
                leadingIcon = { Icon(Icons.Default.Search, "Search") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                searchQuery = ""
                                viewModel.clearSearch()
                            }
                        ) {
                            Icon(Icons.Default.Clear, "Clear")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                supportingText = {
                    Text(
                        "Try: 'phone numbers', 'emails from last week', 'addresses'",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Searching with AI...")
                    }
                }
            } else if (searchQuery.isNotEmpty() && searchResults.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No results found for '$searchQuery'",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                // Search Results
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    items(searchResults, key = { it.id }) { item ->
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
                                onFavoriteClick = { onFavoriteToggle(item.id) },
                                onCardClick = { onNavigateToDetail(item.id) }
                            )
                        } else {
                            EnrichedClipboardCard(
                                item = item,
                                enrichedContent = enrichedContent,
                                onFavoriteClick = { onFavoriteToggle(item.id) },
                                onCardClick = { onNavigateToDetail(item.id) },
                                onCopyClick = { /* Analytics or feedback */ }
                            )
                        }
                    }
                }
            }
        }
    }
}
