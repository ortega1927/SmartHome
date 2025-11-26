package com.example.smarthome.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.smarthome.R
import com.example.smarthome.data.local.LightEntity
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.layout.Arrangement as ArrangementRow
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.room.Delete
import kotlinx.coroutines.delay



@Composable
fun LightsGrid(lightList: List<LightEntity>,
               onToggle: (LightEntity) -> Unit,
               onDelete: (LightEntity) -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxHeight(),
        contentPadding = PaddingValues(4.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        items(lightList) { light ->
            LightItem(
                light = light,
                onToggle = onToggle,
                onDelete = onDelete
            )
        }
    }
}

@Composable
fun LightItem(
    light: LightEntity,
    onToggle: (LightEntity) -> Unit,
    onDelete: (LightEntity) -> Unit

) {

    // Estado que se actualiza cada segundo para forzar recomposición
    val now = remember { mutableStateOf(System.currentTimeMillis()) }

    // Este LaunchedEffect corre mientras la luz esté encendida
    LaunchedEffect(light.id, light.isOn) {
        while (light.isOn) {
            delay(1000)
            now.value = System.currentTimeMillis()
        }
    }

    val color = if (light.isOn) Color(0xFFFFD54F) else Color(0xFF9E9E9E)

    Card(
        modifier = Modifier.height(120.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    painter = painterResource(id = R.drawable.lightbulb),
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(36.dp)
                )

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Icon(
                        painter = painterResource(id = R.drawable.basurero),
                        contentDescription = "Eliminar luz",
                        tint = Color.Gray,
                        modifier = Modifier
                            .size(30.dp)
                            .padding(end = 8.dp)
                            .clickable { onDelete(light) }
                    )
                    Switch(
                        checked = light.isOn,
                        onCheckedChange = { onToggle(light) },
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White)
                    )

                }

            }

            Spacer(modifier = Modifier.height(8.dp))

            // Nombre de la luz
            Text(text = light.name)

            // Cálculo del tiempo que se mostrará en pantalla
            val displayMillis = if (light.isOn) {
                val since = light.turnedOnTimestamp?.let { now.value - it } ?: 0L
                light.timeOn + since
            } else {
                light.timeOn
            }

            // Texto del tiempo formateado
            Text(text = formatMillis(displayMillis))
        }
    }
}


private fun formatMillis(ms: Long): String {
    var seconds = ms / 1000
    val hours = seconds / 3600
    seconds %= 3600
    val minutes = seconds / 60
    seconds %= 60

    return if (hours > 0) {
        String.format("%02d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format("%02d:%02d", minutes, seconds)
    }
}
