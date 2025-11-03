package com.unirfp.calculadorasalario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.unirfp.calculadorasalario.screens.ScreenForm
import com.unirfp.calculadorasalario.screens.ScreenResults
import com.unirfp.calculadorasalario.ui.theme.CalculadoraSalarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aplica el tema Material3
            CalculadoraSalarioTheme {
                // Estado de la pantalla
                var showResults by remember { mutableStateOf(false) }
                var salarioBruto by remember { mutableStateOf(0.0) }
                var numPagas by remember { mutableStateOf(0) }
                var retencion by remember { mutableStateOf(0.0) }
                var deducciones by remember { mutableStateOf(0.0) }
                var salarioNeto by remember { mutableStateOf(0.0) }

                if (!showResults) {
                    ScreenForm { edad, grupoProfesional, numPagasStr, salarioBrutoStr,
                                 gradoDiscapacidad, estadoCivil, numHijos ->

                        // Convertir inputs a valores numéricos
                        salarioBruto = salarioBrutoStr.toDoubleOrNull() ?: 0.0
                        numPagas = numPagasStr.toIntOrNull() ?: 0

                        // Cálculos de salario
                        retencion = salarioBruto * 0.12
                        deducciones = salarioBruto * 0.08
                        salarioNeto = salarioBruto - retencion - deducciones

                        showResults = true
                    }
                } else {
                    ScreenResults(
                        salarioBruto = salarioBruto,
                        salarioNeto = salarioNeto,
                        retencion = retencion,
                        deducciones = deducciones,
                        numPagas = numPagas
                    ) {
                        showResults = false
                    }
                }
            }
        }
    }
}
