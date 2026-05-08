package com.example.cal_prestamo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CalculadoraPrestamo()
            }
        }
    }
}

@Composable
fun CalculadoraPrestamo() {

    var monto by remember { mutableStateOf("") }
    var interes by remember { mutableStateOf("") }
    var tiempo by remember { mutableStateOf("") }

    var cuotaMensual by remember { mutableStateOf("") }
    var totalPagar by remember { mutableStateOf("") }
    var interesTotal by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
                    )
                )
            )
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .align(Alignment.Center),

            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Calculadora de Prestamo",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                OutlinedTextField(
                    value = monto,
                    onValueChange = { monto = it },
                    label = { Text("Monto del prestamo") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = interes,
                    onValueChange = { interes = it },
                    label = { Text("Interes anual (%)") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = tiempo,
                    onValueChange = { tiempo = it },
                    label = { Text("Tiempo en meses") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {

                        try {

                            val p = monto.toDouble()
                            val tasaAnual = interes.toDouble()
                            val n = tiempo.toInt()

                            val i = (tasaAnual / 100) / 12

                            val cuota = (p * i * (1 + i).pow(n)) /
                                    ((1 + i).pow(n) - 1)

                            val total = cuota * n
                            val interesPagado = total - p

                            cuotaMensual =
                                "Cuota mensual: S/. %.2f".format(cuota)

                            totalPagar =
                                "Total a pagar: S/. %.2f".format(total)

                            interesTotal =
                                "Interes total: S/. %.2f".format(interesPagado)

                        } catch (e: Exception) {

                            cuotaMensual = "Ingrese datos validos"
                            totalPagar = ""
                            interesTotal = ""
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp)
                ) {

                    Text(
                        text = "Calcular",
                        fontSize = 18.sp
                    )
                }

                HorizontalDivider()

                Text(
                    text = cuotaMensual,
                    fontSize = 18.sp
                )

                Text(
                    text = interesTotal,
                    fontSize = 18.sp
                )

                Text(
                    text = totalPagar,
                    fontSize = 18.sp
                )
            }
        }
    }
}