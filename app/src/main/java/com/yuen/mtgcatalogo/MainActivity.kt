package com.yuen.mtgcatalogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yuen.mtgcatalogo.features.cartas.presentation.screens.*
import com.yuen.mtgcatalogo.features.cartas.presentation.viewmodelfactory.CardViewModelFactory
import com.yuen.mtgcatalogo.features.cartas.presentation.viewmodels.CardViewModel
import androidx.compose.foundation.layout.padding
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF1A1A2E)
                ) {
                    MTGApp()
                }
            }
        }
    }
}

@Composable
fun MTGApp() {
    val navController = rememberNavController()
    val viewModel: CardViewModel = viewModel(factory = CardViewModelFactory())
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Mostrar mensajes
    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    androidx.compose.material3.Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = Color(0xFF16213E),
                    contentColor = Color.White
                )
            }
        },
        containerColor = Color(0xFF1A1A2E)
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "home") {
            composable("home") {
                HomeScreen(
                    uiState = uiState,
                    onSearch = { viewModel.searchCards(it) },
                    onCardClick = { card ->
                        viewModel.selectCard(card)
                        navController.navigate("detail")
                    },
                    onCollectionClick = {
                        viewModel.loadMyCollection()
                        navController.navigate("collection")
                    }
                )
            }

            composable("detail") {
                CardDetailScreen(
                    card = uiState.selectedCard,
                    onBack = { navController.popBackStack() },
                    onSaveToCollection = { card ->
                        viewModel.saveToCollection(card)
                    }
                )
            }

            composable("collection") {
                MyCollectionScreen(
                    collection = uiState.myCollection,
                    onBack = { navController.popBackStack() },
                    onDelete = { viewModel.deleteFromCollection(it) },
                    onUpdateNotes = { id, notes -> viewModel.updateNotes(id, notes) }
                )
            }
        }
    }
}