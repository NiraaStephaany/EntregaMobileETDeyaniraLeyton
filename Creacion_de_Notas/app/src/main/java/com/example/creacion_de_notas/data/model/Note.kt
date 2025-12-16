package com.example.creacion_de_notas.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val imageUri: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)