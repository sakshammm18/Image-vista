package com.example.imagevista.ui.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.imagevista.domain.model.UnsplashImage
import com.example.imagevista.presentation.home_screen.HomeScreen
import com.example.imagevista.ui.presentation.Full_image_screen.FullImageScreen
import com.example.imagevista.ui.presentation.Full_image_screen.FullImageViewModel
import com.example.imagevista.ui.presentation.Profile_Screen.ProfileScreen
import com.example.imagevista.ui.presentation.Search_Screen.SearchScreen
import com.example.imagevista.ui.presentation.Search_Screen.SearchViewModel
import com.example.imagevista.ui.presentation.favouritesScreen.FavoritesScreen

//import com.example.imagevista.ui.presentation.homescreen.HomeScreen
import com.example.imagevista.ui.presentation.homescreen.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.M)
@Composable

fun NavGraphSetup(
    navController: NavHostController,
    scrollBehavior : TopAppBarScrollBehavior,
    snackbarHostState: SnackbarHostState





){

    NavHost(navController = navController,
        startDestination = Routes.HomeScreen

        ) {
        composable<Routes.HomeScreen> {
            val homeViewModel: HomeViewModel = hiltViewModel()
            HomeScreen(
                snackbarHostState = snackbarHostState,
                snackbarEvent = homeViewModel.snackbarEvent,
                scrollBehavior = scrollBehavior,
                images = homeViewModel.images,
                onImageClick = { imageId -> navController.navigate(Routes.FullImageScreen(imageId)) },
                onSearchClick = { navController.navigate(Routes.SearchScreen) },
                onFABClick = { navController.navigate(Routes.FavoritesScreen) }
            )
        }

        composable<Routes.SearchScreen> {
            val searchViewModel: SearchViewModel= hiltViewModel()
            val searchedImages = searchViewModel.searchImages.collectAsLazyPagingItems()
            SearchScreen(
                snackbarHostState = snackbarHostState,
                snackbarEvent = searchViewModel.snackbarEvent,
                searchedImages = searchedImages,
              //  onSearch = viewModel::searchImages,
                onBackClick = {navController.navigateUp() },
                onImageClick = { imageId ->
                    navController.navigate(Routes.FullImageScreen(imageId))
                },
                onSearch = {searchViewModel.searchImages(it) }
                )
        }
        composable<Routes.FavoritesScreen> {
            FavoritesScreen(
                onBackClick = { navController.navigateUp() }
            )
        }

        composable<Routes.FullImageScreen> {
           val fullImageViewModel: FullImageViewModel = hiltViewModel()
            FullImageScreen(
                snackbarState = snackbarHostState,
                snackbarEvent = fullImageViewModel.snackbarEvent,

                image = fullImageViewModel.image,
                onBackClick = { navController.navigateUp() },
                onPhotographerNameClick = { profileLink ->
                    navController.navigate(Routes.ProfileScreen(profileLink))
                },
                onImageDownloadClick = { url, title ->
                    fullImageViewModel.downloadImage(url,title)
                }
            )
        }
        composable<Routes.ProfileScreen>{ backStackEntry ->
            val profileLink = backStackEntry.toRoute<Routes.ProfileScreen>().profileLink

            ProfileScreen(
                profileLink=profileLink,
                onBackClick ={ navController.navigateUp() }
            )
        }

    }
    }
