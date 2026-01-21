package com.abzarandisheh.app

import android.content.Context
import com.abzarandisheh.app.data.local.AppDatabase
import com.abzarandisheh.app.data.repository.CarPartRepositoryImpl
import com.abzarandisheh.app.domain.repository.CarPartRepository
import com.abzarandisheh.app.domain.usecase.AddCarPartUseCase
import com.abzarandisheh.app.domain.usecase.DeleteCarPartUseCase
import com.abzarandisheh.app.domain.usecase.GetCarPartsUseCase
import com.abzarandisheh.app.domain.usecase.SeedCarPartsUseCase

class AppContainer(context: Context) {
    private val db: AppDatabase = AppDatabase.getInstance(context)

    val repository: CarPartRepository = CarPartRepositoryImpl(db.carPartDao())

    val getCarParts = GetCarPartsUseCase(repository)
    val addCarPart = AddCarPartUseCase(repository)
    val deleteCarPart = DeleteCarPartUseCase(repository)
    val seedCarParts = SeedCarPartsUseCase(repository)
}