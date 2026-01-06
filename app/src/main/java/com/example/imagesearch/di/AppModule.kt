package com.example.imagesearch.di

import com.example.imagesearch.domain.searchimages.SearchImagesUseCase
import com.example.imagesearch.network.httpClient
import com.example.imagesearch.repository.ImageRepository
import com.example.imagesearch.repository.ImageRepositoryImpl
import com.example.imagesearch.ui.imagelist.ImageListViewModel
import io.ktor.client.HttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<DispatcherProvider> { DefaultDispatcherProvider() }
    single<HttpClient> { httpClient }
    single<ImageRepository> { ImageRepositoryImpl(get()) }
    single { SearchImagesUseCase(get()) }
    viewModel { ImageListViewModel(get(), get()) }
}