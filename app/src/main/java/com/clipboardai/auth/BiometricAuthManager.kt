package com.clipboardai.auth

import android.content.Context
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.clipboardai.data.ClipboardCategory

/**
 * Manager class for handling biometric authentication for sensitive content
 */
class BiometricAuthManager(private val context: Context) {
    
    private var onAuthSuccess: (() -> Unit)? = null
    private var onAuthError: ((String) -> Unit)? = null
    
    fun isAuthenticationAvailable(): Boolean {
        val biometricManager = BiometricManager.from(context)
        return when (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK)) {
            BiometricManager.BIOMETRIC_SUCCESS -> true
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> false
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> false
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> false
            else -> false
        }
    }
    
    fun authenticateForSensitiveContent(
        activity: FragmentActivity,
        category: ClipboardCategory,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (!isSensitiveCategory(category)) {
            onSuccess()
            return
        }
        
        if (!isAuthenticationAvailable()) {
            onError("Biometric authentication not available")
            return
        }
        
        this.onAuthSuccess = onSuccess
        this.onAuthError = onError
        
        val executor = ContextCompat.getMainExecutor(context)
        val biometricPrompt = BiometricPrompt(
            activity,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(
                    result: BiometricPrompt.AuthenticationResult
                ) {
                    super.onAuthenticationSucceeded(result)
                    this@BiometricAuthManager.onAuthSuccess?.invoke()
                }
                
                override fun onAuthenticationError(
                    errorCode: Int,
                    errString: CharSequence
                ) {
                    super.onAuthenticationError(errorCode, errString)
                    this@BiometricAuthManager.onAuthError?.invoke(errString.toString())
                }
                
                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    this@BiometricAuthManager.onAuthError?.invoke("Authentication failed")
                }
            }
        )
        
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Authentication Required")
            .setSubtitle("This content requires authentication to view")
            .setDescription("Category: ${category.displayName}")
            .setNegativeButtonText("Cancel")
            .build()
        
        biometricPrompt.authenticate(promptInfo)
    }
    
    fun isSensitiveCategory(category: ClipboardCategory): Boolean {
        return category.isSensitive()
    }
    
    /**
     * Get authentication status message
     */
    fun getAuthenticationStatusMessage(): String {
        val biometricManager = BiometricManager.from(context)
        return when (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK)) {
            BiometricManager.BIOMETRIC_SUCCESS -> "Biometric authentication available"
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> "No biometric features available"
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> "Biometric features are currently unavailable"
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> "No biometrics enrolled"
            BiometricManager.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED -> "Security update required"
            BiometricManager.BIOMETRIC_ERROR_UNSUPPORTED -> "Biometric authentication not supported"
            BiometricManager.BIOMETRIC_STATUS_UNKNOWN -> "Authentication status unknown"
            else -> "Authentication status unknown"
        }
    }
    
    /**
     * Check if device supports any form of authentication
     */
    fun hasAnyAuthentication(): Boolean {
        val biometricManager = BiometricManager.from(context)
        return biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_WEAK or 
            BiometricManager.Authenticators.DEVICE_CREDENTIAL
        ) == BiometricManager.BIOMETRIC_SUCCESS
    }
    
    /**
     * Authenticate with device credential fallback
     */
    fun authenticateWithFallback(
        activity: FragmentActivity,
        category: ClipboardCategory,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (!isSensitiveCategory(category)) {
            onSuccess()
            return
        }
        
        this.onAuthSuccess = onSuccess
        this.onAuthError = onError
        
        val executor = ContextCompat.getMainExecutor(context)
        val biometricPrompt = BiometricPrompt(
            activity,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(
                    result: BiometricPrompt.AuthenticationResult
                ) {
                    super.onAuthenticationSucceeded(result)
                    this@BiometricAuthManager.onAuthSuccess?.invoke()
                }
                
                override fun onAuthenticationError(
                    errorCode: Int,
                    errString: CharSequence
                ) {
                    super.onAuthenticationError(errorCode, errString)
                    this@BiometricAuthManager.onAuthError?.invoke(errString.toString())
                }
                
                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    this@BiometricAuthManager.onAuthError?.invoke("Authentication failed")
                }
            }
        )
        
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Authentication Required")
            .setSubtitle("This content requires authentication to view")
            .setDescription("Category: ${category.displayName}")
            .setAllowedAuthenticators(
                BiometricManager.Authenticators.BIOMETRIC_WEAK or 
                BiometricManager.Authenticators.DEVICE_CREDENTIAL
            )
            .build()
        
        biometricPrompt.authenticate(promptInfo)
    }
}
