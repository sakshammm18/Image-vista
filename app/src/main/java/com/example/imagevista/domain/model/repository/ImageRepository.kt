package com.example.imagevista.domain.model.repository

import androidx.paging.PagingData
import com.example.imagevista.domain.model.UnsplashImage
import kotlinx.coroutines.flow.Flow

interface ImageRepository {


    suspend fun getEditorialFeedImages(): List<UnsplashImage>


    suspend fun  getImage(imageId: String): UnsplashImage

    fun searchImage(query:String): Flow<PagingData<UnsplashImage>>


}