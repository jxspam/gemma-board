package com.clipboardai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.clipboardai.data.ClipboardCategory
import com.clipboardai.data.ClipboardEntity
import com.clipboardai.ui.components.SimpleSwipeableCard
import com.clipboardai.ui.viewmodels.MainViewModel
import com.clipboardai.ui.viewmodels.SortOrder
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreenV2(
    mainViewModel: MainViewModel,
    onNavigateToDetail: (Long) -> Unit = {},
    onNavigateToSearch: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(0) }
    val clipboardItems by mainViewModel.clipboardItems.collectAsStateWithLifecycle()
    val isLoading by mainViewModel.isLoading.observeAsState(false)
    val scope = rememberCoroutineScope()
    
    // Refresh items when screen loads and resumes
    LaunchedEffect(Unit) {
        mainViewModel.refreshItems()
    }
    
    // Keep refreshing periodically when visible
    LaunchedEffect(selectedTab) {
        if (selectedTab == 0) {
            mainViewModel.refreshItems()
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = {
                        Icon(
                            if (selectedTab == 0) Icons.Filled.History else Icons.Outlined.History,
                            contentDescription = "History"
                        )
                    },
                    label = { Text("History") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { 
                        selectedTab = 1
                        onNavigateToSearch()
                    },
                    icon = {
                        Icon(
                            if (selectedTab == 1) Icons.Filled.Search else Icons.Outlined.Search,
                            contentDescription = "AI Search"
                        )
                    },
                    label = { Text("AI Search") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { 
                        selectedTab = 2
                        onNavigateToSettings()
                    },
                    icon = {
                        Icon(
                            if (selectedTab == 2) Icons.Filled.Settings else Icons.Outlined.Settings,
                            contentDescription = "Settings"
                        )
                    },
                    label = { Text("Settings") }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (selectedTab) {
                0 -> {
                    val selectedCategory by mainViewModel.selectedCategory.collectAsStateWithLifecycle()
                    val showFavoritesOnly by mainViewModel.showFavoritesOnly.collectAsStateWithLifecycle()
                    val sortOrder by mainViewModel.sortOrder.collectAsStateWithLifecycle()
                    
                    ClipboardHistoryTab(
                        clipboardItems = clipboardItems,
                        isLoading = isLoading,
                        onItemClick = { itemId ->
                            // Increment access count when viewing details
                            mainViewModel.incrementAccessCount(itemId)
                            onNavigateToDetail(itemId)
                        },
                        onRefresh = { mainViewModel.refreshItems() },
                        onDeleteItem = { mainViewModel.deleteItem(it) },
                        onFavoriteItem = { mainViewModel.toggleFavorite(it) },
                        selectedCategory = selectedCategory,
                        showFavoritesOnly = showFavoritesOnly,
                        sortOrder = sortOrder,
                        onCategorySelected = { mainViewModel.setCategory(it) },
                        onToggleFavorites = { mainViewModel.toggleFavoritesOnly() },
                        onSortOrderChanged = { mainViewModel.setSortOrder(it) }
                    )
                }
                1 -> {
                    // AI Search tab - handled by navigation
                }
                2 -> {
                    // Settings tab - handled by navigation
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClipboardHistoryTab(
    clipboardItems: List<ClipboardEntity>,
    isLoading: Boolean,
    onItemClick: (Long) -> Unit,
    onRefresh: () -> Unit,
    onDeleteItem: (Long) -> Unit,
    onFavoriteItem: (Long) -> Unit,
    selectedCategory: ClipboardCategory? = null,
    showFavoritesOnly: Boolean = false,
    sortOrder: SortOrder = SortOrder.DATE_DESC,
    onCategorySelected: (ClipboardCategory?) -> Unit = {},
    onToggleFavorites: () -> Unit = {},
    onSortOrderChanged: (SortOrder) -> Unit = {}
) {
    var showSortMenu by remember { mutableStateOf(false) }
    var showFilterSheet by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header (non-clickable)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer,
            tonalElevation = 0.dp
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "Clipboard History",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "${clipboardItems.size} items",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    }
                    Row {
                        IconButton(onClick = { showFilterSheet = true }) {
                            Icon(
                                Icons.Default.FilterList, 
                                contentDescription = "Filter",
                                tint = if (selectedCategory != null || showFavoritesOnly) 
                                    MaterialTheme.colorScheme.primary 
                                else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Box {
                            IconButton(onClick = { showSortMenu = true }) {
                                Icon(Icons.Default.Sort, contentDescription = "Sort")
                            }
                            DropdownMenu(
                                expanded = showSortMenu,
                                onDismissRequest = { showSortMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Newest First") },
                                    onClick = {
                                        onSortOrderChanged(SortOrder.DATE_DESC)
                                        showSortMenu = false
                                    },
                                    leadingIcon = {
                                        if (sortOrder == SortOrder.DATE_DESC) {
                                            Icon(Icons.Default.Check, contentDescription = null)
                                        }
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Oldest First") },
                                    onClick = {
                                        onSortOrderChanged(SortOrder.DATE_ASC)
                                        showSortMenu = false
                                    },
                                    leadingIcon = {
                                        if (sortOrder == SortOrder.DATE_ASC) {
                                            Icon(Icons.Default.Check, contentDescription = null)
                                        }
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Most Accessed") },
                                    onClick = {
                                        onSortOrderChanged(SortOrder.ACCESS_COUNT)
                                        showSortMenu = false
                                    },
                                    leadingIcon = {
                                        if (sortOrder == SortOrder.ACCESS_COUNT) {
                                            Icon(Icons.Default.Check, contentDescription = null)
                                        }
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Alphabetical") },
                                    onClick = {
                                        onSortOrderChanged(SortOrder.ALPHABETICAL)
                                        showSortMenu = false
                                    },
                                    leadingIcon = {
                                        if (sortOrder == SortOrder.ALPHABETICAL) {
                                            Icon(Icons.Default.Check, contentDescription = null)
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
                
                // Active filters display
                if (selectedCategory != null || showFavoritesOnly) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (showFavoritesOnly) {
                            FilterChip(
                                selected = true,
                                onClick = onToggleFavorites,
                                label = { Text("Favorites") },
                                leadingIcon = {
                                    Icon(
                                        Icons.Default.Star,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            )
                        }
                        selectedCategory?.let { category ->
                            FilterChip(
                                selected = true,
                                onClick = { onCategorySelected(null) },
                                label = { Text(category.name) },
                                leadingIcon = {
                                    Icon(
                                        getCategoryIcon(category.name),
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                trailingIcon = {
                                    Icon(
                                        Icons.Default.Close,
                                        contentDescription = "Clear",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }

        // Content
        if (isLoading && clipboardItems.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (clipboardItems.isEmpty()) {
            EmptyState()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(clipboardItems, key = { it.id }) { item ->
                    SimpleSwipeableCard(
                        item = item,
                        onClick = { onItemClick(item.id) },
                        onDelete = { onDeleteItem(item.id) },
                        onFavorite = { onFavoriteItem(item.id) }
                    )
                }
            }
        }
        
        // Filter bottom sheet
        if (showFilterSheet) {
            ModalBottomSheet(
                onDismissRequest = { showFilterSheet = false }
            ) {
                FilterBottomSheetContent(
                    selectedCategory = selectedCategory,
                    showFavoritesOnly = showFavoritesOnly,
                    onCategorySelected = onCategorySelected,
                    onToggleFavorites = onToggleFavorites,
                    onDismiss = { showFilterSheet = false }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheetContent(
    selectedCategory: ClipboardCategory?,
    showFavoritesOnly: Boolean,
    onCategorySelected: (ClipboardCategory?) -> Unit,
    onToggleFavorites: () -> Unit,
    onDismiss: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(bottom = 32.dp)
    ) {
        Text(
            "Filters",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Favorites toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFB800),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    "Favorites only",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Switch(
                checked = showFavoritesOnly,
                onCheckedChange = { onToggleFavorites() }
            )
        }
        
        Divider(modifier = Modifier.padding(vertical = 16.dp))
        
        Text(
            "Categories",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        // Category filters
        val categories = listOf(
            null to "All Categories",
            ClipboardCategory.LINK to "Links",
            ClipboardCategory.CONTACT to "Contacts",
            ClipboardCategory.FINANCIAL to "Financial",
            ClipboardCategory.CODE to "Code",
            ClipboardCategory.SCHEDULE to "Schedule",
            ClipboardCategory.GENERAL to "General"
        )
        
        categories.forEach { (category, label) ->
            FilterChip(
                selected = selectedCategory == category,
                onClick = { 
                    onCategorySelected(category)
                    onDismiss()
                },
                label = { Text(label) },
                leadingIcon = if (category != null) {
                    {
                        Icon(
                            getCategoryIcon(category.name),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                } else null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClipboardItemCard(
    item: ClipboardEntity,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    onFavorite: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()) }
    
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = when (item.category) {
                ClipboardCategory.LINK -> MaterialTheme.colorScheme.primaryContainer
                ClipboardCategory.CONTACT -> MaterialTheme.colorScheme.secondaryContainer
                ClipboardCategory.FINANCIAL -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Category badge and actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Category chip
                AssistChip(
                    onClick = { },
                    label = { 
                    Text(
                        item.category.name,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = getCategoryIcon(item.category.name),
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.height(28.dp)
                )
                
                // Actions
                Row {
                    IconButton(
                        onClick = onFavorite,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            if (item.isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                            contentDescription = "Favorite",
                            modifier = Modifier.size(20.dp),
                            tint = if (item.isFavorite) Color(0xFFFFB800) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Outlined.Delete,
                            contentDescription = "Delete",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Content preview
            Text(
                text = item.cleanedText,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth()
            )
            
            // AI Summary if available (enrichedData field)
            if (!item.enrichedData.isNullOrEmpty() && item.enrichedData != "{}") {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = "AI",
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "AI processed",
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Metadata
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = dateFormat.format(item.timestamp),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
                item.sourceApp?.let { app ->
                    Text(
                        text = "from $app",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyState() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                Icons.Default.ContentPaste,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "No clipboard items yet",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Copy any text to get started",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            )
        }
    }
}

fun getCategoryIcon(category: String) = when (category) {
    "LINK" -> Icons.Default.Link
    "CONTACT" -> Icons.Default.Person
    "FINANCIAL" -> Icons.Default.AttachMoney
    "CODE" -> Icons.Default.Code
    "SCHEDULE" -> Icons.Default.CalendarToday
    else -> Icons.Default.Description
}
