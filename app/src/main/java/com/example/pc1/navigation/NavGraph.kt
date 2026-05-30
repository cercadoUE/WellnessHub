package com.example.pc1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pc1.ui.screens.ActivityTrackerScreen
import com.example.pc1.ui.screens.CarCatalogScreen
import com.example.pc1.ui.screens.HomeScreen
import com.example.pc1.ui.screens.WaterCalculatorScreen

object Routes {
    const val HOME = "home"
    const val WATER_CALCULATOR = "water_calculator"
    const val ACTIVITY_TRACKER = "activity_tracker"
    const val CAR_CATALOG = "car_catalog"
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToWaterCalculator = {
                    navController.navigate(Routes.WATER_CALCULATOR)
                },
                onNavigateToActivityTracker = {
                    navController.navigate(Routes.ACTIVITY_TRACKER)
                },
                onNavigateToCarCatalog = {
                    navController.navigate(Routes.CAR_CATALOG)
                }
            )
        }
        composable(Routes.WATER_CALCULATOR) {
            WaterCalculatorScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.ACTIVITY_TRACKER) {
            ActivityTrackerScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.CAR_CATALOG) {
            CarCatalogScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
