package com.example.ententity_actitivit.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.InventarioRepository
import data.ItemInventario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class InventarioViewModel(private val repository: InventarioRepository) : ViewModel() {

    val todosItens: Flow<List<ItemInventario>> = repository.todosItens

    fun adicionarItem(nome: String, quantidade: Int, raridade: String) {
        val item = ItemInventario(nome = nome, quantidade = quantidade, raridade = raridade)
        viewModelScope.launch {
            repository.inserir(item)
        }
    }
}
