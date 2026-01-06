package com.example.imagesearch.extensions

import com.example.imagesearch.model.SearchSortType

val SearchSortType.displayName: String
    get() = this.name.toTitleCase()
