package com.example.appcraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appcraft.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaygroundScreen(viewModel: AppViewModel) {
    val config by viewModel.playgroundConfig.collectAsState()

    val colors = listOf(
        Color(0xFF1976D2),
        Color(0xFFE91E63),
        Color(0xFF00897B),
        Color(0xFFFF9800),
        Color(0xFF673AB7)
    )

    val selectedCardColor = colors[config.backgroundColorIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column {
            Text(
                text = "Live Compose Playground 🎨",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Customize UI properties and preview them instantly in real time",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Live Preview Box
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .padding(config.paddingDp.dp)
                        .then(
                            if (config.showShadow) {
                                Modifier.shadow(8.dp, RoundedCornerShape(config.cornerRadiusDp.dp))
                            } else {
                                Modifier
                            }
                        )
                        .clip(RoundedCornerShape(config.cornerRadiusDp.dp))
                        .background(selectedCardColor)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = config.titleText.ifEmpty { "Hello Compose" },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        // Controls Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Customization Controls",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Title Text Field
                OutlinedTextField(
                    value = config.titleText,
                    onValueChange = { newText ->
                        viewModel.updatePlayground { it.copy(titleText = newText) }
                    },
                    label = { Text("Card Label") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                // Padding Slider
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Padding", style = MaterialTheme.typography.bodyMedium)
                        Text("${config.paddingDp} dp", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    }
                    Slider(
                        value = config.paddingDp.toFloat(),
                        onValueChange = { newVal ->
                            viewModel.updatePlayground { it.copy(paddingDp = newVal.toInt()) }
                        },
                        valueRange = 0f..40f,
                        steps = 8
                    )
                }

                // Corner Radius Slider
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Corner Radius", style = MaterialTheme.typography.bodyMedium)
                        Text("${config.cornerRadiusDp} dp", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    }
                    Slider(
                        value = config.cornerRadiusDp.toFloat(),
                        onValueChange = { newVal ->
                            viewModel.updatePlayground { it.copy(cornerRadiusDp = newVal.toInt()) }
                        },
                        valueRange = 0f..32f,
                        steps = 8
                    )
                }

                // Color Picker Row
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Accent Color", style = MaterialTheme.typography.bodyMedium)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        colors.forEachIndexed { index, color ->
                            Surface(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .clickable {
                                        viewModel.updatePlayground { it.copy(backgroundColorIndex = index) },
                                        viewModel.addXp(5)
                                    },
                                color = color,
                                tonalElevation = if (config.backgroundColorIndex == index) 8.dp else 0.dp
                            ) {}
                        }
                    }
                }
            }
        }
    }
}
