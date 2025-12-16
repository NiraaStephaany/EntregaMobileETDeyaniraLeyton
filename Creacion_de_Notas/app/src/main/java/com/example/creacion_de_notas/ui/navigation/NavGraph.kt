package com.example.creacion_de_notas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.creacion_de_notas.ui.screens.AddNoteScreen
import com.example.creacion_de_notas.ui.screens.NoteListScreen
import com.example.creacion_de_notas.ui.viewmodel.NoteViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: NoteViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "note_list"
    ) {
        composable("note_list") {
            NoteListScreen(
                navController = navController,
                notes = viewModel.allNotes,
                onDeleteNote = { note -> viewModel.delete(note) }
            )
        }

        composable(route = "add_note") {
            AddNoteScreen(
                navController = navController,
                viewModel = viewModel
            )
        }


    }
}