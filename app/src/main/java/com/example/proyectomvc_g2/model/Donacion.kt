package com.example.proyectomvc_g2.model

object Donacion {
    var totalAmount: Int = 0

    fun saveDonation(amount: Int): Boolean {
        totalAmount += amount
        return true
    }
}