package data

import kotlinx.coroutines.flow.Flow

class InventarioRepository(private val itemDao: ItemDao) {

    val todosItens: Flow<List<ItemInventario>> = itemDao.buscarTodos()

    suspend fun inserir(item: ItemInventario) {
        itemDao.inserir(item)
    }

    suspend fun atualizar(item: ItemInventario) {
        itemDao.atualizar(item)
    }
}
