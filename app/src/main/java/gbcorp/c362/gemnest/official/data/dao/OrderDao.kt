package gbcorp.c362.gemnest.official.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import gbcorp.c362.gemnest.official.data.entity.GMNSTOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders")
    fun observeAll(): Flow<List<GMNSTOrderEntity>>

    @Query("SELECT * FROM orders")
    suspend fun getAll(): List<GMNSTOrderEntity>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    fun observeByNumber(orderNumber: String): Flow<GMNSTOrderEntity?>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    suspend fun getByNumber(orderNumber: String): GMNSTOrderEntity?

    @Insert
    suspend fun save(orderEntity: GMNSTOrderEntity): Long

    @Query("DELETE FROM orders WHERE order_number = :orderNumber")
    suspend fun deleteByNumber(orderNumber: String)
}