package com.example.testappfortren.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.testappfortren.navigation.AppNavHost
import com.example.testappfortren.navigation.Tab
import com.example.testappfortren.navigation.navigateToTab
import com.example.testappfortren.ui.components.AppBottomBar
import com.example.testappfortren.ui.theme.TestAppForTrenTheme
import com.example.testappfortren.ui.theme.Theme

@Composable
fun App(){
    TestAppForTrenTheme {
        val navController = rememberNavController()
        val tabs = remember { Tab.entries.toTypedArray() }
        var selectedTab by rememberSaveable { mutableIntStateOf(Tab.Programs.ordinal) }

        Scaffold(
            bottomBar = {
                AppBottomBar(
                    tabs = tabs,
                    selected = selectedTab,
                    onSelect = {index ->
                        selectedTab = index
                        navController.navigateToTab(tabs[index].route)
                    }
                )
            },
            contentWindowInsets = WindowInsets.statusBars,
            containerColor = Theme.colors.backGroundBlack
        ) {paddingValues ->
            AppNavHost(
                navController = navController,
                startRoute = Tab.Programs.route,
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}






@Composable
fun ReferenceScreen() {
    LazyColumn {
        items(count = 1000){
            Text("ReferenceScreen")
        }
    }

}

@Composable
fun ProfileScreen() {
    Text("ProfileScreen")
}
