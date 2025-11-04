package com.turingalan.examen.ui.search

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject


@HiltViewModel
class BookSearchViewModel @Inject constructor(): ViewModel()
{
    private val _uiState = MutableStateFlow<CreateUiState>(CreateUiState.New)
    val uiState : StateFlow<CreateUiState>
        get() = _uiState.asStateFlow()

    val textState = TextFieldState();

}

sealed class CreateUiState(){
    object New: CreateUiState()
}
