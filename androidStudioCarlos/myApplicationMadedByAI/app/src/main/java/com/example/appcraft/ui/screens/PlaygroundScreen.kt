package com.example.appcraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.appcraft.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaygroundScreen(viewModel: AppViewModel) {
    val config by viewModel.playgroundConfig.collectAsState()

    val colors = listOf(
        Color(0xFF007AFF),
        Color(0xFFFF3B30),
        Color(0xFF34C759),
        Color(0xFFFF9500),
        Color(0xFFAF52DE)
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
                text = "Playground",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Live Jetpack Compose UI Sandbox",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(0.dp)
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
                        .clip(RoundedCornerShape(config.cornerRadiusDp.dp))
                        .background(selectedCardColor)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = config.titleText.ifEmpty { "Apple Style UI" },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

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
                    text = "CUSTOMIZATION CONTROLS",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                OutlinedTextField(
                    value = config.titleText,
                    onValueChange = { newVal ->
                        viewModel.updatePlayground { it.copy(titleText = newVal) }
                    },
                    label = { Text("Label Text") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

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

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Tint Color", style = MaterialTheme.typography.bodyMedium)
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
                                        viewModel.updatePlayground { it.copy(backgroundColorIndex = index) }
                                        viewModel.addXp(5)
                                    },
                                color = color,
                                tonalElevation = if (config.backgroundColorIndex == index) 4.dp else 0.dp
                            ) {}
                        }
                    }
                }
            }
        }
    }
}
