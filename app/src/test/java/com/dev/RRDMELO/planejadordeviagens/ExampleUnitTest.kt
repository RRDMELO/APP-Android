package com.dev.RRDMELO.planejadordeviagens

import com.dev.RRDMELO.planejadordeviagens.model.TripData
import com.dev.RRDMELO.planejadordeviagens.viewmodel.TripPlannerViewModel
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test


class TripPlannerUnitTest {

    private lateinit var viewModel: TripPlannerViewModel

    @Before
    fun setup() {
        viewModel = TripPlannerViewModel()
    }

    // TripData Tests
    @Test
    fun tripData_calculateCost_withValidValues_returnsCorrectCost() {
        // Given
        val tripData = TripData(
            distance = 500.0,
            consumption = 10.0,
            fuelPrice = 6.5
        )

        // When
        val result = tripData.calculateCost()

        // Then
        assertEquals(325.0, result, 0.01)
    }

    @Test
    fun tripData_calculateCost_withDifferentValues_returnsCorrectCost() {
        // Given
        val tripData = TripData(
            distance = 300.0,
            consumption = 12.0,
            fuelPrice = 5.5
        )

        // When
        val result = tripData.calculateCost()

        // Then
        assertEquals(137.5, result, 0.01)
    }

    @Test
    fun tripData_calculateCost_withZeroConsumption_returnsZero() {
        // Given
        val tripData = TripData(
            distance = 500.0,
            consumption = 0.0,
            fuelPrice = 6.5
        )

        // When
        val result = tripData.calculateCost()

        // Then
        assertEquals(0.0, result, 0.01)
    }

    @Test
    fun tripData_isValid_withAllPositiveValues_returnsTrue() {
        // Given
        val tripData = TripData(
            distance = 100.0,
            consumption = 10.0,
            fuelPrice = 5.0
        )

        // When
        val result = tripData.isValid()

        // Then
        assertTrue(result)
    }

    @Test
    fun tripData_isValid_withZeroDistance_returnsFalse() {
        // Given
        val tripData = TripData(
            distance = 0.0,
            consumption = 10.0,
            fuelPrice = 5.0
        )

        // When
        val result = tripData.isValid()

        // Then
        assertFalse(result)
    }

    @Test
    fun tripData_isValid_withNegativeConsumption_returnsFalse() {
        // Given
        val tripData = TripData(
            distance = 100.0,
            consumption = -10.0,
            fuelPrice = 5.0
        )

        // When
        val result = tripData.isValid()

        // Then
        assertFalse(result)
    }

    // ViewModel Tests
    @Test
    fun viewModel_validateAndParseInput_withValidNumber_returnsDouble() {
        // When
        val result = viewModel.validateAndParseInput("123.45")

        // Then
        assertNotNull(result)
        assertEquals(123.45, result!!, 0.01)
    }

    @Test
    fun viewModel_validateAndParseInput_withComma_returnsDouble() {
        // When
        val result = viewModel.validateAndParseInput("123,45")

        // Then
        assertNotNull(result)
        assertEquals(123.45, result!!, 0.01)
    }

    @Test
    fun viewModel_validateAndParseInput_withZero_returnsNull() {
        // When
        val result = viewModel.validateAndParseInput("0")

        // Then
        assertNull(result)
    }

    @Test
    fun viewModel_validateAndParseInput_withNegativeNumber_returnsNull() {
        // When
        val result = viewModel.validateAndParseInput("-50")

        // Then
        assertNull(result)
    }

    @Test
    fun viewModel_validateAndParseInput_withInvalidText_returnsNull() {
        // When
        val result = viewModel.validateAndParseInput("abc")

        // Then
        assertNull(result)
    }

    @Test
    fun viewModel_validateAndParseInput_withEmptyString_returnsNull() {
        // When
        val result = viewModel.validateAndParseInput("")

        // Then
        assertNull(result)
    }

    @Test
    fun viewModel_updateDistance_updatesStateCorrectly() {
        // Given
        val newDistance = 250.0

        // When
        viewModel.updateDistance(newDistance)

        // Then
        assertEquals(newDistance, viewModel.tripData.value.distance, 0.01)
    }

    @Test
    fun viewModel_updateConsumption_updatesStateCorrectly() {
        // Given
        val newConsumption = 11.5

        // When
        viewModel.updateConsumption(newConsumption)

        // Then
        assertEquals(newConsumption, viewModel.tripData.value.consumption, 0.01)
    }

    @Test
    fun viewModel_updateFuelPrice_updatesStateCorrectly() {
        // Given
        val newFuelPrice = 7.0

        // When
        viewModel.updateFuelPrice(newFuelPrice)

        // Then
        assertEquals(newFuelPrice, viewModel.tripData.value.fuelPrice, 0.01)
    }

    @Test
    fun viewModel_resetTripData_resetsAllValuesToZero() {
        // Given - Set some values
        viewModel.updateDistance(500.0)
        viewModel.updateConsumption(10.0)
        viewModel.updateFuelPrice(6.5)

        // When
        viewModel.resetTripData()

        // Then
        val tripData = viewModel.tripData.value
        assertEquals(0.0, tripData.distance, 0.01)
        assertEquals(0.0, tripData.consumption, 0.01)
        assertEquals(0.0, tripData.fuelPrice, 0.01)
    }

    @Test
    fun tripData_calculateCost_realWorldScenario1() {
        // Given - Trip from São Paulo to Rio de Janeiro
        val tripData = TripData(
            distance = 430.0,  // km
            consumption = 14.0, // km/L
            fuelPrice = 6.20    // R$/L
        )

        // When
        val result = tripData.calculateCost()

        // Then - Expected: (430 / 14) * 6.20 = 190.43
        assertEquals(190.43, result, 0.01)
    }

    @Test
    fun tripData_calculateCost_realWorldScenario2() {
        // Given - Short city trip
        val tripData = TripData(
            distance = 50.0,   // km
            consumption = 8.0,  // km/L (city consumption)
            fuelPrice = 5.80    // R$/L
        )

        // When
        val result = tripData.calculateCost()

        // Then - Expected: (50 / 8) * 5.80 = 36.25
        assertEquals(36.25, result, 0.01)
    }
}