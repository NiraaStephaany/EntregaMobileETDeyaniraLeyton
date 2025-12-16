package com.example.creacion_de_notas.data

import com.example.creacion_de_notas.data.model.UserRole

object RoleManager {
    private var currentRole: UserRole = UserRole.ADMIN

    fun setRole(role: UserRole) {
        currentRole = role
    }

    fun getRole(): UserRole = currentRole

    fun canCreate(): Boolean = when(currentRole) {
        UserRole.ADMIN, UserRole.EDITOR -> true
        else -> false
    }

    fun canDelete(): Boolean = when(currentRole) {
        UserRole.ADMIN, UserRole.EDITOR -> true
        else -> false
    }

    fun canView(): Boolean = true

    fun canEdit(): Boolean = when(currentRole) {
        UserRole.ADMIN, UserRole.EDITOR -> true
        else -> false
    }
}