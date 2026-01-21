package com.abzarandisheh.app.data.repository

import com.abzarandisheh.app.data.local.CarPartDao
import com.abzarandisheh.app.data.local.CarPartEntity
import com.abzarandisheh.app.domain.model.CarPart
import com.abzarandisheh.app.domain.repository.CarPartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CarPartRepositoryImpl(
    private val dao: CarPartDao,
) : CarPartRepository {

    override fun observeCarParts(): Flow<List<CarPart>> {
        return dao.observeAll().map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun addCarPart(part: CarPart): Long {
        return dao.insert(part.toEntity())
    }

    override suspend fun deleteCarPart(part: CarPart) {
        dao.delete(part.toEntity())
    }

    override suspend fun seedIfEmpty() {
        if (dao.count() == 0) {
            dao.insertAll(
                listOf(
                    CarPartEntity(
                        name = "Engine Oil 5W-30 (4L)",
                        brand = "Liqui Moly",
                        category = "Fluids",
                        priceToman = 2_400_000,
                        note = "Synthetic, API SP",
                    ),
                    CarPartEntity(
                        name = "Wiper Blades (Pair)",
                        brand = "Valeo",
                        category = "Exterior",
                        priceToman = 790_000,
                        note = "24\" + 18\"",
                    ),
                )
            )
        }
    }

    private fun CarPartEntity.toDomain(): CarPart = CarPart(
        id = id,
        name = name,
        brand = brand,
        category = category,
        priceToman = priceToman,
        note = note,
        createdAtEpochMs = createdAtEpochMs,
    )

    private fun CarPart.toEntity(): CarPartEntity = CarPartEntity(
        id = id,
        name = name,
        brand = brand,
        category = category,
        priceToman = priceToman,
        note = note,
        createdAtEpochMs = createdAtEpochMs,
    )
}