package com.example.midiaapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.midiaapp.databinding.ActivityRecordatoriosBinding

class RecordatoriosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecordatoriosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecordatoriosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Agregar funcionalidad básica
        binding.btnAgregarRecordatorio.setOnClickListener {
            Toast.makeText(this, "Funcionalidad de agregar recordatorio", Toast.LENGTH_SHORT).show()
        }
    }
}