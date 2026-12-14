package com.popera.app.feature.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.LocalMovies
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Theaters
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.GameDefinition
import com.popera.app.ui.theme.CategoryGamesColor
import com.popera.app.ui.theme.CategoryMoviesColor
import com.popera.app.ui.theme.CategoryMusicColor
import com.popera.app.ui.theme.PoperaCoral
import com.popera.app.ui.theme.PoperaCyan
import com.popera.app.ui.theme.PoperaGold
import com.popera.app.ui.theme.PoperaViolet

private data class HomePartyOption(
    val categoryId: CategoryId,
    val windowTitle: String,
    val buttonLabel: String,
    val subtitle: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val mainIcon: ImageVector,
    val badgeIcon: ImageVector
)

@Composable
fun HomeScreen(
    playerName: String,
    catalogRepository: CatalogRepository,
    onStartMatchClick: () -> Unit,
    onExploreGamesClick: () -> Unit,
    onSelectGameForMatch: (GameDefinition) -> Unit,
    modifier: Modifier = Modifier
) {
    val partyOptions = listOf(
        HomePartyOption(
            categoryId = CategoryId.MUSIC,
            windowTitle = "Party de Música",
            buttonLabel = "Jogar Música",
            subtitle = "Hits, artistas e desafios sonoros",
            primaryColor = CategoryMusicColor,
            secondaryColor = PoperaCoral,
            mainIcon = Icons.Rounded.Headphones,
            badgeIcon = Icons.Rounded.MusicNote
        ),
        HomePartyOption(
            categoryId = CategoryId.VIDEOGAMES,
            windowTitle = "Party de Games",
            buttonLabel = "Jogar Games",
            subtitle = "Franquias, fases e nostalgia gamer",
            primaryColor = CategoryGamesColor,
            secondaryColor = PoperaCyan,
            mainIcon = Icons.Rounded.SportsEsports,
            badgeIcon = Icons.Rounded.Star
        ),
        HomePartyOption(
            categoryId = CategoryId.MOVIES,
            windowTitle = "Party de Filmes",
            buttonLabel = "Jogar Filmes",
            subtitle = "Cenas icônicas, trilhas e cinema",
            primaryColor = CategoryMoviesColor,
            secondaryColor = PoperaGold,
            mainIcon = Icons.Rounded.Theaters,
            badgeIcon = Icons.Rounded.LocalMovies
        )
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Olá, $playerName!",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "O que vamos jogar hoje?",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Escolha um tema de cultura pop para reunir o grupo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                items(partyOptions, key = { it.categoryId.name }) { option ->
                    PartyWindowCard(
                        option = option,
                        onClick = {
                            val matchingGame = catalogRepository
                                .getGamesByCategory(option.categoryId)
                                .firstOrNull()
                            if (matchingGame != null) {
                                onSelectGameForMatch(matchingGame)
                            } else {
                                onStartMatchClick()
                            }
                        }
                    )
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Todos jogam juntos no mesmo ambiente!",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(onClick = onStartMatchClick) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Configurar partida")
                        }
                        OutlinedButton(onClick = onExploreGamesClick) {
                            Text("Ver catálogo")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PartyWindowCard(
    option: HomePartyOption,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(230.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Janela ilustrada estilo Party Hub
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.95f)
                .clip(RoundedCornerShape(26.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(26.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(2.dp, option.primaryColor.copy(alpha = 0.75f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                option.primaryColor.copy(alpha = 0.25f),
                                option.secondaryColor.copy(alpha = 0.12f),
                                MaterialTheme.colorScheme.surface
                            )
                        )
                    )
            ) {
                // Elementos decorativos de fundo (figuras geométricas divertidas)
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawCircle(
                        color = option.primaryColor.copy(alpha = 0.14f),
                        radius = size.minDimension * 0.28f,
                        center = Offset(size.width * 0.82f, size.height * 0.28f)
                    )
                    drawCircle(
                        color = option.secondaryColor.copy(alpha = 0.14f),
                        radius = size.minDimension * 0.22f,
                        center = Offset(size.width * 0.18f, size.height * 0.78f)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Faixa de título no topo da janela
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = option.primaryColor
                    ) {
                        Text(
                            text = option.windowTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    // Figura demonstrativa central
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(option.primaryColor.copy(alpha = 0.18f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = option.mainIcon,
                            contentDescription = option.windowTitle,
                            tint = option.primaryColor,
                            modifier = Modifier.size(54.dp)
                        )
                    }

                    Text(
                        text = option.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Botão grande colorido de entrada abaixo da janela
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = option.primaryColor,
                contentColor = Color.White
            )
        ) {
            Icon(
                imageVector = option.badgeIcon,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = option.buttonLabel,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
