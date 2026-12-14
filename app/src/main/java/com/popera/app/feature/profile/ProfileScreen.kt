package com.popera.app.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.popera.app.core.data.CatalogRepository
import com.popera.app.ui.components.PoperaCard
import com.popera.app.ui.components.PoperaSectionHeader

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    catalogRepository: CatalogRepository,
    modifier: Modifier = Modifier
) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    var nameInput by remember(prefs.playerName) { mutableStateOf(prefs.playerName) }
    val categories = catalogRepository.getAvailableCategories()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            PoperaSectionHeader(
                title = "Perfil e configurações",
                subtitle = "Preferências salvas localmente no dispositivo"
            )
        }

        item {
            PoperaCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Jogador",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Nome do jogador") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { viewModel.updatePlayerName(nameInput) },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Salvar nome")
                }
            }
        }

        item {
            PoperaCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Categoria favorita",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { category ->
                        FilterChip(
                            selected = prefs.favoriteCategoryId == category.id,
                            onClick = { viewModel.updateFavoriteCategory(category.id) },
                            label = { Text(category.name) }
                        )
                    }
                }
            }
        }

        item {
            PoperaCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Configurações do aplicativo",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))

                PreferenceToggleRow(
                    title = "Tema escuro",
                    subtitle = "Visual noturno ideal para partidas em grupo",
                    checked = prefs.preferDarkTheme,
                    onCheckedChange = viewModel::updateDarkTheme
                )
                PreferenceToggleRow(
                    title = "Efeitos sonoros",
                    subtitle = "Preparado para futuros sons de rodada",
                    checked = prefs.soundEffectsEnabled,
                    onCheckedChange = viewModel::updateSoundEffects
                )
                PreferenceToggleRow(
                    title = "Retorno tátil",
                    subtitle = "Vibração leve em ações importantes",
                    checked = prefs.hapticFeedbackEnabled,
                    onCheckedChange = viewModel::updateHapticFeedback
                )
            }
        }

        item {
            PoperaCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Espaço para futuras funcionalidades",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Área reservada para histórico de partidas locais, avatares personalizados e pacotes temáticos.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun PreferenceToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
