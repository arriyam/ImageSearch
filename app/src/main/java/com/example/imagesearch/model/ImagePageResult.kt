package com.example.imagesearch.model

data class ImagePageResult(
    val images: List<ImageItem>,
    val isEndReached: Boolean
)
