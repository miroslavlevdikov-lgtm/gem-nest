package gbcorp.c362.gemnest.official.di

import gbcorp.c362.gemnest.official.data.datastore.GMNSTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { GMNSTOnboardingPrefs(androidContext()) }
}