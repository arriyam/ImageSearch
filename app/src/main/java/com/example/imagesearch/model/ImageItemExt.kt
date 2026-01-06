package com.example.imagesearch.model

import com.example.imagesearch.navigation.NavigationRoute

fun ImageItem.toImageDetailScreen() = NavigationRoute.ImageDetailScreen(
    id = id,
    url = url,
    title = title,
    description = description
)

fun NavigationRoute.ImageDetailScreen.toImageItem() = ImageItem(
    id = id,
    url = url,
    title = title,
    description = description
)
