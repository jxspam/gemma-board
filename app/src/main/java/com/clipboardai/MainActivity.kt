package com.clipboardai

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Set up navigation
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Set up bottom navigation
        findViewById<BottomNavigationView>(R.id.bottom_navigation)
            ?.setupWithNavController(navController)

        // TODO: Check and request accessibility service permission
        checkAccessibilityService()
    }

    private fun checkAccessibilityService() {
        // TODO: Implementation for checking if accessibility service is enabled
        // and prompting user to enable it if not
    }
}
