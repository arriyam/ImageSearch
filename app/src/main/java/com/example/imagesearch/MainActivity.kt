package com.example.imagesearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.imagesearch.navigation.ImageSearchNavGraph
import com.example.imagesearch.navigation.NavigationRoute
import com.example.imagesearch.ui.theme.ImageSearchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImageSearchTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ImageSearchNavGraph(
                        navController = navController,
                        startDestination = NavigationRoute.ImageListScreen,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}