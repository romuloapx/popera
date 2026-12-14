package com.popera.app.ui.navigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Games
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.popera.app.AppContainer
import com.popera.app.core.model.CategoryId
import com.popera.app.feature.categories.CategoriesScreen
import com.popera.app.feature.games.GamesScreen
import com.popera.app.feature.home.HomeScreen
import com.popera.app.feature.match.MatchScreen
import com.popera.app.feature.match.MatchViewModel
import com.popera.app.feature.profile.ProfileScreen
import com.popera.app.feature.profile.ProfileViewModel

enum class PoperaDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    HOME("home", "Início", Icons.Rounded.Home),
    CATEGORIES("categories", "Categorias", Icons.Rounded.Category),
    GAMES("games", "Jogos", Icons.Rounded.Games),
    MATCH("match", "Partida", Icons.Rounded.PlayCircle),
    PROFILE("profile", "Perfil", Icons.Rounded.Person)
}

@Composable
fun PoperaAppScaffold(
    container: AppContainer,
    windowSizeClass: WindowSizeClass
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isExpandedScreen = windowSizeClass.widthSizeClass != WindowWidthSizeClass.Compact

    var selectedCategoryFilter by remember { mutableStateOf<CategoryId?>(null) }

    val matchViewModel: MatchViewModel = viewModel(
        factory = MatchViewModel.Factory(container.catalogRepository, container.sessionRepository)
    )
    val profileViewModel: ProfileViewModel = viewModel(
        factory = ProfileViewModel.Factory(container.preferencesRepository)
    )
    val preferences by profileViewModel.preferences.collectAsStateWithLifecycle()

    fun navigateTo(destination: PoperaDestination) {
        navController.navigate(destination.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            if (!isExpandedScreen) {
                NavigationBar {
                    PoperaDestination.entries.forEach { destination ->
                        val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigateTo(destination) },
                            icon = { Icon(destination.icon, contentDescription = destination.label) },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (isExpandedScreen) {
                NavigationRail {
                    PoperaDestination.entries.forEach { destination ->
                        val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTo(destination) },
                            icon = { Icon(destination.icon, contentDescription = destination.label) },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }

            NavHost(
                navController = navController,
                startDestination = PoperaDestination.HOME.route,
                modifier = Modifier.weight(1f)
            ) {
                composable(PoperaDestination.HOME.route) {
                    HomeScreen(
                        playerName = preferences.playerName,
                        catalogRepository = container.catalogRepository,
                        onStartMatchClick = { navigateTo(PoperaDestination.MATCH) },
                        onExploreGamesClick = { navigateTo(PoperaDestination.GAMES) },
                        onSelectGameForMatch = { game ->
                            matchViewModel.selectGameById(game.id)
                            navigateTo(PoperaDestination.MATCH)
                        }
                    )
                }
                composable(PoperaDestination.CATEGORIES.route) {
                    CategoriesScreen(
                        catalogRepository = container.catalogRepository,
                        isExpandedScreen = isExpandedScreen,
                        onCategoryClick = { category ->
                            selectedCategoryFilter = category.id
                            navigateTo(PoperaDestination.GAMES)
                        }
                    )
                }
                composable(PoperaDestination.GAMES.route) {
                    GamesScreen(
                        catalogRepository = container.catalogRepository,
                        initialCategoryFilter = selectedCategoryFilter,
                        isExpandedScreen = isExpandedScreen,
                        onPrepareMatchWithGame = { game ->
                            matchViewModel.selectGameById(game.id)
                            navigateTo(PoperaDestination.MATCH)
                        }
                    )
                }
                composable(PoperaDestination.MATCH.route) {
                    MatchScreen(viewModel = matchViewModel)
                }
                composable(PoperaDestination.PROFILE.route) {
                    ProfileScreen(
                        viewModel = profileViewModel,
                        catalogRepository = container.catalogRepository
                    )
                }
            }
        }
    }
}
