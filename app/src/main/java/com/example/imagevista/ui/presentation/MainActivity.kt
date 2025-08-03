package com.example.imagevista.ui.presentation

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.compose.rememberNavController
import com.example.imagevista.domain.model.NetworkStatus
import com.example.imagevista.domain.model.repository.NetworkConnectivityObserver
import com.example.imagevista.ui.presentation.component.NetworkStatusBar
//import com.example.imagevista.ui.presentation.homescreen.HomeScreen
import com.example.imagevista.ui.presentation.homescreen.HomeViewModel
import com.example.imagevista.ui.presentation.navigation.NavGraphSetup
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import javax.inject.Inject


@AndroidEntryPoint
class   MainActivity : ComponentActivity() {
    @Inject
    lateinit var connectivityObserver: NetworkConnectivityObserver


    @RequiresApi(Build.VERSION_CODES.M)
    @OptIn(ExperimentalMaterial3Api::class)
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            val status by connectivityObserver.networkStatus.collectAsState()
            var showMessageBar by rememberSaveable { mutableStateOf(false) }
            var message by rememberSaveable { mutableStateOf("") }
            var backgroundColor by remember{ mutableStateOf(Color.Red) }

            LaunchedEffect(key1=status) {
                when(status){
                    NetworkStatus.Connected ->{
                        message =  "Connection"
                        backgroundColor=Color.Green
                        delay(2000)
                        showMessageBar =false
                    }
                    NetworkStatus.DisConnected ->{
                        showMessageBar=true
                        message = "No Internet Connection"
                        backgroundColor = Color.Red
                    }
                }
            }

            ImageVistaTheme {
                val navController = rememberNavController()
                val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
                val  snackbarHostState = remember { SnackbarHostState() }


                Scaffold (
                    snackbarHost ={ SnackbarHost(hostState = snackbarHostState ) },
                    modifier = Modifier
                        .fillMaxSize()
                        .nestedScroll(scrollBehavior.nestedScrollConnection),
                        bottomBar = {
                           NetworkStatusBar(
                               showMessageBar = showMessageBar,
                               message = message,
                               backgroundColor= backgroundColor
                           )
                            }

                ) {

                    NavGraphSetup(
                        navController= navController,
                        scrollBehavior = scrollBehavior,
                        snackbarHostState = snackbarHostState
                    )

                }
                }
            }
        }
    }
