package com.abzarandisheh.app.domain.usecase

import com.abzarandisheh.app.domain.model.CarPart
import com.abzarandisheh.app.domain.repository.CarPartRepository

class AddCarPartUseCase(
    private val repository: CarPartRepository,
) {
    suspend operator fun invoke(part: CarPart): Long = repository.addCarPart(part)
}