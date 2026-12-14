package com.popera.app.feature.games

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.GameAvailability
import com.popera.app.core.model.GameDefinition
import com.popera.app.ui.components.GameSummaryCard
import com.popera.app.ui.components.PoperaSectionHeader

@Composable
fun GamesScreen(
    catalogRepository: CatalogRepository,
    initialCategoryFilter: CategoryId?,
    isExpandedScreen: Boolean,
    onPrepareMatchWithGame: (GameDefinition) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember(initialCategoryFilter) { mutableStateOf(initialCategoryFilter) }
    var selectedGameForDetails by remember { mutableStateOf<GameDefinition?>(null) }

    val categories = catalogRepository.getAvailableCategories()
    val games = remember(selectedCategory) {
        if (selectedCategory == null) {
            catalogRepository.getGames()
        } else {
            catalogRepository.getGamesByCategory(selectedCategory!!)
        }
    }

    val columns = if (isExpandedScreen) 2 else 1

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(columns) }) {
            Column {
                PoperaSectionHeader(
                    title = "Catálogo de jogos",
                    subtitle = "Jogos demonstrativos para validar a estrutura do Popera"
                )
                LazyRow(
                    modifier = Modifier.padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("Todos") }
                        )
                    }
                    items(categories, key = { it.id.name }) { category ->
                        FilterChip(
                            selected = selectedCategory == category.id,
                            onClick = {
                                selectedCategory = if (selectedCategory == category.id) null else category.id
                            },
                            label = { Text(category.name) }
                        )
                    }
                }
            }
        }

        items(games, key = { it.id }) { game ->
            val category = catalogRepository.getCategoryById(game.categoryId)
            GameSummaryCard(
                game = game,
                categoryName = category?.name ?: "Cultura Pop",
                categoryColor = Color(category?.accentColorHex ?: 0xFFFF4D6D),
                onClick = { selectedGameForDetails = game }
            )
        }
    }

    selectedGameForDetails?.let { game ->
        val category = catalogRepository.getCategoryById(game.categoryId)
        AlertDialog(
            onDismissRequest = { selectedGameForDetails = null },
            title = { Text(game.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Categoria: ${category?.name ?: "Geral"}",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = "Status: ${game.availability.label}",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = "Participantes: ${game.playersLabel} • Duração estimada: ~${game.estimatedMinutes} min",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = game.shortDescription,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            },
            confirmButton = {
                if (game.availability == GameAvailability.AVAILABLE) {
                    Button(
                        onClick = {
                            selectedGameForDetails = null
                            onPrepareMatchWithGame(game)
                        }
                    ) {
                        Text("Preparar partida")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedGameForDetails = null }) {
                    Text("Fechar")
                }
            }
        )
    }
}
