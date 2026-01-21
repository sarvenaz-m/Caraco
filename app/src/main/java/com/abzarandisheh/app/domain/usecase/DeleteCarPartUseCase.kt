package com.abzarandisheh.app.domain.usecase

import com.abzarandisheh.app.domain.model.CarPart
import com.abzarandisheh.app.domain.repository.CarPartRepository

class DeleteCarPartUseCase(
    private val repository: CarPartRepository,
) {
    suspend operator fun invoke(part: CarPart) = repository.deleteCarPart(part)
}