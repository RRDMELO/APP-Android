package com.dev.RRDMELO.planejadordeviagens.model

/**
 * Data class representing trip information
 */
data class TripData(
    val distance: Double = 0.0,
    val consumption: Double = 0.0,
    val fuelPrice: Double = 0.0
) {
    /**
     * Calculate the estimated cost of the trip
     * Formula: (Distance ÷ Consumption) × Fuel Price
     */
    fun calculateCost(): Double {
        return if (consumption > 0) {
            (distance / consumption) * fuelPrice
        } else {
            0.0
        }
    }

    /**
     * Validate if all fields have valid values
     */
    fun isValid(): Boolean {
        return distance > 0 && consumption > 0 && fuelPrice > 0
    }
}

