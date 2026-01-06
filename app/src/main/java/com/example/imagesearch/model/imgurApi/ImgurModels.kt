package com.example.imagesearch.model.imgurApi

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImgurGallerySearchResponse(
    val data: List<ImgurGalleryItem>
)

@Serializable
data class ImgurGalleryItem(
    val id: String,
    val title: String?,
    val images: List<ImgurGalleryImage>? = null,
    val description: String? = null
)

@Serializable
data class ImgurGalleryImage(
    @SerialName("link")
    val url: String,
    val width: Int,
    val height: Int,
    val type: String
)

