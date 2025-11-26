package com.example.smarthome.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lights")
data class LightSummaryEntity(
    @PrimaryKey val id: String,
    val name: String,
    val isOn: Boolean
)
