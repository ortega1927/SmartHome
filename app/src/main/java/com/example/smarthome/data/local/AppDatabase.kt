package com.example.smarthome.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.smarthome.data.local.LightDao
import com.example.smarthome.data.local.LightEntity

@Database(
    entities = [LightEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun lightDao(): LightDao
}