package com.example.smarthome.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.smarthome.data.local.LightEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LightDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertLight(light: LightEntity)

    @Query("SELECT * FROM lights")
    fun getAllLights(): Flow<List<LightEntity>>

    @Delete
    suspend fun deleteLight(light: LightEntity)

    @Update
    suspend fun updateLight(light: LightEntity)

    @Query("SELECT id, name, isOn FROM lights")
    fun getLightSummaries(): Flow<List<LightSummaryEntity>>


    @Query("SELECT * FROM lights")
    fun getAllLightsFlow(): Flow<List<LightEntity>>




}