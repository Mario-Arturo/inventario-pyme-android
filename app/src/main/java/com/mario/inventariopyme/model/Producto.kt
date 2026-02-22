package com.mario.inventariopyme.model

data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val cantidad: Int
)