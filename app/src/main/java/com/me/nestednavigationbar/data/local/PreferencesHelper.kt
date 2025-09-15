package com.me.nestednavigationbar.data.local

import android.content.Context

class PreferencesHelper(private val context: Context) {
    private val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    fun setFirstTimeLaunch(isFirstTime: Boolean) {
        prefs.edit().putBoolean("is_first_time", isFirstTime).apply()
    }

    fun isFirstTimeLaunch(): Boolean {
        return prefs.getBoolean("is_first_time", true)
    }

    fun setUserLoggedIn(isLoggedIn: Boolean) {
        prefs.edit().putBoolean("is_logged_in", isLoggedIn).apply()
    }

    fun isUserLoggedIn(): Boolean {
        return prefs.getBoolean("is_logged_in", false)
    }
}