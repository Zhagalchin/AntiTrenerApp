package com.example.testappfortren.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.testappfortren.feature_programs.ProgramsScreen
import com.example.testappfortren.ui.ProfileScreen
import com.example.testappfortren.ui.ReferenceScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    startRoute: String,
    modifier: Modifier = Modifier
){
    NavHost(navController, startDestination =  startRoute, modifier =  modifier){
        navigation(startDestination = Screen.Programs.route, route = Tab.Programs.route){
            composable(Screen.Programs.route) {
                ProgramsScreen()
            }
        }
        navigation(startDestination = Screen.Profile.route, route = Tab.Profile.route){
            composable(Screen.Profile.route){
                ProfileScreen()
            }
        }
        navigation(startDestination = Screen.Reference.route, route = Tab.Reference.route){
            composable(Screen.Reference.route){
                ReferenceScreen()
            }
        }
    }
}