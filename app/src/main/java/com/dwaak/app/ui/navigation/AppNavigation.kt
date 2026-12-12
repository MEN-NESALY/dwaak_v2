package com.dwaak.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dwaak.app.ui.screens.drugdetail.DrugDetailScreen
import com.dwaak.app.ui.screens.home.HomeScreen
import com.dwaak.app.ui.screens.onboarding.OnboardingScreen
import com.dwaak.app.ui.screens.prescriptions.AddPrescriptionScreen
import com.dwaak.app.ui.screens.prescriptions.CapturePrescriptionScreen
import com.dwaak.app.ui.screens.prescriptions.PrescriptionsScreen
import com.dwaak.app.ui.screens.scanner.ScannerScreen

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Scanner : Screen("scanner")
    object DrugDetail : Screen("drug/{barcode}") {
        fun createRoute(barcode: String) = "drug/$barcode"
    }
    object Prescriptions : Screen("prescriptions")
    object AddPrescription : Screen("add_prescription")
    object CapturePrescription : Screen("capture_prescription")
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onComplete = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onDrugClick = { barcode ->
                    navController.navigate(Screen.DrugDetail.createRoute(barcode))
                },
                onScanClick = {
                    navController.navigate(Screen.Scanner.route)
                },
                onPrescriptionsClick = {
                    navController.navigate(Screen.Prescriptions.route)
                }
            )
        }

        composable(Screen.Scanner.route) {
            ScannerScreen(
                onBarcodeScanned = { barcode ->
                    navController.popBackStack()
                    navController.navigate(Screen.DrugDetail.createRoute(barcode))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.DrugDetail.route) {
            DrugDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Prescriptions.route) {
            PrescriptionsScreen(
                onAddClick = {
                    navController.navigate(Screen.AddPrescription.route)
                },
                onPrescriptionClick = { _ -> },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.AddPrescription.route) {
            AddPrescriptionScreen(
                onCaptureClick = {
                    navController.navigate(Screen.CapturePrescription.route)
                },
                onSaveComplete = {
                    navController.popBackStack()
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.CapturePrescription.route) {
            CapturePrescriptionScreen(
                onCaptured = { path ->
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("captured_image", path)
                    navController.popBackStack()
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
