package com.example.trabalhon1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.trabalhon1.models.ReminderEntity
import com.example.trabalhon1.components.AddReminderDialog
import com.example.trabalhon1.components.LembreteCard
import com.example.trabalhon1.viewmodel.ReminderViewModel


class MainActivity : ComponentActivity() {
    private val viewModel: ReminderViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _root_ide_package_.com.example.trabalhon1.ui.theme.TrabalhoN1Theme {
                App(viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(viewModel: ReminderViewModel) {
    val lista by viewModel.lista.observeAsState(emptyList())

    var mostrarDialogo by remember { mutableStateOf(false) }
    var lembreteEditar: ReminderEntity? by remember { mutableStateOf(null) }
    var mostrarMenu by remember { mutableStateOf(false) }
    var mostrarSobre by remember { mutableStateOf(false) }
    var textoBusca by remember { mutableStateOf("") }

    // Filtra os lembretes conforme o texto digitado
    val lembretesFiltrados = lista.filter {
        it.texto.contains(textoBusca, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    OutlinedTextField(
                        value = textoBusca,
                        onValueChange = { textoBusca = it },
                        singleLine = true,
                        placeholder = { Text("Buscar lembretes") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Buscar"
                            )
                        },
                        trailingIcon = {
                            if (textoBusca.isNotEmpty()) {
                                IconButton(onClick = { textoBusca = "" }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Limpar"
                                    )
                                }
                            }
                        },
                    )
                },
                actions = {
                    IconButton(onClick = { mostrarMenu = !mostrarMenu }) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Menu"
                        )
                    }

                    DropdownMenu(
                        expanded = mostrarMenu,
                        onDismissRequest = { mostrarMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Excluir tudo") },
                            onClick = {
                                viewModel.excluirTudo()
                                mostrarMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Sobre o app") },
                            onClick = {
                                mostrarSobre = true
                                mostrarMenu = false
                            }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                lembreteEditar = null
                mostrarDialogo = true
            }) {
                Text("+")
            }
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(padding)
        ) {
            items(lembretesFiltrados.size) { index ->
                val lembrete = lembretesFiltrados[index]
                LembreteCard(
                    lembrete = lembrete,
                    onEditar = {
                        lembreteEditar = lembrete
                        mostrarDialogo = true
                    },
                    onExcluir = { viewModel.excluir(lembrete) }
                )
            }
        }

        if (mostrarDialogo) {
            AddReminderDialog(
                lembrete = lembreteEditar,
                onDismiss = { mostrarDialogo = false },
                onConfirmar = { texto ->
                    if (lembreteEditar == null) viewModel.adicionar(texto)
                    else viewModel.editar(lembreteEditar!!, texto)
                    mostrarDialogo = false
                }
            )
        }

        if (mostrarSobre) {
            AlertDialog(
                onDismissRequest = { mostrarSobre = false },
                confirmButton = {
                    TextButton(onClick = { mostrarSobre = false }) {
                        Text("OK")
                    }
                },
                title = { Text("Sobre o app") },
                text = {
                    Text("App de lembretes desenvolvido em Kotlin e Jetpack Compose.\nVersão 1.0")
                }
            )
        }
    }
}

