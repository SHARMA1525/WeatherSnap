package com.weathersnap.ui.weather

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.weathersnap.ui.components.ErrorState
import com.weathersnap.ui.components.LoadingState
import com.weathersnap.ui.components.WeatherCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    onCreateReport: () -> Unit,
    onViewReports: () -> Unit,
    viewModel: WeatherViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("WeatherSnap") },
                actions = {
                    IconButton(onClick = onViewReports) {
                        Icon(Icons.Default.History, contentDescription = "View Reports")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search city...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                shape = MaterialTheme.shapes.medium
            )

            Box(modifier = Modifier.fillMaxWidth()) {
                if (uiState.suggestions.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        LazyColumn(modifier = Modifier.heightIn(max = 200.dp)) {
                            items(uiState.suggestions) { city ->
                                ListItem(
                                    headlineContent = { Text(city.name) },
                                    supportingContent = { Text("${city.state ?: ""}, ${city.country ?: ""}") },
                                    modifier = Modifier.clickable { viewModel.selectCity(city) }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            when {
                uiState.isLoading -> LoadingState(modifier = Modifier.weight(1f))
                uiState.error != null -> ErrorState(
                    message = uiState.error!!,
                    onRetry = { uiState.selectedCity?.let { viewModel.getWeather(it) } },
                    modifier = Modifier.weight(1f)
                )
                uiState.weather != null -> {
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        WeatherCard(
                            cityName = uiState.selectedCity?.name ?: "Unknown",
                            weather = uiState.weather!!
                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(
                            onClick = onCreateReport,
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text("Create Weather Report")
                        }
                    }
                }
                else -> {
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Search for a city to see the weather",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}
