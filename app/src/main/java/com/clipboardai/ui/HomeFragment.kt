package com.clipboardai.ui

import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.clipboardai.R
import com.clipboardai.data.ClipboardDatabase
import com.clipboardai.repository.ClipboardRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collect

class HomeFragment : Fragment() {
    
    private lateinit var clipboardManager: ClipboardManager
    private lateinit var statusText: TextView
    private lateinit var recyclerView: RecyclerView
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        
        statusText = view.findViewById(R.id.status_text)
        recyclerView = view.findViewById(R.id.clipboard_recycler)
        
        // Set up RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = SimpleAdapter()
        
        // Set up clipboard monitoring
        clipboardManager = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        
        // Monitor clipboard changes
        clipboardManager.addPrimaryClipChangedListener {
            handleClipboardChange()
        }
        
        // Load existing items from database
        loadClipboardItems()
        
        return view
    }
    
    private fun handleClipboardChange() {
        try {
            val clip = clipboardManager.primaryClip
            if (clip != null && clip.itemCount > 0) {
                val text = clip.getItemAt(0).text?.toString()
                if (!text.isNullOrEmpty() && !text.contains("ERROR") && !text.contains("LoadLibrary")) {
                    // Categorize the text
                    val category = categorizeText(text)
                    
                    // Update UI
                    statusText.text = "Last copied: $category - ${text.take(30)}..."
                    
                    // Update adapter with formatted text
                    val displayText = "[$category] $text"
                    (recyclerView.adapter as? SimpleAdapter)?.addItem(displayText)
                }
            }
        } catch (e: Exception) {
            // Ignore clipboard access errors
        }
    }
    
    private fun categorizeText(text: String): String {
        return when {
            text.matches(Regex(".*\\+?\\d{1,4}[\\s.-]?\\(?\\d{1,4}\\)?[\\s.-]?\\d{1,4}[\\s.-]?\\d{1,9}.*")) -> "📞 PHONE"
            text.contains("@") && text.contains(".") -> "📧 EMAIL"
            text.startsWith("http") || text.contains("www.") -> "🔗 LINK"
            text.matches(Regex(".*\\$\\d+.*")) || text.matches(Regex(".*\\d+\\.\\d{2}.*")) -> "💰 PRICE"
            text.matches(Regex(".*\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}.*")) -> "📅 DATE"
            text.matches(Regex(".*\\b[A-Z0-9]{4,8}\\b.*")) -> "🔑 CODE"
            text.length < 50 -> "📝 NOTE"
            else -> "📋 TEXT"
        }
    }
    
    private fun loadClipboardItems() {
        scope.launch {
            try {
                val db = ClipboardDatabase.getInstance(requireContext())
                val repository = ClipboardRepository(db.clipboardDao())
                
                val items = repository.getRecentItems(10)
                val texts = items.map { it.cleanedText }
                (recyclerView.adapter as? SimpleAdapter)?.setItems(texts)
            } catch (e: Exception) {
                statusText.text = "Database not available. Copy text to see it here."
            }
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
    
    // Glass Card Adapter
    inner class SimpleAdapter : RecyclerView.Adapter<SimpleAdapter.ViewHolder>() {
        private val items = mutableListOf<ClipboardItem>()
        
        fun addItem(text: String) {
            val category = categorizeText(text)
            val item = ClipboardItem(text, category, System.currentTimeMillis())
            items.add(0, item)
            notifyItemInserted(0)
        }
        
        fun setItems(newItems: List<String>) {
            items.clear()
            newItems.forEach { text ->
                val category = categorizeText(text)
                items.add(ClipboardItem(text, category, System.currentTimeMillis()))
            }
            notifyDataSetChanged()
        }
        
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_clipboard_glass, parent, false)
            return ViewHolder(view)
        }
        
        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.bind(item)
        }
        
        override fun getItemCount() = items.size
        
        inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            private val contentText: TextView = itemView.findViewById(R.id.clipboardContent)
            private val categoryIcon: TextView = itemView.findViewById(R.id.categoryIcon)
            private val timestamp: TextView = itemView.findViewById(R.id.timestamp)
            private val copyChip: View = itemView.findViewById(R.id.copyChip)
            private val favoriteChip: View = itemView.findViewById(R.id.favoriteChip)
            
            fun bind(item: ClipboardItem) {
                contentText.text = item.text
                categoryIcon.text = item.category.split(" ")[0] // Get emoji only
                
                // Format timestamp
                val timeDiff = System.currentTimeMillis() - item.timestamp
                timestamp.text = when {
                    timeDiff < 60000 -> "Just now"
                    timeDiff < 3600000 -> "${timeDiff / 60000} min ago"
                    timeDiff < 86400000 -> "${timeDiff / 3600000} hours ago"
                    else -> "${timeDiff / 86400000} days ago"
                }
                
                // Set up click listeners
                copyChip.setOnClickListener {
                    val clipboard = context?.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                    val clip = android.content.ClipData.newPlainText("Copied", item.text)
                    clipboard?.setPrimaryClip(clip)
                }
            }
        }
    }
    
    data class ClipboardItem(
        val text: String,
        val category: String,
        val timestamp: Long
    )
}
