package com.me.nestednavigationbar.core.utils

import android.util.Patterns
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.CoroutineScope

fun String.isValidEmail(): Boolean {
    return this.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(this).matches()
}

fun String.isValidPassword(): Boolean {
    return this.length >= Constants.PASSWORD_MIN_LENGTH
}

@Composable
fun <T> LaunchedEffectOnce(
    key1: T,
    block: suspend CoroutineScope.() -> Unit
) {
    LaunchedEffect(key1 = key1, block = block)
}