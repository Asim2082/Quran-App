package com.example.quranapp.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.quranapp.R
import com.example.quranapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration
    private val tabHistory = mutableListOf<Int>()
    private var isBackNavigation = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom,
            )
            insets
        }
        val bottomNavigationView = binding.bottomNavigationView
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as NavHostFragment
        navController = navHostFragment.navController
        setSupportActionBar(binding.toolbar)
        appBarConfiguration = AppBarConfiguration(setOf(R.id.quranFragment))
        setupActionBarWithNavController(navController, appBarConfiguration)
        bottomNavigationView.setOnItemSelectedListener { item ->
            val currentTab = bottomNavigationView.selectedItemId
            if (currentTab == item.itemId) {
                true
            } else {
                val navigated = NavigationUI.onNavDestinationSelected(item, navController)
                if (navigated && !isBackNavigation) {
                    tabHistory.add(currentTab)
                }
                navigated
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val topLevelDestinations = setOf(
            R.id.quranFragment,
            R.id.hadithFragment,
            R.id.favoritesFragment,
        )
        if ((navController.currentDestination?.id in topLevelDestinations) && tabHistory.isNotEmpty()) {
            val previousTab = tabHistory.removeAt(tabHistory.lastIndex)
            isBackNavigation = true
            binding.bottomNavigationView.selectedItemId = previousTab
            isBackNavigation = false
            return true
        }
        return navController.navigateUp(appBarConfiguration) ||
                super.onSupportNavigateUp()
    }
}
