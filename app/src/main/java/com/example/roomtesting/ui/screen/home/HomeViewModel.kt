package com.example.roomtesting.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomtesting.db.Note
import com.example.roomtesting.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NoteRepository
) : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllUsers().collect {
                _notes.value = it
            }
        }
    }

    fun addUser(name: String, email: String) {
        viewModelScope.launch {
          //  repository.insertUser(Note(name = name, email = email))
        }
    }

    fun deleteUser(user: Note) {
        viewModelScope.launch {
            repository.deleteUser(user)
        }
    }
}