package upch.mluque.mobile_system_practice1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import upch.mluque.mobile_system_practice1.ui.theme.Mobile_system_practice1Theme
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mobile_system_practice1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    anioBisiesto(
                        titulo = "App para calcular el Año Bisiesto",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun anioBisiesto(titulo: String, modifier: Modifier = Modifier) {
    // Esto usamos para almacenar el resultado después de pressionar el botón
    var textoResultado by remember { mutableStateOf("Presionar el botón para verificar si el año actual es bisiesto o no") }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = titulo,
            modifier = Modifier.padding(16.dp)
        )

        Button(
            onClick = {
                // Obtenemos la fecha actual y calcular bisiesto
                val fechaActual = obtenerFechaActual()
                val anio = fechaActual.year // extraemos el año
                val esBisiesto = calcularBisiesto(anio)

                // Actualizamos el resultado
                textoResultado = if (esBisiesto) {
                    "¡El año $anio es bisiesto!\nFecha actual: $fechaActual"
                } else {
                    "El año $anio no es bisiesto.\nFecha actual: $fechaActual"
                }
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Verificador Bisiesto")
        }

        Text(
            text = textoResultado,
            modifier = Modifier.padding(16.dp)
        )
    }
}

// Con esta función obtenemos la fecha actual
fun obtenerFechaActual(): LocalDate {
    return LocalDate.now()
}

// En cambio con esta fucnión usamos para calcular si un año es bisiesto
fun calcularBisiesto(anio: Int): Boolean {
    if (anio % 400 == 0) {
        return true
    }
    if (anio % 100 == 0) {
        return false
    }
    return anio % 4 == 0
}

// @Preview(showBackground = true)
//@Composable
// fun GreetingPreview() {
//    MyApplicationsssTheme {
//        Greeting("Android")
//    }
//}