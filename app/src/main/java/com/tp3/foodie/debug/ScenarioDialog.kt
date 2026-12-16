package com.tp3.foodie.ui.debug

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.data.remote.ScenarioConfig
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

// Panel de pruebas: elige el escenario del mock y una demora artificial
@Composable
fun ScenarioDialog(
    onDismiss: () -> Unit,
    onApply: (recargar: Boolean) -> Unit
) {
    var escenario by remember { mutableStateOf(ScenarioConfig.escenario) }
    var demora by remember { mutableIntStateOf(ScenarioConfig.demoraMs) }

    fun aplicar(recargar: Boolean) {
        ScenarioConfig.escenario = escenario
        ScenarioConfig.demoraMs = demora
        onApply(recargar)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Mock scenario") },
        text = {
            Column {
                Text("Scenario", style = MaterialTheme.typography.labelLarge)
                ScenarioConfig.escenarios.forEach { nombre ->
                    OpcionRadio(nombre, escenario == nombre) { escenario = nombre }
                }
                Spacer(Modifier.height(12.dp))
                Text("Delay", style = MaterialTheme.typography.labelLarge)
                listOf(0, 2000, 5000).forEach { ms ->
                    OpcionRadio(if (ms == 0) "None" else "$ms ms", demora == ms) { demora = ms }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { aplicar(true) }) { Text("Apply and reload", color = Naranja) }
        },
        dismissButton = {
            TextButton(onClick = { aplicar(false) }) { Text("Apply only", color = Naranja) }
        }
    )
}

@Composable
private fun OpcionRadio(texto: String, seleccionado: Boolean, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .selectable(selected = seleccionado, onClick = onClick, role = Role.RadioButton),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = seleccionado,
            onClick = null,
            colors = RadioButtonDefaults.colors(selectedColor = Naranja)
        )
        Text(texto, modifier = Modifier.padding(start = 8.dp))
    }
}

@Preview
@Composable
private fun ScenarioDialogPreview() {
    FoodieTheme { ScenarioDialog(onDismiss = {}, onApply = {}) }
}