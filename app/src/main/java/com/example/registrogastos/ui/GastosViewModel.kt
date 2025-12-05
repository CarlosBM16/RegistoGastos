package com.example.registrogastos.ui

import androidx.lifecycle.ViewModel
import com.example.registrogastos.model.Gasto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GastosViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GastosUiState())
    val uiState: StateFlow<GastosUiState> = _uiState.asStateFlow()

    fun agregarGasto(gasto: Gasto) {
        val listaActual = _uiState.value.gastos + gasto
        val total = listaActual.sumOf { it.valor ?: 0.0}

        _uiState.value = _uiState.value.copy(
            gastos = listaActual,
            gastoTotal = total
        )
    }

    fun eliminarGasto(gasto: Gasto) {
        val listaActual = _uiState.value.gastos - gasto
        val total = listaActual.sumOf { it.valor ?: 0.0 }

        _uiState.value = _uiState.value.copy(
            gastos = listaActual,
            gastoTotal = total
        )
    }

}