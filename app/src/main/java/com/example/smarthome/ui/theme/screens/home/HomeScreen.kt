package com.example.smarthome.ui.theme.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.smarthome.ui.theme.components.AddLightButton
import com.example.smarthome.ui.theme.components.LightsGrid
import com.example.smarthome.ui.theme.components.TemperatureCard
import com.example.smarthome.ui.theme.components.WeatherCard
import com.example.smarthome.ui.theme.light.LightViewModel

@Composable
fun HomeScreen(navController: NavController,
               lightViewModel: LightViewModel) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TemperatureCard()
            WeatherCard()
        }

        Spacer(modifier = Modifier.height(24.dp))

        AddLightButton (
            onClick = {
                navController.navigate("add_light")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        val lights by lightViewModel.lights.collectAsState()

        LightsGrid(lightList = lights,
            onToggle = { light -> lightViewModel.toggleLight(light) },
            onDelete = { light -> lightViewModel.deleteLight(light)})
    }
}
