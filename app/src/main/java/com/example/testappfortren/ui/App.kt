@file:Suppress("COMPOSE_APPLIER_CALL_MISMATCH")

package com.example.testappfortren.ui

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.compose.rememberNavController
import com.example.testappfortren.navigation.AppNavHost
import com.example.testappfortren.navigation.Tab
import com.example.testappfortren.navigation.navigateToTab
import com.example.testappfortren.ui.components.AppBottomBar
import com.example.testappfortren.ui.theme.TestAppForTrenTheme
import com.example.testappfortren.ui.theme.Theme
import java.net.URL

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
    WebPageScreen("https://antitrainer.online/knowledge_base")

}

@Composable
fun WebPageScreen(url: String){
    var isLoading by remember { mutableStateOf(true) }
    val context = LocalContext.current

    val webView = remember {
        WebView(context).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = object : WebViewClient(){
                override fun onPageFinished(view: WebView?, url: String?) {
                    isLoading = false
                }
            }

        }
    }
    LaunchedEffect(url) {
        isLoading = true
        webView.loadUrl(url)
    }
        AndroidView(
            factory = {webView},
            modifier = Modifier.fillMaxSize()
        )

}

@Composable
fun ProfileScreen() {
    Text("ProfileScreen")
}
