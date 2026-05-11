package gbcorp.c362.gemnest.official

import android.app.Application
import gbcorp.c362.gemnest.official.di.dataModule
import gbcorp.c362.gemnest.official.di.dispatcherModule
import gbcorp.c362.gemnest.official.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class GMNSTApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@GMNSTApplication)
            modules(appModules)
        }
    }
}