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
fun Step2ConsumptionScreen(
    viewModel: TripPlannerViewModel,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var consumptionInput by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val tripData by viewModel.tripData.collectAsState()

    //Inicialize com o valor existente, se disponível

    LaunchedEffect(Unit) {
        if (tripData.consumption > 0) {
            consumptionInput = tripData.consumption.toString()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.step2_title)) },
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
                    text = "Etapa 2 de 3",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { 0.66f },
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(32.dp))

                NumericInputField(
                    value = consumptionInput,
                    onValueChange = {
                        consumptionInput = it
                        errorMessage = null
                    },
                    label = stringResource(R.string.step2_label),
                    placeholder = stringResource(R.string.step2_placeholder),
                    errorMessage = errorMessage,
                    imeAction = ImeAction.Done,
                    onImeAction = {
                        validateAndProceed(
                            input = consumptionInput,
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
                            input = consumptionInput,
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

    val consumption = viewModel.validateAndParseInput(input)
    if (consumption != null) {
        viewModel.updateConsumption(consumption)
        onSuccess()
    } else {
        onError("Por favor, insira um valor válido")
    }
}

