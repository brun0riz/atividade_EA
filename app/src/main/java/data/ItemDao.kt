package data


import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao // Data Acess Only - basicamente marca a interface como provedor de consultas para o ROOM
interface ItemDao {

    // Caso um ID seja identico a um já associado, o troca
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(item: ItemInventario)

    @Query("SELECT * FROM inventario")
    // Re-emite a lista sempre que tiver uma mudança na tabela
    fun buscarTodos(): Flow<List<ItemInventario>>

    @Update
    suspend fun atualizar(item: ItemInventario)
}
