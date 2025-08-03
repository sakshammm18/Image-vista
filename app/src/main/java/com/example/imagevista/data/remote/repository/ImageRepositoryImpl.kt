package com.example.imagevista.data.remote.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.imagevista.data.remote.UnsplashApiServer
import com.example.imagevista.data.remote.mappers.toDomainModel
import com.example.imagevista.data.remote.mappers.toDomainModelList
import com.example.imagevista.data.remote.paging.SearchPagingSource
import com.example.imagevista.data.remote.util.Constants.ITEMS_PER_PAGE
import com.example.imagevista.domain.model.UnsplashImage
import com.example.imagevista.domain.model.repository.ImageRepository
import kotlinx.coroutines.flow.Flow

class ImageRepositoryImpl(
    private val  unsplashApi: UnsplashApiServer
): ImageRepository  {
    override suspend fun getEditorialFeedImages(): List<UnsplashImage> {
        return unsplashApi.getEditorialFeedImages().toDomainModelList()
    }
    override suspend fun getImage(imageId: String): UnsplashImage {
        return unsplashApi.getImage(imageId).toDomainModel()
    }

    override fun searchImage(query: String): Flow<PagingData<UnsplashImage>> {
        return Pager(
            config = PagingConfig(pageSize= ITEMS_PER_PAGE ),
            pagingSourceFactory = { SearchPagingSource(query, unsplashApi) }
        ).flow
    }
}