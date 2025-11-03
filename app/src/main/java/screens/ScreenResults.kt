package com.unirfp.calculadorasalario.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScreenResults(
    salarioBruto: Double,
    salarioNeto: Double,
    retencion: Double,
    deducciones: Double,
    numPagas: Int,
    onBack: () -> Unit
) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Salario bruto anual: %.2f €".format(salarioBruto))
        Text("Salario neto anual: %.2f €".format(salarioNeto))
        Text("Retención IRPF: %.2f €".format(retencion))
        Text("Deducciones: %.2f €".format(deducciones))
        Text("Número de pagas: $numPagas")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack, Modifier.fillMaxWidth()) {
            Text("Volver")
        }
    }
}
