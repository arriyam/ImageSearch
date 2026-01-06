package com.example.imagesearch.ui.imagelist

import com.example.imagesearch.model.ImageItem

sealed interface ImageListScreenState {

    data class Success(
        val images: List<ImageItem>,
        val isLoadingMore: Boolean = false,
        val hasReachedEnd: Boolean = false
    ) : ImageListScreenState

    data object Loading : ImageListScreenState
    data class Error(val errorMessage: String) : ImageListScreenState
    data object Initial : ImageListScreenState // user has not searched yet
    data object NoResults : ImageListScreenState

}
