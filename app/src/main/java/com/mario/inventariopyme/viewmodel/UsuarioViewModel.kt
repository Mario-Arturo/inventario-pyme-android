package com.mario.inventariopyme.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mario.inventariopyme.model.Usuario

class UsuarioViewModel : ViewModel() {

    // Usuario logueado
    private val _usuarioActual = MutableLiveData<Usuario?>()
    val usuarioActual: LiveData<Usuario?> = _usuarioActual

    // Estado de login
    private val _loginExitoso = MutableLiveData<Boolean>()
    val loginExitoso: LiveData<Boolean> = _loginExitoso

    // Usuario de prueba
    private val usuarioDemo = Usuario(
        id = 1,
        nombre = "Mario Lopez",
        username = "admin",
        password = "1234",
        rol = "Administrador"
    )

    fun login(username: String, password: String) {
        if (username == usuarioDemo.username && password == usuarioDemo.password) {
            _usuarioActual.value = usuarioDemo
            _loginExitoso.value = true
        } else {
            _loginExitoso.value = false
        }
    }

    fun logout() {
        _usuarioActual.value = null
        _loginExitoso.value = false
    }
}