package com.example.proyectomvc_g2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectomvc_g2.controller.DonationController
import com.example.proyectomvc_g2.databinding.ActivityDonationBinding
import com.example.proyectomvc_g2.model.Donacion
import com.example.proyectomvc_g2.model.DonationModel
import com.example.proyectomvc_g2.model.UsuarioModel


class DonationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDonationBinding
    private lateinit var model: DonationModel
    private lateinit var donationController: DonationController


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_donation)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }


        binding = ActivityDonationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        model = DonationModel();
        binding.btnHacerDonacion.setOnClickListener({saveDonation()})


        donationController = DonationController()
        binding.btnHacerDonacion2.setOnClickListener {makeDonation()}

        binding.btnVerTotalDonaciones.setOnClickListener {
            val intent = Intent(this, TotalDonacionesActivity::class.java)
            intent.putExtra("totalAmount", donationController.totalDonation())
            startActivity(intent)
        }

        binding.btnVerPerfil.setOnClickListener {
            val intent = Intent(this, UsuarioActivity::class.java)
            startActivity(intent)
        }

    }

    override fun onResume() {
        super.onResume()
        binding.txtNombreUsuarioActual.setText("Usuario: ${UsuarioModel.showUser()}")
    }

    fun makeDonation() {
        val amount = Integer.valueOf(binding.txtDonacion.getText().toString())
        if (amount <= 0) {
            displayMessage("El monto no es válido")
        } else {
            if (donationController.saveDonation(amount)) {
                val totalAmount: Int = donationController.totalDonation()
                binding.txtCantidad.setText(totalAmount.toString())
                displayMessage("Gracias por la donación!")
                binding.txtDonacion.setText("")

                Donacion.saveDonation(amount);

            } else {
                displayMessage("Error al guardar la donación")
            }
        }
    }




    fun saveDonation() {
        val amount = Integer.valueOf(binding.txtDonacion.getText().toString())
        if (amount <= 0) {
            displayMessage("El monto no es válido")
        } else {
            this.model.saveDonation(amount)
            val totalAmount: Int = this.model.totalAmount
            binding.txtCantidad.setText(totalAmount.toString())
            displayMessage("Gracias por la donación!")
            binding.txtDonacion.setText("")

        }
    }
    private fun displayMessage(message: String?) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

}