package com.example.imagevista.ui.presentation.homescreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.imagevista.DI.AppModule
import com.example.imagevista.data.remote.dto.UnsplashImageDto
import com.example.imagevista.data.remote.mappers.toDomainModelList
import com.example.imagevista.domain.model.UnsplashImage
import com.example.imagevista.domain.model.repository.ImageRepository
import com.example.imagevista.ui.presentation.util.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ImageRepository
): ViewModel() {


    private val _snackbarEvent = Channel<SnackbarEvent>()
    val snackbarEvent = _snackbarEvent.receiveAsFlow()


    var images: List<UnsplashImage> by mutableStateOf(emptyList())

    init {
        getImages()
    }

    private fun getImages() {
        viewModelScope.launch {
            try {
                val result = repository.getEditorialFeedImages()
                images = result
            } catch (e: UnknownHostException) {
                _snackbarEvent.send(
                    SnackbarEvent(message = "No Internet connection. Please Check you network")
                )
            } catch (e: Exception) {
                _snackbarEvent.send(
                    SnackbarEvent(message = "Something Went Wrong: ${e.message}")
                )
            }
        }
    }
}







