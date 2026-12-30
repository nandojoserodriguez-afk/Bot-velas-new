package com.botvelas.app

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var scanning by remember { mutableStateOf(false) }
                var autoTrade by remember { mutableStateOf(false) }
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text("BOT VELAS", style = MaterialTheme.typography.headlineLarge)
                    Text("Escáner Quotex · M1")
                    HorizontalDivider()
                    Text("ESTRATEGIA", style = MaterialTheme.typography.titleMedium)
                    Text("SMA 10 · RSI 14 Wilder · RSI entre 30 y 70")
                    Text("Cruce de cierre confirmado · filtro de cuerpo 2× · distancia SMA 1,5×")
                    Text("Pago mínimo: 85% · vencimiento: 1 minuto")
                    HorizontalDivider()
                    Text("OPERACIÓN", style = MaterialTheme.typography.titleMedium)
                    Text("Importe configurado: $10")
                    Text("Modo de cuenta: DEMO requerido")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }) {
                            Text("Configurar accesibilidad")
                        }
                    }
                    Button(onClick = { scanning = !scanning }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (scanning) "Detener escáner" else "Iniciar escáner")
                    }
                    Text(if (scanning) "Escáner solicitado. Falta conectar una fuente verificada de velas." else "Escáner detenido")
                    Row {
                        Text("Ejecución automática")
                        Spacer(Modifier.weight(1f))
                        Switch(checked = autoTrade, onCheckedChange = { autoTrade = it }, enabled = false)
                    }
                    Text("Ejecución bloqueada en esta versión base. Primero se debe validar la lectura real de velas y la detección inequívoca de DEMO.")
                    HorizontalDivider()
                    Text("HISTORIAL", style = MaterialTheme.typography.titleMedium)
                    Text("Todavía no hay señales registradas.")
                }
            }
        }
    }
}
