package com.example.registrogastos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.registrogastos.model.Gasto
import com.example.registrogastos.ui.theme.RegistroGastosTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun GastosScreen(
    gastosViewModel: GastosViewModel = viewModel()

) {
    val gameUiState by gastosViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
            NuevoGasto(gastosViewModel)

            ListaGastos(gastosViewModel)
    }
}

@Composable
fun NuevoGasto(
    viewModel: GastosViewModel
) {
    var valor by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    Column (
        modifier = Modifier.padding(10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TextField(
                value = valor,
                onValueChange = { valor = it },
                label = { Text("Valor")},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .weight(1f),
                shape = RoundedCornerShape(12.dp)
            )

            TextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descipción")},
                modifier = Modifier
                    .weight(2.5f),
                shape = RoundedCornerShape(12.dp)
            )
        }
        Row {
            Button(
                onClick = {
                    if (valor.isNotBlank() && valor.isNotBlank()) {
                        val cantidad = valor.toDoubleOrNull() ?: 0.0

                        val nuevoGasto = Gasto(
                            descripcion = descripcion,
                            valor = cantidad,
                            fecha = System.currentTimeMillis()
                        )

                        viewModel.agregarGasto(nuevoGasto)

                        valor = ""
                        descripcion = ""
                    }
                }
            ) {
                Text("Añadir gasto")
            }
        }
    }
}

@Composable
fun ListaGastos(
    viewModel: GastosViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn {
        items(uiState.gastos) { gasto ->
            Gasto(
                gasto = gasto,
                onEliminar = { viewModel.eliminarGasto(gasto) }
            )
        }
    }
}

@Composable
fun Gasto (
    gasto: Gasto,
    onEliminar: () -> Unit
) {
    Card (
        modifier = Modifier
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row (
            modifier = Modifier
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column (
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "${gasto.valor}€",
                )
                Text(
                    text = "${gasto.descripcion}"
                )

                Text(
                    text = "Fecha: ${formatearFecha(gasto.fecha)}",
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            IconButton(
                onClick = onEliminar,
                modifier = Modifier
                    .padding(start = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar gasto",
                    tint = androidx.compose.ui.graphics.Color.Red
                )
            }
        }
    }
}

fun formatearFecha(timeStamp: Long) : String {
    val sdf = SimpleDateFormat("dd/MM/yyy HH:mm", Locale.getDefault())
    sdf.timeZone = java.util.TimeZone.getDefault()
    return sdf.format(Date(timeStamp))
}


@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    RegistroGastosTheme {
        GastosScreen()
    }
}
