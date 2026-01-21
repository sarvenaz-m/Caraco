package com.abzarandisheh.app.domain.repository

import com.abzarandisheh.app.domain.model.CarPart
import kotlinx.coroutines.flow.Flow

interface CarPartRepository {
    fun observeCarParts(): Flow<List<CarPart>>

    suspend fun addCarPart(part: CarPart): Long

    suspend fun deleteCarPart(part: CarPart)

    suspend fun seedIfEmpty()
}