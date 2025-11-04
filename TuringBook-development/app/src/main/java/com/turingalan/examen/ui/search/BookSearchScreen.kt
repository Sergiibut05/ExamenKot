package com.turingalan.examen.ui.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel


// TODO Implementar Composable(s) con pantalla de busqueda
@Composable
fun BookSearchScreen(
    modifier: Modifier = Modifier,
    viewModel: BookSearchViewModel = hiltViewModel(),
    onShowResult: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when(uiState){
        is CreateUiState.New -> {
            BookSearchForm(modifier = modifier, onShowResult = onShowResult, viewModel = viewModel)
        }

        is CreateUiState.Loading -> {
            BookSearchLoading(modifier = modifier)
        }

    }


}

@Composable
fun BookSearchForm(
    viewModel: BookSearchViewModel,
    modifier: Modifier,
    onShowResult: (String) -> Unit
){
    var state = rememberTextFieldState()
    Scaffold { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues),){
            Text(text = "Turing BookStore")

            OutlinedTextField(
                state = state,
                lineLimits = TextFieldLineLimits.SingleLine,
                label = { Text("Label") },
                supportingText = {Text("Introduce tu busqueda")}
            )

            Button(modifier = Modifier, onClick = {onShowResult(state.text.toString())}) {
                Text("Buscar")
            }
        }
    }
}


