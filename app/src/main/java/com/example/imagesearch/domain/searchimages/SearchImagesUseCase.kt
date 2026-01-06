package com.example.imagesearch.domain.searchimages

import arrow.core.Either
import com.example.imagesearch.model.ImagePageResult
import com.example.imagesearch.model.SearchSortType
import com.example.imagesearch.repository.ImageRepository

class SearchImagesUseCase(
    private val repository: ImageRepository
) {

    suspend operator fun invoke(
        query: String,
        sortType: SearchSortType,
        page: Int
    ): Either<Throwable, ImagePageResult> {

        return when (val result = repository.getImages(query, sortType, page)) {
            is Either.Left -> result
            is Either.Right -> {
                Either.Right(
                    ImagePageResult(
                        images = result.value,
                        isEndReached = result.value.isEmpty()
                    )
                )
            }
        }
    }
}
