package com.example.imagesearch.ui.imagedetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.imagesearch.R
import com.example.imagesearch.model.ImageItem


@Composable
fun ImageDetailScreen(
    imageItem: ImageItem,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = imageItem.url,
            contentDescription = imageItem.title,
            modifier = Modifier.fillMaxSize(),
            placeholder = painterResource(R.drawable.ic_placeholder_background),
            error = painterResource(R.drawable.ic_error_background)
        )
    }
}
