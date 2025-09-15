package com.me.nestednavigationbar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import com.me.nestednavigationbar.navigation.MainNavigation
import com.me.nestednavigationbar.data.local.PreferencesHelper
import com.me.nestednavigationbar.ui.theme.NestedNavigationBarTheme

class MainActivity : ComponentActivity() {
    private lateinit var preferencesHelper: PreferencesHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        preferencesHelper = PreferencesHelper(this)

        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                try {
                    if (preferencesHelper.isUserLoggedIn()) {
                        finish()
                    } else {
                        // 允许默认返回行为
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                    }
                } catch (e: Exception) {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        }
        onBackPressedDispatcher.addCallback(this, callback)

        setContent {
            NestedNavigationBarTheme {
                MainNavigation(preferencesHelper = preferencesHelper)
            }
        }
    }
}