package com.example.imagesearch.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.imagesearch.model.toImageDetailScreen
import com.example.imagesearch.model.toImageItem
import com.example.imagesearch.ui.imagedetails.ImageDetailScreen
import com.example.imagesearch.ui.imagelist.ImageListScreen

@Composable
fun ImageSearchNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: NavigationRoute,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable<NavigationRoute.ImageListScreen> {
            ImageListScreen(onImageClick = {
                navController.navigate(it.toImageDetailScreen())
            })
        }
        composable<NavigationRoute.ImageDetailScreen> {
            val imageDetailScreen = it.toRoute<NavigationRoute.ImageDetailScreen>()
            val imageItem = imageDetailScreen.toImageItem()
            ImageDetailScreen(imageItem)
        }
    }
}