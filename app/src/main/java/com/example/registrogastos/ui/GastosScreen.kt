package com.example.registrogastos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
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

@Composable
fun GastosScreen(
    gastosViewModel: GastosViewModel = viewModel()

) {
    val gameUiState by gastosViewModel.uiState.collectAsState()

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(

        ) {
            NuevoGasto(gastosViewModel)
        }
    }
}

@Composable
fun NuevoGasto(
    viewModel: GastosViewModel
) {
    var valor by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    Column {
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
                            valor = cantidad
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


@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    RegistroGastosTheme {
        GastosScreen()
    }
}
