package com.scrolless.app.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import kotlinx.serialization.Serializable

/**
 * List of screens for [MainActivity]
 */
@Serializable
sealed interface ScrollessRoute : NavKey {
    @Serializable
    data object Home : ScrollessRoute

    @Serializable
    data object Settings : ScrollessRoute
}

@Composable
fun rememberScrollessAppState(backStack: NavBackStack<NavKey> = rememberNavBackStack(ScrollessRoute.Home)) =
    remember(backStack) {
        ScrollessAppState(backStack)
    }

class ScrollessAppState(val backStack: NavBackStack<NavKey>) {
    fun navigateToSettings() {
        if (backStack.lastOrNull() != ScrollessRoute.Settings) {
            backStack.add(ScrollessRoute.Settings)
        }
    }

    fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }
}
