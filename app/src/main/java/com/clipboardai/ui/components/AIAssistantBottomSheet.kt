package com.clipboardai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.clipboardai.ui.viewmodels.ClipboardDetailViewModel

data class QuickAction(
    val label: String,
    val prompt: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIAssistantBottomSheet(
    text: String,
    viewModel: ClipboardDetailViewModel,
    onDismiss: () -> Unit,
    onTextModified: (String) -> Unit
) {
    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var userQuery by remember { mutableStateOf("") }
    
    val aiResponse by viewModel.aiResponse.observeAsState("")
    val isProcessingAI by viewModel.isProcessingAI.observeAsState(false)
    val errorMessage by viewModel.errorMessage.observeAsState()
    
    val quickActions = listOf(
        QuickAction("Summarize", "Summarize this text"),
        QuickAction("Fix Grammar", "Fix grammar and spelling"),
        QuickAction("Make Formal", "Make it more formal"),
        QuickAction("Translate", "Translate to Spanish"),
        QuickAction("Explain", "Explain this in simple terms"),
        QuickAction("Expand", "Add more details"),
        QuickAction("Shorten", "Make this more concise")
    )
    
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .navigationBarsPadding()
        ) {
            Text(
                "AI Assistant",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                "Ask AI to modify or analyze your text",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Quick Actions
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(quickActions) { action ->
                    SuggestionChip(
                        onClick = { 
                            userQuery = action.prompt
                            viewModel.processWithAI(text, action.prompt)
                        },
                        label = { Text(action.label) },
                        enabled = !isProcessingAI
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // User Input
            OutlinedTextField(
                value = userQuery,
                onValueChange = { userQuery = it },
                label = { Text("How can I help modify this text?") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isProcessingAI,
                trailingIcon = {
                    IconButton(
                        onClick = {
                            if (userQuery.isNotBlank()) {
                                viewModel.processWithAI(text, userQuery)
                            }
                        },
                        enabled = userQuery.isNotBlank() && !isProcessingAI
                    ) {
                        if (isProcessingAI) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp))
                        } else {
                            Icon(Icons.Default.Send, "Send")
                        }
                    }
                },
                supportingText = {
                    if (errorMessage != null) {
                        Text(
                            text = errorMessage!!,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Original Text Preview
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        "Original Text:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (text.length > 200) "${text.take(200)}..." else text,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.height(60.dp)
                            .verticalScroll(rememberScrollState())
                    )
                }
            }
            
            // AI Response
            // if (aiResponse.isNotBlank()) {
            //     Spacer(modifier = Modifier.height(16.dp))
            //     
            //     Card(
            //         modifier = Modifier.fillMaxWidth(),
            //         colors = CardDefaults.cardColors(
            //             containerColor = MaterialTheme.colorScheme.secondaryContainer
            //         )
            //     ) {
            //         Column(modifier = Modifier.padding(16.dp)) {
            //             Text(
            //                 "AI Response:",
            //                 style = MaterialTheme.typography.labelMedium,
            //                 fontWeight = FontWeight.Bold,
            //                 color = MaterialTheme.colorScheme.primary
            //             )
            //             Spacer(modifier = Modifier.height(8.dp))
            //             
            //             Text(
            //                 text = aiResponse,
            //                 style = MaterialTheme.typography.bodyMedium,
            //                 modifier = Modifier
            //                     .height(120.dp)
            //                     .verticalScroll(rememberScrollState())
            //             )
            //             
            //             Spacer(modifier = Modifier.height(12.dp))
            //             
            //             Row(
            //                 modifier = Modifier.fillMaxWidth(),
            //                 horizontalArrangement = Arrangement.End
            //             ) {
            //                 TextButton(
            //                     onClick = { 
            //                         viewModel.clearAIResponse()
            //                     }
            //                 ) {
            //                     Text("Discard")
            //                 }
            //                 Spacer(modifier = Modifier.width(8.dp))
            //                 Button(
            //                     onClick = { 
            //                         onTextModified(aiResponse)
            //                         onDismiss()
            //                     }
            //                 ) {
            //                     Text("Use This")
            //                 }
            //             }
            //         }
            //     }
            // }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
