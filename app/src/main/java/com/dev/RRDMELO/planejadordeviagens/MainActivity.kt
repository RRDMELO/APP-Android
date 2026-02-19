package com.dev.RRDMELO.planejadordeviagens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.dev.RRDMELO.planejadordeviagens.navigation.TripPlannerNavGraph
import com.dev.RRDMELO.planejadordeviagens.ui.theme.PlanejadorDeViagensTheme
import com.dev.RRDMELO.planejadordeviagens.viewmodel.TripPlannerViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlanejadorDeViagensTheme {
                val navController = rememberNavController()
                val viewModel: TripPlannerViewModel = viewModel()

                TripPlannerNavGraph(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}