package com.popera.app

import android.app.Application
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.data.PreferencesRepository
import com.popera.app.core.data.SessionRepository

class AppContainer(application: Application) {
    val catalogRepository: CatalogRepository by lazy { CatalogRepository() }
    val sessionRepository: SessionRepository by lazy { SessionRepository() }
    val preferencesRepository: PreferencesRepository by lazy { PreferencesRepository(application) }
}

class PoperaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
