package com.popera.app.feature.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.model.Category
import com.popera.app.core.model.CategoryId
import com.popera.app.ui.components.PoperaCard
import com.popera.app.ui.components.PoperaSectionHeader

@Composable
fun CategoriesScreen(
    catalogRepository: CatalogRepository,
    isExpandedScreen: Boolean,
    onCategoryClick: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = catalogRepository.getCategories()
    val columns = if (isExpandedScreen) 2 else 1

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(columns) }) {
            PoperaSectionHeader(
                title = "Categorias",
                subtitle = "Escolha um universo da cultura pop para explorar jogos"
            )
        }

        items(categories, key = { it.id.name }) { category ->
            val accent = Color(category.accentColorHex)
            PoperaCard(
                onClick = if (category.isAvailable) {
                    { onCategoryClick(category) }
                } else {
                    null
                },
                borderColor = accent.copy(alpha = if (category.isAvailable) 0.55f else 0.25f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = accent.copy(alpha = 0.16f)
                    ) {
                        Icon(
                            imageVector = iconForCategory(category.id),
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = category.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = category.subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

private fun iconForCategory(id: CategoryId): ImageVector = when (id) {
    CategoryId.MUSIC -> Icons.Rounded.MusicNote
    CategoryId.MOVIES -> Icons.Rounded.Movie
    CategoryId.SERIES_TV -> Icons.Rounded.Tv
    CategoryId.VIDEOGAMES -> Icons.Rounded.SportsEsports
    CategoryId.FUTURE_EXPANSION -> Icons.Rounded.AddCircleOutline
}
