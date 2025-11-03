package com.unirfp.calculadorasalario.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun ScreenForm(
    onSend: (
        edad: String,
        grupoProfesional: String,
        numPagas: String,
        salarioBruto: String,
        gradoDiscapacidad: String,
        estadoCivil: String,
        numHijos: String
    ) -> Unit
) {
    var edad by remember { mutableStateOf("") }
    var grupoProfesional by remember { mutableStateOf("") }
    var numPagas by remember { mutableStateOf("") }
    var salarioBruto by remember { mutableStateOf("") }
    var gradoDiscapacidad by remember { mutableStateOf("") }
    var estadoCivil by remember { mutableStateOf("") }
    var numHijos by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = edad,
            onValueChange = { edad = it },
            label = { Text("Edad") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = grupoProfesional,
            onValueChange = { grupoProfesional = it },
            label = { Text("Grupo profesional") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = numPagas,
            onValueChange = { numPagas = it },
            label = { Text("Número de pagas") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = salarioBruto,
            onValueChange = { salarioBruto = it },
            label = { Text("Salario bruto anual") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = gradoDiscapacidad,
            onValueChange = { gradoDiscapacidad = it },
            label = { Text("Grado de discapacidad") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = estadoCivil,
            onValueChange = { estadoCivil = it },
            label = { Text("Estado civil") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = numHijos,
            onValueChange = { numHijos = it },
            label = { Text("Número de hijos") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                onSend(
                    edad,
                    grupoProfesional,
                    numPagas,
                    salarioBruto,
                    gradoDiscapacidad,
                    estadoCivil,
                    numHijos
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }
    }
}
