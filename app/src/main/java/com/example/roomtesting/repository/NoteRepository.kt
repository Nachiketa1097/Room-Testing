package com.example.roomtesting.repository

import com.example.roomtesting.db.Note
import com.example.roomtesting.db.NoteDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(
    private val noteDao: NoteDao
) {
    fun getAllUsers(): Flow<List<Note>> = noteDao.getAllNotes()

    suspend fun insertUser(note: Note) = noteDao.insertNote(note)

    suspend fun updateUser(note: Note) = noteDao.updateNote(note)

    suspend fun deleteUser(note: Note) = noteDao.deleteNote(note)

    suspend fun getUserById(id: Int): Note? = noteDao.getNoteById(id)
}