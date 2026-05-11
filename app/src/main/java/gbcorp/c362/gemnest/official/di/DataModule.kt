package gbcorp.c362.gemnest.official.di

import gbcorp.c362.gemnest.official.data.repository.GMNSTCartRepository
import gbcorp.c362.gemnest.official.data.repository.GMNSTOnboardingRepo
import gbcorp.c362.gemnest.official.data.repository.GMNSTOrderRepository
import gbcorp.c362.gemnest.official.data.repository.GMNSTProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        GMNSTOnboardingRepo(
            gmnstOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { GMNSTProductRepository() }

    single {
        GMNSTCartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        GMNSTOrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}