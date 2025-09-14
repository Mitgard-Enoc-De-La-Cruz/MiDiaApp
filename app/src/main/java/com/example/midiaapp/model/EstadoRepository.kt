package com.example.midiaapp.model

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EstadoRepository {

    private val _estado = MutableLiveData<String>()
    val estado: LiveData<String> get() = _estado

    private val dateFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    fun actualizarEstado(etapa: String) {
        val timestamp = dateFormat.format(Date())
        _estado.value = "Etapa actual: $etapa\n⏰ $timestamp"
    }
}