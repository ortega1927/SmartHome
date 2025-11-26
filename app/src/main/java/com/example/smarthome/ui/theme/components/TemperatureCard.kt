package com.example.smarthome.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.*
import com.example.smarthome.R


@Composable
fun TemperatureCard() {
    Card(
        modifier = Modifier
            .size(width = 200.dp, height = 230.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF52C1F8)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_thermometer),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(42.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))

            Text("Temperatura Exterior", color = Color.White, fontSize = 18.sp)
            Text("25°C", color = Color.White, fontSize = 30.sp)
            Text("Soleado", color = Color.White, fontSize = 15.sp)
        }
    }
}

@Composable
fun WeatherCard() {
    Card(
        modifier = Modifier
            .size(width = 160.dp, height = 230.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFD8D8D8)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                painter = painterResource(id = R.drawable.ic_humidity),
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(42.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text("Pronóstico del Tiempo")
            Text("Lluvia ligera", fontWeight = FontWeight.Bold)
            Text("Max: 28°C / Min: 20°C")
        }
    }
}

