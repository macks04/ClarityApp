package com.clarity.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * MainActivity
 *
 * This activity hosts the Navigation Component setup.
 * It contains:
 *  - A NavHostFragment that swaps between fragments
 *  - A BottomNavigationView connected to the navController
 *
 * No business logic is handled here — only app navigation.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1) Find the NavHostFragment from the layout XML
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        // 2) Get the navigation controller from the NavHostFragment
        val navController = navHostFragment.navController

        // 3) Connect the bottom navigation bar with the navigation controller
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)
        bottomNav.setupWithNavController(navController)
    }
}

