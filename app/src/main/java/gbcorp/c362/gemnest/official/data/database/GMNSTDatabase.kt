package gbcorp.c362.gemnest.official.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c362.gemnest.official.data.dao.CartItemDao
import gbcorp.c362.gemnest.official.data.dao.OrderDao
import gbcorp.c362.gemnest.official.data.database.converter.Converters
import gbcorp.c362.gemnest.official.data.entity.GMNSTCartItemEntity
import gbcorp.c362.gemnest.official.data.entity.GMNSTOrderEntity

@Database(
    entities = [GMNSTCartItemEntity::class, GMNSTOrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class GMNSTDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}