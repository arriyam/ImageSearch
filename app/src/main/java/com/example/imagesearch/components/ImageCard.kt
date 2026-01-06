package com.example.imagesearch.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.imagesearch.R
import com.example.imagesearch.model.ImageItem

@Composable
fun ImageCard(image: ImageItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = image.url,
                contentDescription = image.description,
                modifier = Modifier.fillMaxWidth(),
                placeholder = painterResource(R.drawable.ic_placeholder_background),
                error = painterResource(R.drawable.ic_error_background)
            )
            image.title?.let {
                Text(text = it, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}