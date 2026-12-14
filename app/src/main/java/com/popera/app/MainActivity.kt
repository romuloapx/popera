package com.popera.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.popera.app.core.model.UserPreferences
import com.popera.app.ui.navigation.PoperaAppScaffold
import com.popera.app.ui.theme.PoperaTheme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appContainer = (application as PoperaApplication).container

        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            val preferences by appContainer.preferencesRepository.userPreferences
                .collectAsStateWithLifecycle(initialValue = UserPreferences())

            PoperaTheme(darkTheme = preferences.preferDarkTheme) {
                PoperaAppScaffold(
                    container = appContainer,
                    windowSizeClass = windowSizeClass
                )
            }
        }
    }
}
