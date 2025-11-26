package com.example.smarthome

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.smarthome.data.LightRepository
import com.example.smarthome.data.local.DatabaseInstance

import com.example.smarthome.ui.theme.light.LightViewModel
import com.example.smarthome.ui.theme.light.LightViewModelFactory
import com.example.smarthome.ui.theme.navigation.AppNavHost


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
 //       enableEdgeToEdge()
        setContent {
            val context = this

            val database = DatabaseInstance.getDatabase(context)

            val repository = LightRepository(database.lightDao())

            val factory = LightViewModelFactory(repository)

            val lightViewModel: LightViewModel =
                viewModel(factory = factory)




            val navController = rememberNavController()
            AppNavHost(navController = navController,
                lightViewModel = lightViewModel)
       //     SmartHomeTheme {}
        }
    }
}
