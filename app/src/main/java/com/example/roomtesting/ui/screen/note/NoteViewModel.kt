package com.example.roomtesting.ui.screen.note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomtesting.db.Note
import com.example.roomtesting.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(
    private val repository: NoteRepository
) : ViewModel() {

    fun addUser(note: Note, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.insertUser(note)
            onSuccess()
        }
    }
}