package com.example.proyectomvc_g2.model

object UsuarioModel {
    var nombre: String = ""
    var apellido: String = ""

    fun saveUser(nombre: String, apellido: String): Boolean {
        this.nombre = nombre
        this.apellido = apellido
        return true
    }
    fun showUser(): String {
        return nombre + " " + apellido
    }
}