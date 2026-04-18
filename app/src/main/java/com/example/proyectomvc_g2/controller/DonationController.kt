package com.example.proyectomvc_g2.controller

import com.example.proyectomvc_g2.model.DonationModel

class DonationController {
    private val model: DonationModel

    init {
        model = DonationModel()
    }

    // llamo la funcion de model guardar
    fun saveDonation(amount: Int): Boolean {
        return  model.saveDonation(amount)
    }
        // llamo la funcion de model muestra las donaciones
    fun totalDonation(): Int {
        return model.totalAmount
    }
}