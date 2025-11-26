package com.example.smarthome.data

import com.example.smarthome.data.local.LightDao
import com.example.smarthome.data.local.LightEntity
import com.example.smarthome.data.local.LightSummaryEntity
import kotlinx.coroutines.flow.Flow

class LightRepository(private val lightDao: LightDao) {

    suspend fun insertLight(light: LightEntity) {
        lightDao.insertLight(light)
    }

    fun getAllLightsFlow(): Flow<List<LightEntity>> {
        return lightDao.getAllLightsFlow()
    }

    suspend fun deleteLight(light: LightEntity) {
        lightDao.deleteLight(light)
    }

    suspend fun updateLight(light: LightEntity) {
        lightDao.updateLight(light)
    }

    fun getLightSummaries(): Flow<List<LightSummaryEntity>> =
        lightDao.getLightSummaries()


}
