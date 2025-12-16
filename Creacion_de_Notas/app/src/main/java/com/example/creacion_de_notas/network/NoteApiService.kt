package com.example.creacion_de_notas.network

import com.example.creacion_de_notas.data.model.Note
import retrofit2.Response
import retrofit2.http.*

interface NoteApiService {
    @GET("notas")
    suspend fun getAllNotes(): Response<List<Note>>

    @GET("notas/{id}")
    suspend fun getNoteById(@Path("id") id: Int): Response<Note>

    @POST("notas")
    suspend fun createNote(@Body note: Note): Response<Note>

    @DELETE("notas/{id}")
    suspend fun deleteNote(@Path("id") id: Int): Response<Unit>
}