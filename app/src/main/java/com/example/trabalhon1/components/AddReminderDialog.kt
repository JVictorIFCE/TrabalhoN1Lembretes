package com.example.trabalhon1.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.trabalhon1.models.ReminderEntity

@Composable
fun AddReminderDialog(
    lembrete: ReminderEntity?,   // Agora usa a entidade do models
    onDismiss: () -> Unit,
    onConfirmar: (String) -> Unit
) {
    var texto by remember { mutableStateOf(lembrete?.texto ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (lembrete == null) "Novo Lembrete" else "Editar Lembrete") },
        text = {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Texto") }
            )
        },
        confirmButton = {
            Button(onClick = {
                if (texto.isNotBlank()) onConfirmar(texto)
            }) {
                Text("Salvar")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

