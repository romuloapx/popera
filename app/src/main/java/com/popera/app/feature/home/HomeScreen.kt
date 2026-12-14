package com.popera.app.feature.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocalMovies
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SportsEsports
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.popera.app.R
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.GameDefinition

private data class HomePartyOption(
    val categoryId: CategoryId,
    val windowTitle: String,
    val buttonLabel: String,
    @DrawableRes val characterDrawable: Int,
    val bannerColor: Color,
    val buttonStartColor: Color,
    val buttonEndColor: Color,
    val buttonBadgeColor: Color,
    val badgeIcon: ImageVector
)

// Cores alinhadas ao esquema visual da referência
private val BgTopCream = Color(0xFFFAF6D2)
private val BgBottomMint = Color(0xFFD8F8EE)
private val FooterTextDark = Color(0xFF232734)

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
            characterDrawable = R.drawable.char_music,
            bannerColor = Color(0xFF2D74F5),
            buttonStartColor = Color(0xFF1A5CE0),
            buttonEndColor = Color(0xFF74A8FF),
            buttonBadgeColor = Color(0xFF1447B8),
            badgeIcon = Icons.Rounded.MusicNote
        ),
        HomePartyOption(
            categoryId = CategoryId.VIDEOGAMES,
            windowTitle = "Party de Games",
            buttonLabel = "Jogar Games",
            characterDrawable = R.drawable.char_games,
            bannerColor = Color(0xFF5ED63A),
            buttonStartColor = Color(0xFFE08500),
            buttonEndColor = Color(0xFFFFBC6B),
            buttonBadgeColor = Color(0xFFC26D00),
            badgeIcon = Icons.Rounded.SportsEsports
        ),
        HomePartyOption(
            categoryId = CategoryId.MOVIES,
            windowTitle = "Party de Filmes",
            buttonLabel = "Jogar Filmes",
            characterDrawable = R.drawable.char_movies,
            bannerColor = Color(0xFFF49AC1),
            buttonStartColor = Color(0xFFE03824),
            buttonEndColor = Color(0xFFFF8875),
            buttonBadgeColor = Color(0xFFB82414),
            badgeIcon = Icons.Rounded.LocalMovies
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(BgTopCream, BgBottomMint)
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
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
                        color = Color(0xFF1A5CE0)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "O que vamos jogar hoje?",
                        style = MaterialTheme.typography.displaySmall,
                        color = FooterTextDark,
                        textAlign = TextAlign.Center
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
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, Color(0xFFB8E2D8))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Todos jogam juntos no mesmo ambiente!",
                            style = MaterialTheme.typography.titleMedium,
                            color = FooterTextDark,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onStartMatchClick,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF1A5CE0),
                                    contentColor = Color.White
                                )
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Configurar partida")
                            }
                            OutlinedButton(
                                onClick = onExploreGamesClick,
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = FooterTextDark
                                )
                            ) {
                                Text("Ver catálogo")
                            }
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
        modifier = modifier.width(225.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Quadrinho com bordas arredondadas e personagem ilustrado
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.92f)
                .clip(RoundedCornerShape(28.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            shadowElevation = 4.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = option.characterDrawable),
                    contentDescription = option.windowTitle,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Faixa superior colorida com o título do modo
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(option.bannerColor.copy(alpha = 0.92f))
                        .padding(vertical = 8.dp, horizontal = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = option.windowTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Botão retangular colorido com badge de ícone à esquerda (estilo da foto)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(8.dp),
            shadowElevation = 3.dp,
            border = BorderStroke(1.5.dp, option.buttonBadgeColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(option.buttonStartColor, option.buttonEndColor)
                        )
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(54.dp)
                        .fillMaxHeight()
                        .background(option.buttonBadgeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = option.badgeIcon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Text(
                    text = option.buttonLabel,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                )
            }
        }
    }
}
