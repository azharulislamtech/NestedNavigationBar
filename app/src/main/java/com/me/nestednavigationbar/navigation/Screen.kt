package com.me.nestednavigationbar.navigation

sealed class Screen(val route: String) {
    // Onboarding Nav Graph
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")

    // Auth Nav Graph
    object SignIn : Screen("sign_in")
    object SignUp : Screen("sign_up")
    object ForgotPassword : Screen("forgot_password")

    // Home Nav Graph
    object Home : Screen("home")
    object Sale : Screen("sale")
    object Buy : Screen("buy")
    object Customer : Screen("customer")
    object Report : Screen("report")
}