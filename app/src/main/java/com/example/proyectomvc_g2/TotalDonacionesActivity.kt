package com.example.proyectomvc_g2

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectomvc_g2.databinding.ActivityTotalDonacionesBinding
import com.example.proyectomvc_g2.model.Donacion

class TotalDonacionesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTotalDonacionesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_total_donaciones)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        Toast.makeText(this, "Total donado" + Donacion.totalAmount, Toast.LENGTH_LONG).show()


        binding = ActivityTotalDonacionesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        val totalAmount = intent.getIntExtra("totalAmount", 0)
        binding.txtMostrarTotal.setText(totalAmount.toString())




    }
}