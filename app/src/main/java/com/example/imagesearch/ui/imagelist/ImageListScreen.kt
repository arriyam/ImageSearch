package com.example.imagesearch.ui.imagelist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.imagesearch.components.ImageCard
import com.example.imagesearch.components.LoadingIndicator
import com.example.imagesearch.components.MessageScreen
import com.example.imagesearch.components.SearchBar
import com.example.imagesearch.model.ImageItem
import com.example.imagesearch.model.SearchSortType
import org.koin.androidx.compose.koinViewModel

@Composable
fun ImageListScreen(
    modifier: Modifier = Modifier,
    viewModel: ImageListViewModel = koinViewModel(),
    onImageClick: (ImageItem) -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.startObserving()
    }

    val uiState by viewModel.uiState.collectAsState()
    val query by viewModel.query.collectAsState()
    val sortType by viewModel.sortType.collectAsState()

    ImageListScreenContent(
        modifier = modifier,
        state = uiState,
        query = query,
        onQueryChange = viewModel::onQueryChange,
        sortType = sortType,
        onSortTypeChange = viewModel::onSortTypeChange,
        onLoadMore = viewModel::loadMoreImages,
        onImageClick = onImageClick
    )
}

@Composable
fun ImageListScreenContent(
    modifier: Modifier = Modifier,
    state: ImageListScreenState,
    query: String,
    onQueryChange: (String) -> Unit,
    sortType: SearchSortType,
    onSortTypeChange: (SearchSortType) -> Unit,
    onLoadMore: () -> Unit,
    onImageClick: (ImageItem) -> Unit
) {
    Column(modifier = modifier.fillMaxSize()) {
        SearchBar(
            query = query,
            onQueryChange = onQueryChange,
            sortTypes = SearchSortType.entries,
            selectedSortType = sortType,
            onSortTypeSelected = onSortTypeChange
        )
        when (state) {
            is ImageListScreenState.Success -> {
                val listState = rememberLazyListState()
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.images) { image ->
                        ImageCard(image = image, modifier = Modifier.clickable { onImageClick(image) })
                    }
                    if (state.isLoadingMore) {
                        item {
                            LoadingIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            )
                        }
                    }
                }

                if (!state.hasReachedEnd) {
                    ImageListScrollHandler(
                        listState = listState,
                        onLoadMore = onLoadMore
                    )
                }
            }

            is ImageListScreenState.Loading -> {
                LoadingIndicator(modifier = Modifier.fillMaxSize())
            }

            is ImageListScreenState.Error -> {
                MessageScreen(message = state.errorMessage)
            }

            is ImageListScreenState.Initial -> {
                MessageScreen(message = "Search for an image!")
            }

            is ImageListScreenState.NoResults -> {
                MessageScreen(message = "No results found :(")
            }
        }
    }
}
