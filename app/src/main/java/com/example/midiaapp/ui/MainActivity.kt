package com.example.midiaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.midiaapp.databinding.ActivityMainBinding
import com.example.midiaapp.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Observar cambios en el estado
        viewModel.estado.observe(this) { estado ->
            binding.tvEstado.text = estado
        }

        viewModel.actualizarEstado("onCreate")

        // Eventos UI
        binding.btnToast.setOnClickListener {
            Toast.makeText(this, "Este es un Toast", Toast.LENGTH_SHORT).show()
        }

        binding.btnSnackbar.setOnClickListener {
            Snackbar.make(binding.root, "Este es un Snackbar", Snackbar.LENGTH_LONG)
                .setAction("Acción") {
                    Toast.makeText(this, "Acción del Snackbar", Toast.LENGTH_SHORT).show()
                }
                .show()
        }

        binding.btnDialog.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Confirmación")
                .setMessage("¿Quieres continuar con este recordatorio?")
                .setPositiveButton("Sí") { _, _ ->
                    Toast.makeText(this, "Confirmado", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
        }

        // Navegación con BottomNavigation
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    Snackbar.make(binding.root, "Estás en Inicio", Snackbar.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_recordatorios -> {
                    startActivity(Intent(this, RecordatoriosActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    override fun onStart() {
        super.onStart()
        viewModel.actualizarEstado("onStart")
    }

    override fun onResume() {
        super.onResume()
        viewModel.actualizarEstado("onResume")
    }

    override fun onPause() {
        super.onPause()
        viewModel.actualizarEstado("onPause")
    }

    override fun onStop() {
        super.onStop()
        viewModel.actualizarEstado("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.actualizarEstado("onDestroy")
    }
}