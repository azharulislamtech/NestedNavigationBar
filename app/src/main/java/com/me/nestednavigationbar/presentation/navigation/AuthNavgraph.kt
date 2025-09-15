package com.me.nestednavigationbar.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.me.nestednavigationbar.data.local.PreferencesHelper
import com.me.nestednavigationbar.navigation.NavGraphs
import com.me.nestednavigationbar.navigation.Screen
import com.me.nestednavigationbar.presentation.screens.auth.ForgotPasswordScreen
import com.me.nestednavigationbar.presentation.screens.auth.SignInScreen
import com.me.nestednavigationbar.presentation.screens.auth.SignUpScreen

fun NavGraphBuilder.authNavGraph(
    navController: NavController,
    preferencesHelper: PreferencesHelper
) {
    navigation(
        startDestination = Screen.SignIn.route,
        route = NavGraphs.AUTH
    ) {
        composable(Screen.SignIn.route) {
            SignInScreen(
                onSignInSuccess = {
                    preferencesHelper.setUserLoggedIn(true)
                    preferencesHelper.setFirstTimeLaunch(false)
                    navController.navigate(NavGraphs.HOME) {
                        popUpTo(NavGraphs.AUTH) { inclusive = true }
                    }
                },
                onSignUpClick = {
                    navController.navigate(Screen.SignUp.route)
                },
                onForgotPasswordClick = {
                    navController.navigate(Screen.ForgotPassword.route)
                }
            )
        }

        composable(Screen.SignUp.route) {
            SignUpScreen(
                onSignUpSuccess = {
                    preferencesHelper.setUserLoggedIn(true)
                    preferencesHelper.setFirstTimeLaunch(false)
                    navController.navigate(NavGraphs.HOME) {
                        popUpTo(NavGraphs.AUTH) { inclusive = true }
                    }
                },
                onSignInClick = {
                    navController.navigate(Screen.SignIn.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
