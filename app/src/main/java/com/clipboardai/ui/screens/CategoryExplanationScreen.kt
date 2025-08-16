package com.clipboardai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clipboardai.data.ClipboardCategory

data class CategoryInfo(
    val category: ClipboardCategory,
    val icon: String,
    val name: String,
    val description: String,
    val examples: List<String> = emptyList()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryExplanationScreen(
    onNavigateBack: () -> Unit = {}
) {
    val categories = listOf(
        CategoryInfo(
            category = ClipboardCategory.CONTACT,
            icon = "📞",
            name = "Contacts",
            description = "Phone numbers, emails, social handles",
            examples = listOf("+1-555-0123", "john@example.com", "@username")
        ),
        CategoryInfo(
            category = ClipboardCategory.ADDRESS,
            icon = "📍",
            name = "Addresses",
            description = "Locations, GPS coordinates",
            examples = listOf("123 Main St", "40.7128° N, 74.0060° W")
        ),
        CategoryInfo(
            category = ClipboardCategory.LINK,
            icon = "🔗",
            name = "Links",
            description = "URLs and web resources",
            examples = listOf("https://example.com", "www.website.org")
        ),
        CategoryInfo(
            category = ClipboardCategory.CODE,
            icon = "🔑",
            name = "Codes",
            description = "OTPs, passwords, tracking numbers",
            examples = listOf("ABC123", "1Z999AA1", "Order #12345")
        ),
        CategoryInfo(
            category = ClipboardCategory.MESSAGE,
            icon = "💬",
            name = "Messages",
            description = "Notes, drafts, quotes",
            examples = listOf("Meeting notes", "Draft email", "Inspirational quote")
        ),
        CategoryInfo(
            category = ClipboardCategory.FINANCIAL,
            icon = "💰",
            name = "Financial",
            description = "Prices, account numbers",
            examples = listOf("$99.99", "Account: 1234567890", "Invoice #2024-001")
        ),
        CategoryInfo(
            category = ClipboardCategory.SCHEDULE,
            icon = "📅",
            name = "Schedule",
            description = "Dates, times, appointments",
            examples = listOf("2024/01/15 14:30", "Meeting at 3 PM", "Dec 25")
        ),
        CategoryInfo(
            category = ClipboardCategory.IDENTITY,
            icon = "🆔",
            name = "Identity",
            description = "IDs, documents",
            examples = listOf("ID: 123-45-6789", "Passport: A12345678")
        ),
        CategoryInfo(
            category = ClipboardCategory.PRODUCT,
            icon = "📦",
            name = "Products",
            description = "Shopping items, models",
            examples = listOf("iPhone 15 Pro", "SKU: PROD-001", "Model: XYZ-123")
        ),
        CategoryInfo(
            category = ClipboardCategory.GENERAL,
            icon = "📋",
            name = "General",
            description = "Everything else",
            examples = listOf("Random text", "Mixed content")
        )
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Category Guide") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "Smart Categories",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                Text(
                    "Gemma AI automatically categorizes your clipboard items into these smart categories:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            
            items(categories) { categoryInfo ->
                CategoryExplanationCard(categoryInfo)
            }
            
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "How It Works",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "• AI analyzes your clipboard content in real-time\n" +
                            "• Extracts structured data like emails, phones, addresses\n" +
                            "• Assigns categories based on content patterns\n" +
                            "• Protects sensitive content with authentication",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoryExplanationCard(categoryInfo: CategoryInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = categoryInfo.icon,
                    fontSize = 32.sp,
                    modifier = Modifier.padding(end = 12.dp)
                )
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = categoryInfo.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = categoryInfo.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            if (categoryInfo.examples.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    "Examples:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    categoryInfo.examples.forEach { example ->
                        AssistChip(
                            onClick = { },
                            label = { 
                                Text(
                                    example,
                                    style = MaterialTheme.typography.labelSmall
                                ) 
                            },
                            modifier = Modifier.height(28.dp)
                        )
                    }
                }
            }
            
            // Security Badge for Sensitive Categories
            if (categoryInfo.category.isSensitive()) {
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(4.dp)
                        )
                        .padding(8.dp)
                ) {
                    Icon(
                        Icons.Default.Security,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "Requires authentication to view",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
