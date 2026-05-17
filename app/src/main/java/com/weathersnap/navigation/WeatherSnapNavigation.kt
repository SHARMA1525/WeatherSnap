package com.weathersnap.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.weathersnap.ui.weather.WeatherScreen
import com.weathersnap.ui.report.CreateReportScreen
import com.weathersnap.ui.camera.CameraScreen
import com.weathersnap.ui.savedreports.SavedReportsScreen

sealed class Screen(val route: String) {
    object Weather : Screen("weather")
    object CreateReport : Screen("create_report")
    object Camera : Screen("camera")
    object SavedReports : Screen("saved_reports")
}

@Composable
fun WeatherSnapNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Weather.route) {
        composable(Screen.Weather.route) {
            WeatherScreen(
                onCreateReport = { navController.navigate(Screen.CreateReport.route) },
                onViewReports = { navController.navigate(Screen.SavedReports.route) }
            )
        }
        composable(Screen.CreateReport.route) {
            CreateReportScreen(
                onCaptureImage = { navController.navigate(Screen.Camera.route) },
                onBack = { navController.popBackStack() },
                onSaved = { navController.navigate(Screen.SavedReports.route) {
                    popUpTo(Screen.Weather.route)
                } },
                navController = navController
            )
        }
        composable(Screen.Camera.route) {
            CameraScreen(
                onImageCaptured = { path ->
                    navController.previousBackStackEntry?.savedStateHandle?.set("captured_image_path", path)
                    navController.popBackStack()
                },
                onClose = { navController.popBackStack() }
            )
        }
        composable(Screen.SavedReports.route) {
            SavedReportsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
