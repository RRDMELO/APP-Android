package com.dev.RRDMELO.planejadordeviagens.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.dev.RRDMELO.planejadordeviagens.R
import com.dev.RRDMELO.planejadordeviagens.ui.components.NumericInputField
import com.dev.RRDMELO.planejadordeviagens.ui.components.PrimaryButton
import com.dev.RRDMELO.planejadordeviagens.ui.components.SecondaryButton
import com.dev.RRDMELO.planejadordeviagens.viewmodel.TripPlannerViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Step3FuelPriceScreen(
    viewModel: TripPlannerViewModel,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var fuelPriceInput by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val tripData by viewModel.tripData.collectAsState()

    LaunchedEffect(Unit) {
        if (tripData.fuelPrice > 0) {
            fuelPriceInput = tripData.fuelPrice.toString()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.step3_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Etapa 3 de 3",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { 1f },
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(32.dp))

                NumericInputField(
                    value = fuelPriceInput,
                    onValueChange = {
                        fuelPriceInput = it
                        errorMessage = null
                    },
                    label = stringResource(R.string.step3_label),
                    placeholder = stringResource(R.string.step3_placeholder),
                    errorMessage = errorMessage,
                    imeAction = ImeAction.Done,
                    onImeAction = {
                        validateAndProceed(
                            input = fuelPriceInput,
                            viewModel = viewModel,
                            onSuccess = onNextClick,
                            onError = { errorMessage = it }
                        )
                    }
                )
            }

            Column {
                PrimaryButton(
                    text = stringResource(R.string.btn_next),
                    onClick = {
                        validateAndProceed(
                            input = fuelPriceInput,
                            viewModel = viewModel,
                            onSuccess = onNextClick,
                            onError = { errorMessage = it }
                        )
                    }
                )

                SecondaryButton(
                    text = stringResource(R.string.btn_back),
                    onClick = onBackClick
                )
            }
        }
    }
}

private fun validateAndProceed(
    input: String,
    viewModel: TripPlannerViewModel,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    if (input.isBlank()) {
        onError("Este campo não pode estar vazio")
        return
    }

    val fuelPrice = viewModel.validateAndParseInput(input)
    if (fuelPrice != null) {
        viewModel.updateFuelPrice(fuelPrice)
        onSuccess()
    } else {
        onError("Por favor, insira um valor válido")
    }
}

