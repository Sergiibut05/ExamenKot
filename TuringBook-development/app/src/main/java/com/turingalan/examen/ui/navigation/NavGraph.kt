package com.turingalan.examen.ui.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.turingalan.examen.data.repository.BookInMemoryRepository
import com.turingalan.examen.ui.detail.BookDetailScreen
import com.turingalan.examen.ui.navigation.Routes
import com.turingalan.examen.ui.results.BookResultScreen
import com.turingalan.examen.ui.results.BookResultViewModel
import com.turingalan.examen.ui.search.BookSearchScreen
import com.turingalan.examen.ui.search.BookSearchViewModel

@SuppressLint("ViewModelConstructorInComposable")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,


) {
    val navController = rememberNavController()
    val startDestination = Routes.Search

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Pokemons") }
            )
        }
    ) { paddingValues ->
        Modifier.padding(paddingValues)
        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
            // Pantalla de Busqueda
            composable(Routes.Search.route) {
                BookSearchScreen(
                    onShowResult = { searchText ->
                        navController.navigate("result/$searchText")
                    },
                    modifier = modifier,
                    viewModel = BookSearchViewModel(),

                    )
            }
            // Pantalla de Resultados
            composable(
                route = "result/{searchText}",
                arguments = listOf(navArgument("searchText") {
                    type =
                        NavType.StringType
                })

            ) { backStackEntry ->
                val searchText = backStackEntry.arguments?.getString("searchText") ?: ""
                BookResultScreen(
                    onNavegationBack = {
                        navController.navigate(Routes.Search.route)
                    },
                    searchText = searchText,
                    viewModel = BookResultViewModel(
                        _repository = BookInMemoryRepository
                    ),
                    modifier = modifier
                )
            }
            // Pantalla de detalle
            composable(
                route = "detail/{id}",
                arguments = listOf(navArgument("id") {
                    type =
                        NavType.LongType
                })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getLong("id") ?: 0
                BookDetailScreen(
                    onNavegationBack = {
                        navController.navigate(Routes.Search.route)
                    },
                    bookId = id
                )
            }
        }
    }
}

