package com.turingalan.examen.ui.results

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.turingalan.examen.data.model.Book



@Composable
fun BookResultScreen(
    onNavegationBack: () -> Unit,
    searchText: String,
    viewModel: BookResultViewModel = hiltViewModel(),
    modifier: Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when(uiState){
        is CreateUiState.New -> {
            /*BookResultLoading(modifier = modifier)*/
        }

        is CreateUiState.Loaded -> {
            val book = (uiState as CreateUiState.Loaded).BookList
            /*BookResultFound(modifier = modifier, books = book, /*onShowResult = onShowResult, viewModel = viewModel*/)*/
        }

        is CreateUiState.NotFound -> {
            BookSearchLoading(modifier = modifier)
        }

    }
}

@Composable
fun BookResultNotFound(
    modifier: Modifier,
    onNavegationBack: () -> Unit
){
    Scaffold { paddingValues ->
        Column(modifier = modifier.padding(paddingValues)) {
            Box(
                modifier = Modifier
            ){
                Text("No hay resultados")

            }
            Button(modifier = Modifier, onClick = {onNavegationBack}) {
                Text("Volver a la Busqueda")
            }
        }
    }
}

@Composable
fun BookResultFound(
    modifier: Modifier,
    books: List<Book>?=null,
    onNavegationBack: () -> Unit,

){

        Text("Va")



}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun BookSearchLoading(
    modifier: Modifier
){
    Scaffold { paddingValues ->
        Column( modifier = modifier.padding(paddingValues),horizontalAlignment = Alignment.CenterHorizontally) { LoadingIndicator() }
    }

}
