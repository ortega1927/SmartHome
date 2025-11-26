package com.example.smarthome.data.local

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import java.sql.Timestamp

@Entity(tableName = "lights")
data class LightEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,


    val name: String,
    val color: String = "#FFC107",
    val isOn: Boolean = false,
    val timeOn: Long = 0L,
    val turnedOnTimestamp: Long? = null,
    val runtimeTick: Long = 0L
    // Para calcular el tiempo encendido
    //val turnedOnTimestamp: Long? = null
)//{
    //@Transient
    //var runtimeTick: Long = 0L
//}

/*
 val name: String,
    val color: String = "#FFC107",
    val isOn: Boolean = false,
    val timeOn: Long = 0L,
    val turnedOnTimestamp: Long? = null,
    val runtimeTick: Long = 0L
 */
