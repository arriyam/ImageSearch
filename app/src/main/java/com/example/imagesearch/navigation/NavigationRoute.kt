package com.example.imagesearch.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface NavigationRoute{
    @Serializable
    data object ImageListScreen : NavigationRoute
    @Serializable
    data class ImageDetailScreen(
        val id: String,
        val url: String,
        val title: String?,
        val description: String?
    ) : NavigationRoute
}
