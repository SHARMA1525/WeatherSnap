package com.weathersnap.ui.report

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.weathersnap.ui.components.WeatherCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateReportScreen(
    onCaptureImage: () -> Unit,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    navController: NavController, // Added NavController to access savedStateHandle
    viewModel: ReportViewModel = hiltViewModel()
) {
    val capturedPath by viewModel.capturedImagePath.collectAsState()
    var notes by remember { mutableStateOf("") }
    
    // Check for captured image from navigation result
    val navPath = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.get<String>("captured_image_path")
    
    LaunchedEffect(navPath) {
        navPath?.let { viewModel.setCapturedImage(it) }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Report") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val city = viewModel.currentCity
            val weather = viewModel.currentWeather

            if (city != null && weather != null) {
                WeatherCard(cityName = city.name, weather = weather)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                if (capturedPath != null) {
                    AsyncImage(
                        model = capturedPath,
                        contentDescription = "Captured Photo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.CameraAlt,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No photo captured", color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onCaptureImage,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (capturedPath == null) "Capture Photo" else "Retake Photo")
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Add notes...") },
                minLines = 3,
                shape = MaterialTheme.shapes.medium
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (city != null && weather != null && capturedPath != null) {
                        viewModel.saveReport(city.name, weather, notes, capturedPath!!, onSaved)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = capturedPath != null && city != null,
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Save Report")
            }
        }
    }
}
