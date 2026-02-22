package com.mario.inventariopyme.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mario.inventariopyme.model.Producto

class ProductoViewModel : ViewModel() {

    // Lista interna mutable
    private val _productos = MutableLiveData<List<Producto>>()

    // Lista pública inmutable
    val productos: LiveData<List<Producto>> = _productos

    init {
        cargarProductosIniciales()
    }

    private fun cargarProductosIniciales() {
        _productos.value = listOf(
            Producto(1, "Laptop", "Laptop para oficina", 15000.0, 5),
            Producto(2, "Mouse", "Mouse inalámbrico", 250.0, 20),
            Producto(3, "Teclado", "Teclado mecánico", 800.0, 10)
        )
    }

    fun agregarProducto(producto: Producto) {
        val listaActual = _productos.value?.toMutableList() ?: mutableListOf()
        listaActual.add(producto)
        _productos.value = listaActual
    }
}