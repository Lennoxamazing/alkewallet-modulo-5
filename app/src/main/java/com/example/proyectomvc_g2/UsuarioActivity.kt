package com.example.proyectomvc_g2

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectomvc_g2.databinding.ActivityDonationBinding
import com.example.proyectomvc_g2.databinding.ActivityUsuarioBinding
import com.example.proyectomvc_g2.model.UsuarioModel


class UsuarioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUsuarioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUsuarioBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.progressBar.visibility = View.VISIBLE

        binding.btnGuardar.setOnClickListener {
            val nombre = binding.txtNombre.getText().toString().uppercase()
            val apellido = binding.txtApellido.getText().toString().uppercase()

            if (nombre.isEmpty() || apellido.isEmpty()) {
                Toast.makeText(this, "Los campos no pueden estar vacíos", Toast.LENGTH_LONG).show()
            } else {
                UsuarioModel.saveUser(nombre, apellido)
                Toast.makeText(this, "Datos de perfil guardados", Toast.LENGTH_LONG).show();
                this.finish()
            }
            binding.progressBar.visibility = View.GONE
        }
    }
}