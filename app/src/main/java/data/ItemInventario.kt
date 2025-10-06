package data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inventario") // faz com que essa classe represente uma db
data class ItemInventario(
    //  chave primária
    @PrimaryKey(autoGenerate = true)
    // caracteristicas dos itens
    val id: Long = 0,
    val nome: String,
    val quantidade: Int,
    val raridade: String
)
