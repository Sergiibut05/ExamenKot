package com.turingalan.examen.ui.detail


import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class BookDetailViewModel @Inject constructor(

): ViewModel()
{
    private val _uiState = MutableStateFlow<CreateUiState>(CreateUiState.New)
    val uiState : StateFlow<CreateUiState>
        get() = _uiState.asStateFlow()


}

sealed class CreateUiState(){
    object New: CreateUiState()
    data class Loading(val message: String): CreateUiState()
}