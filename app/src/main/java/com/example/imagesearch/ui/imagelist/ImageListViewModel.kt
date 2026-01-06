package com.example.imagesearch.ui.imagelist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import arrow.core.Either
import com.example.imagesearch.di.DispatcherProvider
import com.example.imagesearch.domain.searchimages.SearchImagesUseCase
import com.example.imagesearch.model.ImagePageResult
import com.example.imagesearch.model.SearchSortType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class ImageListViewModel(
    private val searchImagesUseCase: SearchImagesUseCase,
    private val dispatcherProvider: DispatcherProvider
    ) : ViewModel() {

    private val _uiState = MutableStateFlow<ImageListScreenState>(ImageListScreenState.Initial)
    val uiState: StateFlow<ImageListScreenState> = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _sortType = MutableStateFlow(SearchSortType.TIME)
    val sortType: StateFlow<SearchSortType> = _sortType.asStateFlow()

    private val _page = MutableStateFlow(1)

    private val _canFetch = MutableStateFlow(true)

    fun startObserving() {
        combine(
            query.debounce(500),
            sortType,
            _page
        ) { q, sort, page ->
            Triple(q.trim(), sort, page)
        }
            .onEach { (q, sort, page) ->
                if (!_canFetch.value) return@onEach

                if (q.isBlank()) {
                    _uiState.value = ImageListScreenState.Initial
                    return@onEach
                }

                fetchImages(
                    query = q,
                    sortType = sort,
                    page = page,
                    isNewSearch = page == 1
                )
            }
            .launchIn(viewModelScope)
    }

    fun onQueryChange(query: String) {
        _query.value = query
        _page.value = 1
    }

    fun onSortTypeChange(sortType: SearchSortType) {
        _sortType.value = sortType
        _page.value = 1
    }

    fun loadMoreImages() {
        val currentState = _uiState.value as? ImageListScreenState.Success ?: return
        if (!currentState.isLoadingMore && !currentState.hasReachedEnd) {
            _page.value += 1
        }
    }

    private suspend fun fetchImages(
        query: String,
        sortType: SearchSortType,
        page: Int,
        isNewSearch: Boolean
    ) {
        setLoadingState(page)

        val result = withContext(dispatcherProvider.io) {
            searchImagesUseCase(query, sortType, page)
        }

        handleFetchResult(result, isNewSearch)
    }

    private suspend fun setLoadingState(page: Int) {
        withContext(dispatcherProvider.main) {
            if (page == 1) {
                _uiState.value = ImageListScreenState.Loading
            } else {
                val current = _uiState.value as? ImageListScreenState.Success ?: return@withContext
                _uiState.value = current.copy(isLoadingMore = true)
            }
        }
    }

    private suspend fun handleFetchResult(
        result: Either<Throwable, ImagePageResult>,
        isNewSearch: Boolean
    ) {
        withContext(dispatcherProvider.main) {
            when (result) {
                is Either.Right -> {
                    val currentImages =
                        (_uiState.value as? ImageListScreenState.Success)?.images.orEmpty()

                    val allImages =
                        if (isNewSearch) result.value.images
                        else currentImages + result.value.images

                    _uiState.value =
                        if (isNewSearch && allImages.isEmpty()) {
                            ImageListScreenState.NoResults
                        } else {
                            ImageListScreenState.Success(
                                images = allImages,
                                isLoadingMore = false,
                                hasReachedEnd = result.value.isEndReached
                            )
                        }
                }

                is Either.Left -> {
                    _uiState.value =
                        ImageListScreenState.Error("Network error or failed to reach server")
                }
            }
        }
    }
}