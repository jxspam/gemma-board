package com.clipboardai.components

import android.content.Context
import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import android.util.AttributeSet
import com.clipboardai.R
import com.google.android.material.card.MaterialCardView

class GlassCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : MaterialCardView(context, attrs, defStyleAttr) {
    
    init {
        // Glass effect setup
        radius = 20f * resources.displayMetrics.density
        strokeWidth = (1 * resources.displayMetrics.density).toInt()
        strokeColor = context.getColor(R.color.glass_border_light)
        setCardBackgroundColor(context.getColor(R.color.glass_surface_08))
        cardElevation = 0f // No elevation, use custom shadow
        maxCardElevation = 0f
        
        // Set the custom background
        setBackgroundResource(R.drawable.glass_card_background)
        
        // Remove blur effect - it was making content unreadable
        // The glass effect comes from the translucent background
        // not from blurring the content
        
        // Add padding for content
        setContentPadding(
            (16 * resources.displayMetrics.density).toInt(),
            (16 * resources.displayMetrics.density).toInt(),
            (16 * resources.displayMetrics.density).toInt(),
            (16 * resources.displayMetrics.density).toInt()
        )
    }
    
    fun animateHover() {
        animate()
            .scaleX(1.02f)
            .scaleY(1.02f)
            .setDuration(200)
            .start()
    }
    
    fun animateNormal() {
        animate()
            .scaleX(1.0f)
            .scaleY(1.0f)
            .setDuration(200)
            .start()
    }
}
