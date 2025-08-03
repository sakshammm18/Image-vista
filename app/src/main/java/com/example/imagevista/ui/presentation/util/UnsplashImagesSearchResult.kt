package com.example.imagevista.ui.presentation.util

import com.example.imagevista.data.remote.dto.UnsplashImageDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class UnsplashImagesSearchResult(
    @SerialName("results")

    val images: List<UnsplashImageDto>,
    val total: Int,
    @SerialName("total_pages")
    val total_pages: Int
)