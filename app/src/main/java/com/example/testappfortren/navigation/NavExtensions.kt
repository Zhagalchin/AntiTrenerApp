package com.example.testappfortren.navigation

import androidx.navigation.NavController

fun NavController.navigateToTab(route: String) {
    navigate(route) {
        launchSingleTop = true
        restoreState = true
        popUpTo(graph.startDestinationId) { saveState = true }
    }
}