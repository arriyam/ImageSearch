package com.example.imagesearch.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.imagesearch.extensions.displayName
import com.example.imagesearch.model.SearchSortType

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    sortTypes: List<SearchSortType>,
    selectedSortType: SearchSortType,
    onSortTypeSelected: (SearchSortType) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(7.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            placeholder = { Text("Search images") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Search
            ),
        )
        SimpleDropdownMenu(
            sortTypes = sortTypes,
            selectedSortType = selectedSortType,
            onSortTypeSelected = onSortTypeSelected
        )
    }
}

@Composable
fun SimpleDropdownMenu(
    sortTypes: List<SearchSortType>,
    selectedSortType: SearchSortType,
    onSortTypeSelected: (SearchSortType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Text(
            text = selectedSortType.displayName,
            modifier = Modifier
                .clickable { expanded = true }
                .padding(12.dp)
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            sortTypes.forEach { sortType ->
                DropdownMenuItem(
                    text = { Text(sortType.displayName) },
                    onClick = {
                        onSortTypeSelected(sortType)
                        expanded = false
                    }
                )
            }
        }
    }
}