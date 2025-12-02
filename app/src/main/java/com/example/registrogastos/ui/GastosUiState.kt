package com.example.registrogastos.ui

import com.example.registrogastos.model.Gasto


data class GastosUiState(
    val gastoTotal: Double = 0.0,
    val gastos: List<Gasto> = emptyList()
)