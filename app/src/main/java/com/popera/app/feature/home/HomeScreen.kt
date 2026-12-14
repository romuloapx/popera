package com.popera.app.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.model.GameDefinition
import com.popera.app.ui.components.GameSummaryCard
import com.popera.app.ui.components.PoperaCard
import com.popera.app.ui.components.PoperaSectionHeader
import com.popera.app.ui.theme.PoperaCoral
import com.popera.app.ui.theme.PoperaViolet

@Composable
fun HomeScreen(
    playerName: String,
    catalogRepository: CatalogRepository,
    onStartMatchClick: () -> Unit,
    onExploreGamesClick: () -> Unit,
    onSelectGameForMatch: (GameDefinition) -> Unit,
    modifier: Modifier = Modifier
) {
    val availableGames = catalogRepository.getAvailableGames()
    val allGames = catalogRepository.getGames()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            HeroBanner(
                playerName = playerName,
                onStartMatchClick = onStartMatchClick,
                onExploreGamesClick = onExploreGamesClick
            )
        }

        item {
            PoperaSectionHeader(
                title = "Jogos disponíveis agora",
                subtitle = "Exemplos demonstrativos prontos para testar o fluxo de partida"
            )
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(availableGames, key = { it.id }) { game ->
                    val category = catalogRepository.getCategoryById(game.categoryId)
                    GameSummaryCard(
                        game = game,
                        categoryName = category?.name ?: "Cultura Pop",
                        categoryColor = Color(category?.accentColorHex ?: 0xFFFF4D6D),
                        onClick = { onSelectGameForMatch(game) },
                        modifier = Modifier.width(290.dp)
                    )
                }
            }
        }

        item {
            PoperaSectionHeader(
                title = "Destaques e próximos modos",
                subtitle = "Acompanhe o que está em desenvolvimento no catálogo"
            )
        }

        items(allGames, key = { "highlight_${it.id}" }) { game ->
            val category = catalogRepository.getCategoryById(game.categoryId)
            PoperaCard(
                onClick = { onSelectGameForMatch(game) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = Color(category?.accentColorHex ?: 0xFFFFC83D)
                    )
                    Text(
                        text = game.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = "${category?.name ?: "Geral"} • ${game.availability.label}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun HeroBanner(
    playerName: String,
    onStartMatchClick: () -> Unit,
    onExploreGamesClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        PoperaViolet.copy(alpha = 0.85f),
                        PoperaCoral.copy(alpha = 0.9f)
                    )
                )
            )
            .padding(20.dp)
    ) {
        Column {
            Text(
                text = "Olá, $playerName",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Popera",
                style = MaterialTheme.typography.displaySmall,
                color = Color.White
            )
            Text(
                text = "Party game local de cultura pop para reunir amigos em desafios de música, filmes, séries e videogames.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.92f),
                modifier = Modifier.padding(top = 8.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onStartMatchClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF161826)
                    )
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Iniciar partida")
                }
                OutlinedButton(
                    onClick = onExploreGamesClick,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    )
                ) {
                    Text("Explorar jogos")
                }
            }
        }
    }
}
