package com.example.imagesearch.repository

import arrow.core.Either
import com.example.imagesearch.BuildConfig
import com.example.imagesearch.model.ImageItem
import com.example.imagesearch.model.SearchSortType
import com.example.imagesearch.model.imgurApi.ImgurGallerySearchResponse
import com.example.imagesearch.model.imgurApi.ImgurImageTypes
import com.example.imagesearch.network.jsonFormat
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.header

class ImageRepositoryImpl(baseClient: HttpClient) : ImageRepository {
    private val client = baseClient.config {
        defaultRequest {
            header(AUTHORIZATION, "$CLIENT_ID ${BuildConfig.IMGUR_CLIENT_ID}")
        }
    }

    override suspend fun getImages(
        query: String,
        sortType: SearchSortType,
        page: Int
    ): Either<Throwable, List<ImageItem>> {
        return try {
            val data: String =
                client.get("${IMGUR_API_HOST}/${sortType.value}/$page?q=$query").body()

            val response = jsonFormat.decodeFromString<ImgurGallerySearchResponse>(data)

            val results = response.data.mapNotNull { imgurGalleryItem ->
                val image = imgurGalleryItem.images?.firstOrNull { it.type == ImgurImageTypes.JPEG.value || it.type == ImgurImageTypes.PNG.value }
                val url = image?.url

                if (url != null) {
                    ImageItem(
                        id = imgurGalleryItem.id,
                        url = url,
                        title = imgurGalleryItem.title,
                        description = imgurGalleryItem.description
                    )
                } else {
                    null
                }
            }
            Either.Right(results)
        } catch (e: Exception) {
            Either.Left(e)
        }
    }

    companion object {
        private const val AUTHORIZATION = "Authorization"
        private const val CLIENT_ID = "Client-ID"
        private const val IMGUR_API_HOST = "https://api.imgur.com/3/gallery/search"
    }
}
