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
fun Step1DistanceScreen(
    viewModel: TripPlannerViewModel,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var distanceInput by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val tripData by viewModel.tripData.collectAsState()

    // Initialize with existing value if available
    LaunchedEffect(Unit) {
        if (tripData.distance > 0) {
            distanceInput = tripData.distance.toString()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.step1_title)) },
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
                    text = "Etapa 1 de 3",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { 0.33f },
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(32.dp))

                NumericInputField(
                    value = distanceInput,
                    onValueChange = {
                        distanceInput = it
                        errorMessage = null
                    },
                    label = stringResource(R.string.step1_label),
                    placeholder = stringResource(R.string.step1_placeholder),
                    errorMessage = errorMessage,
                    imeAction = ImeAction.Done,
                    onImeAction = {
                        validateAndProceed(
                            input = distanceInput,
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
                            input = distanceInput,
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

    val distance = viewModel.validateAndParseInput(input)
    if (distance != null) {
        viewModel.updateDistance(distance)
        onSuccess()
    } else {
        onError("Por favor, insira um valor válido")
    }
}

