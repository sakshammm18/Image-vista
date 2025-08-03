package com.example.imagevista.ui.presentation.Search_Screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.imagevista.DI.AppModule
import com.example.imagevista.data.remote.dto.UnsplashImageDto
import com.example.imagevista.data.remote.mappers.toDomainModelList
import com.example.imagevista.domain.model.UnsplashImage
import com.example.imagevista.domain.model.repository.ImageRepository
import com.example.imagevista.ui.presentation.util.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject


@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: ImageRepository
): ViewModel() {


    private val _snackbarEvent = Channel<SnackbarEvent>()
    val snackbarEvent = _snackbarEvent.receiveAsFlow()

    private val _searchImages = MutableStateFlow<PagingData<UnsplashImage>>(PagingData.empty())
    val searchImages = _searchImages

     fun searchImages(query:String){
         viewModelScope.launch{
             try{
                 repository
                     .searchImage(query)
                     .cachedIn(viewModelScope)
                     .collect{ _searchImages.value = it}

             }catch (e:Exception){
                 _snackbarEvent.send(
                     SnackbarEvent(message="Something went wrong. ${e.message}")
                 )
             }
         }
     }


    }








