package com.example.ententity_actitivit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import data.AppDatabase
import data.InventarioRepository
import com.example.ententity_actitivit.ui.theme.Ententity_actitivitTheme
import com.example.ententity_actitivit.viewModel.InventarioViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AppDatabase.getDatabase(applicationContext).itemDao()
        val repository = InventarioRepository(dao)
        val viewModelFactory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return InventarioViewModel(repository) as T
            }
        }

        setContent {
            val viewModel = ViewModelProvider(this, viewModelFactory)
                .get(InventarioViewModel::class.java)

            setContent {
                Ententity_actitivitTheme {
                    InventarioScreen(viewModel)
                }
            }

        }
    }
}

@Composable
fun InventarioScreen(viewModel: InventarioViewModel) {
    var nome by remember { mutableStateOf("") }
    var quantidade by remember { mutableStateOf("") }
    var raridade by remember { mutableStateOf("") }
    val itens by viewModel.todosItens.collectAsState(initial = emptyList())

    Column(Modifier.padding(16.dp)) {
        Text("Adicionar Item ao Inventário", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = nome, onValueChange = { nome = it }, label = { Text("Nome") })
        OutlinedTextField(value = quantidade, onValueChange = { quantidade = it }, label = { Text("Quantidade") })
        OutlinedTextField(value = raridade, onValueChange = { raridade = it }, label = { Text("Raridade") })

        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            if (nome.isNotEmpty() && quantidade.isNotEmpty() && raridade.isNotEmpty()) {
                viewModel.adicionarItem(nome, quantidade.toInt(), raridade)
                nome = ""
                quantidade = ""
                raridade = ""
            }
        }) {
            Text("Salvar Item")
        }

        Spacer(Modifier.height(16.dp))
        Text("Inventário:", style = MaterialTheme.typography.titleMedium)

        LazyColumn {
            items(itens.size) { i ->
                val item = itens[i]
                Text("${item.nome} (${item.raridade}) — Quantidade: ${item.quantidade}")
                Divider()
            }
        }
    }
}
