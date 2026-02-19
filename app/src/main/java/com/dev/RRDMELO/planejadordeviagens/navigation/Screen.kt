package com.dev.RRDMELO.planejadordeviagens.navigation

/**
 * Navigation routes for the app
 * Using sealed class for type-safe navigation
 */
sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Step1Distance : Screen("step1_distance")
    data object Step2Consumption : Screen("step2_consumption")
    data object Step3FuelPrice : Screen("step3_fuel_price")
    data object Result : Screen("result")
}

