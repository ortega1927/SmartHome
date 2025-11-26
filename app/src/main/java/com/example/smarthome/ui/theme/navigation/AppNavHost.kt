package com.example.smarthome.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smarthome.ui.theme.AddLight.AddLightScreen
import com.example.smarthome.ui.theme.light.LightViewModel
import com.example.smarthome.ui.theme.screens.home.HomeScreen
import androidx.navigation.compose.rememberNavController


@Composable
fun AppNavHost(
    navController: NavHostController,
    lightViewModel: LightViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") { HomeScreen(navController = navController,
            lightViewModel = lightViewModel) }
        composable("add_light") {
            AddLightScreen(
                navController =navController,
                //lightViewModel = lightViewModel,
                onSaveClick = { lightName ->
                    lightViewModel.addLight(
                        name = lightName,
                        isOn = false,
                        timeOn = 0L
                    )
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                },
                lightViewModel = lightViewModel
            )
        }

    }
}
