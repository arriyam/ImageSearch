package com.example.imagesearch.model

import kotlinx.serialization.Serializable

@Serializable
data class ImageItem(
    val id: String,
    val url: String,
    val title: String?,
    val description: String?
)
