package com.turingalan.examen.ui.results

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookInMemoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookResultViewModel @Inject constructor(

    private val _repository: BookInMemoryRepository
): ViewModel()
{
    private val _uiState = MutableStateFlow<CreateUiState>(CreateUiState.New)
    val uiState : StateFlow<CreateUiState>
        get() = _uiState.asStateFlow()
    val searchText = TextFieldState()

    fun getBookSearched() {
        viewModelScope.launch {
            _uiState.value = CreateUiState.New
            delay(1000)
            var searchedBooks = _repository.searchBooks(searchText.text.toString());
            _uiState.value = CreateUiState.Loaded(searchedBooks)

        }
    }

}

sealed class CreateUiState(){
    object New: CreateUiState()
    data class Loaded(val BookList: List<Book>): CreateUiState()
    data class NotFound(val message: String): CreateUiState()



}