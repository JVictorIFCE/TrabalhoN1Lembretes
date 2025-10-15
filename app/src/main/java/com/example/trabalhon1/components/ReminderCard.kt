package com.example.trabalhon1.components


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.trabalhon1.models.ReminderEntity

@Composable
fun LembreteCard(
    lembrete: ReminderEntity,
    onEditar: () -> Unit,
    onExcluir: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(lembrete.texto, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(4.dp))
            Text(lembrete.dataCriacao, style = MaterialTheme.typography.bodySmall)

            Row {
                TextButton(onClick = onEditar) { Text("Editar") }
                TextButton(onClick = onExcluir) { Text("Excluir") }
            }
        }
    }
}