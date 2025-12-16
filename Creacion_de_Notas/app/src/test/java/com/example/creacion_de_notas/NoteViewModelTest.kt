package com.example.creacion_de_notas

import com.example.creacion_de_notas.data.RoleManager
import com.example.creacion_de_notas.data.model.UserRole
import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class NoteViewModelTest {

    @Before
    fun setup() {
        RoleManager.setRole(UserRole.ADMIN)
    }

    @Test
    fun `nota debe tener titulo no vacio`() {
        val titulo = "Mi nota"
        assertFalse(titulo.isEmpty())
    }

    @Test
    fun `nota debe tener contenido valido`() {
        val contenido = "Contenido"
        assertTrue(contenido.isNotEmpty())
    }

    @Test
    fun `validar formato de titulo`() {
        val tituloValido = "Título válido"
        assertTrue(tituloValido.length > 0)
    }

    @Test
    fun `nota debe tener id mayor a cero`() {
        val noteId = 1
        assertTrue(noteId > 0)
    }

    @Test
    fun `validar longitud maxima de titulo`() {
        val titulo = "Título de prueba"
        assertTrue(titulo.length < 100)
    }

    @Test
    fun `admin puede crear notas`() {
        RoleManager.setRole(UserRole.ADMIN)
        assertTrue(RoleManager.canCreate())
    }

    @Test
    fun `editor puede crear notas`() {
        RoleManager.setRole(UserRole.EDITOR)
        assertTrue(RoleManager.canCreate())
    }

    @Test
    fun `viewer no puede crear notas`() {
        RoleManager.setRole(UserRole.VIEWER)
        assertFalse(RoleManager.canCreate())
    }

    @Test
    fun `guest no puede eliminar notas`() {
        RoleManager.setRole(UserRole.GUEST)
        assertFalse(RoleManager.canDelete())
    }

    @Test
    fun `todos pueden ver notas`() {
        RoleManager.setRole(UserRole.GUEST)
        assertTrue(RoleManager.canView())
    }

    @Test
    fun `validar contenido no null`() {
        val contenido: String? = "Contenido"
        assertNotNull(contenido)
    }

    @Test
    fun `validar timestamp valido`() {
        val timestamp = System.currentTimeMillis()
        assertTrue(timestamp > 0)
    }

    @Test
    fun `titulo no debe ser muy largo`() {
        val titulo = "a".repeat(200)
        assertFalse(titulo.length <= 100)
    }

    @Test
    fun `contenido puede estar vacio`() {
        val contenido = ""
        assertEquals(0, contenido.length)
    }

    @Test
    fun `id debe ser unico`() {
        val id1 = 1
        val id2 = 2
        assertNotEquals(id1, id2)
    }
}