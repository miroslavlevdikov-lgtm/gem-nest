package gbcorp.c362.gemnest.official.di

import androidx.room.Room
import gbcorp.c362.gemnest.official.data.database.GMNSTDatabase
import org.koin.dsl.module

private const val DB_NAME = "gmnst_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = GMNSTDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<GMNSTDatabase>().cartItemDao() }

    single { get<GMNSTDatabase>().orderDao() }
}