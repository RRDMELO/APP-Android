package com.dev.RRDMELO.planejadordeviagens.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dev.RRDMELO.planejadordeviagens.ui.screens.ResultScreen
import com.dev.RRDMELO.planejadordeviagens.ui.screens.Step1DistanceScreen
import com.dev.RRDMELO.planejadordeviagens.ui.screens.Step2ConsumptionScreen
import com.dev.RRDMELO.planejadordeviagens.ui.screens.Step3FuelPriceScreen
import com.dev.RRDMELO.planejadordeviagens.ui.screens.WelcomeScreen
import com.dev.RRDMELO.planejadordeviagens.viewmodel.TripPlannerViewModel

/**
 * Navigation graph for the travel planner app
 */
@Composable
fun TripPlannerNavGraph(
    navController: NavHostController,
    viewModel: TripPlannerViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onStartClick = {
                    navController.navigate(Screen.Step1Distance.route)
                }
            )
        }

        composable(Screen.Step1Distance.route) {
            Step1DistanceScreen(
                viewModel = viewModel,
                onNextClick = {
                    navController.navigate(Screen.Step2Consumption.route)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Step2Consumption.route) {
            Step2ConsumptionScreen(
                viewModel = viewModel,
                onNextClick = {
                    navController.navigate(Screen.Step3FuelPrice.route)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Step3FuelPrice.route) {
            Step3FuelPriceScreen(
                viewModel = viewModel,
                onNextClick = {
                    navController.navigate(Screen.Result.route)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Result.route) {
            ResultScreen(
                viewModel = viewModel,
                onPlanAnotherClick = {
                    viewModel.resetTripData()
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Welcome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

