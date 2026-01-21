package com.abzarandisheh.app.domain.usecase

import com.abzarandisheh.app.domain.repository.CarPartRepository

class SeedCarPartsUseCase(
    private val repository: CarPartRepository,
) {
    suspend operator fun invoke() = repository.seedIfEmpty()
}