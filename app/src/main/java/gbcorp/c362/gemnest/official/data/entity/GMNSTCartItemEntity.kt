package gbcorp.c362.gemnest.official.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class GMNSTCartItemEntity(
    @PrimaryKey val id: Int,
    val quantity: Int,
)