package com.example.imagesearch.repository

import arrow.core.Either
import com.example.imagesearch.model.ImageItem
import com.example.imagesearch.model.SearchSortType

interface ImageRepository {
    suspend fun getImages(query: String, sortType: SearchSortType, page: Int): Either<Throwable, List<ImageItem>>
}
