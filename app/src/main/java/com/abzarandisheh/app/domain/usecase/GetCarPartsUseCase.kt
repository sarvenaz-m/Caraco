package com.abzarandisheh.app.domain.usecase

import com.abzarandisheh.app.domain.repository.CarPartRepository

class GetCarPartsUseCase(
    private val repository: CarPartRepository,
) {
    operator fun invoke() = repository.observeCarParts()
}