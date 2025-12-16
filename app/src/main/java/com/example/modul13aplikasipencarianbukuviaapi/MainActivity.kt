// file: MainActivity.kt
package com.example.modul13aplikasipencarianbukuviaapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.modul13aplikasipencarianbukuviaapi.ui.BookDetailScreen
import com.example.modul13aplikasipencarianbukuviaapi.ui.BookSearchScreen
import com.example.modul13aplikasipencarianbukuviaapi.ui.BookViewModel
import com.example.modul13aplikasipencarianbukuviaapi.ui.theme.Modul13AplikasiPencarianBukuViaAPITheme

// Definisikan route
object AppRoutes {
    const val SEARCH_SCREEN = "search"
    const val DETAIL_SCREEN = "detail"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Modul13AplikasiPencarianBukuViaAPITheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val bookViewModel: BookViewModel = viewModel()
                    val selectedBook by bookViewModel.selectedBook.collectAsState()

                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.SEARCH_SCREEN
                    ) {
                        composable(AppRoutes.SEARCH_SCREEN) {
                            BookSearchScreen(
                                bookViewModel = bookViewModel,
                                onBookClicked = { book ->
                                    bookViewModel.selectBook(book)
                                    navController.navigate(AppRoutes.DETAIL_SCREEN)
                                }
                            )
                        }
                        composable(AppRoutes.DETAIL_SCREEN) {
                            BookDetailScreen(
                                book = selectedBook,
                                onNavigateUp = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
