package com.dev.RRDMELO.planejadordeviagens.viewmodel

import androidx.lifecycle.ViewModel
import com.dev.RRDMELO.planejadordeviagens.model.TripData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel for managing trip planning state
 * Follows MVVM architecture pattern
 */
class TripPlannerViewModel : ViewModel() {

    // Private mutable state
    private val _tripData = MutableStateFlow(TripData())

    // Public immutable state
    val tripData: StateFlow<TripData> = _tripData.asStateFlow()

    /**
     * Update the distance value
     */
    fun updateDistance(distance: Double) {
        _tripData.update { currentData ->
            currentData.copy(distance = distance)
        }
    }

    /**
     * Update the consumption value
     */
    fun updateConsumption(consumption: Double) {
        _tripData.update { currentData ->
            currentData.copy(consumption = consumption)
        }
    }

    /**
     * Update the fuel price value
     */
    fun updateFuelPrice(fuelPrice: Double) {
        _tripData.update { currentData ->
            currentData.copy(fuelPrice = fuelPrice)
        }
    }

    /**
     * Reset all trip data to start a new planning
     */
    fun resetTripData() {
        _tripData.value = TripData()
    }

    /**
     * Validate input string and convert to Double
     */
    fun validateAndParseInput(input: String): Double? {
        return try {
            val value = input.replace(",", ".").toDoubleOrNull()
            if (value != null && value > 0) value else null
        } catch (e: Exception) {
            null
        }
    }
}

