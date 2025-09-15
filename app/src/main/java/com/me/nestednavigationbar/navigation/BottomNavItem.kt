package com.me.nestednavigationbar.navigation

import android.R

data class BottomNavItem(
    val screen: Screen,
    val title: String,
    val icon: Int // You can use ImageVector or drawable resource
)
val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Home", R.drawable.ic_menu_more),
    BottomNavItem(Screen.Sale, "Sale", R.drawable.ic_menu_delete),
    BottomNavItem(Screen.Buy, "Buy", R.drawable.ic_menu_add),
    BottomNavItem(Screen.Customer, "Customer", R.drawable.ic_menu_myplaces),
    BottomNavItem(Screen.Report, "Report", R.drawable.ic_menu_report_image)
)
