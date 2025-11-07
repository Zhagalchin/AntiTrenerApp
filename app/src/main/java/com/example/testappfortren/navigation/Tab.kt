package com.example.testappfortren.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon


enum class Tab(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    Programs("tab_programs", "Тренировки", Icons.Filled.FitnessCenter),
    Reference("tab_reference", "Справочник", Icons.Filled.MenuBook),
    Profile("tab_profile", "Профиль", Icons.Filled.Person)
}
