package com.example.creacion_de_notas.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.creacion_de_notas.data.model.Note
import com.example.creacion_de_notas.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch


class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    val allNotes: Flow<List<Note>> = repository.allNotes

    fun getNoteById(noteId: Int): Flow<Note?> {
        return repository.getNoteById(noteId)
    }


    fun insert(note: Note) {
        viewModelScope.launch {
            try {
                repository.insert(note)


                Log.i("NoteViewModel", "═══════════════════════════════")
                Log.i("NoteViewModel", "  NOTA GUARDADA EXITOSAMENTE")
                Log.i("NoteViewModel", "═══════════════════════════════")
                Log.d("Storage", "Base de datos: Room SQLite")
                Log.d("Storage", "Ubicación: /data/data/com.example.creacion_de_notas/databases/notes.db")
                Log.d("NoteData", "Título: ${note.title}")
                Log.d("NoteData", "Contenido: ${note.content.take(50)}...")
                Log.d("Timestamp", "Fecha: ${note.timestamp}")
                Log.d("Persistence", "Persistencia: Local (sin internet)")
                Log.i("NoteViewModel", "═══════════════════════════════")

            } catch (e: Exception) {
                Log.e("NoteViewModel", " ERROR al guardar nota: ${e.message}")
                Log.e("NoteViewModel", "Stack trace:", e)
            }
        }
    }

    fun update(note: Note) {
        viewModelScope.launch {
            try {
                repository.update(note)
                Log.i("NoteViewModel", " Nota actualizada - ID: ${note.id}")
            } catch (e: Exception) {
                Log.e("NoteViewModel", " Error al actualizar: ${e.message}")
            }
        }
    }

    fun delete(note: Note) {
        viewModelScope.launch {
            try {
                repository.delete(note)
                Log.i("NoteViewModel", " Nota eliminada - ID: ${note.id}, Título: ${note.title}")
            } catch (e: Exception) {
                Log.e("NoteViewModel", " Error al eliminar: ${e.message}")
            }
        }
    }
}