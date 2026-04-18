package com.example.proyectomvc_g2.model

class DonationModel {
    var totalAmount: Int = 0

    fun saveDonation(amount: Int): Boolean {
        totalAmount += amount
        return true
    }
}