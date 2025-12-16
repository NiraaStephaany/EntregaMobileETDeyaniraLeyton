package com.example.creacion_de_notas.data.model

enum class UserRole {
    ADMIN,
    EDITOR,
    VIEWER,
    GUEST
}

data class User(
    val id: Int,
    val nombre: String,
    val email: String,
    val role: UserRole
)