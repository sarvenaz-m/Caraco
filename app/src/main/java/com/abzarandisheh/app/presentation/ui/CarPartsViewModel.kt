package com.abzarandisheh.app.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abzarandisheh.app.domain.model.CarPart
import com.abzarandisheh.app.domain.usecase.AddCarPartUseCase
import com.abzarandisheh.app.domain.usecase.DeleteCarPartUseCase
import com.abzarandisheh.app.domain.usecase.GetCarPartsUseCase
import com.abzarandisheh.app.domain.usecase.SeedCarPartsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CarPartsUiState(
    val query: String = "",
    val parts: List<CarPart> = emptyList(),
) {
    val filtered: List<CarPart> = if (query.isBlank()) {
        parts
    } else {
        val q = query.trim().lowercase()
        parts.filter {
            it.name.lowercase().contains(q) ||
                it.brand.lowercase().contains(q) ||
                it.category.lowercase().contains(q)
        }
    }
}

class CarPartsViewModel(
    getCarParts: GetCarPartsUseCase,
    private val addCarPart: AddCarPartUseCase,
    private val deleteCarPart: DeleteCarPartUseCase,
    private val seedCarParts: SeedCarPartsUseCase,
) : ViewModel() {

    private val queryFlow = MutableStateFlow("")

    private val partsFlow = getCarParts()

    val uiState: StateFlow<CarPartsUiState> =
        combine(queryFlow, partsFlow) { query, parts ->
            CarPartsUiState(query = query, parts = parts)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CarPartsUiState())

    init {
        viewModelScope.launch(Dispatchers.IO) {
            seedCarParts()
        }
    }

    fun onQueryChange(value: String) {
        queryFlow.value = value
    }

    fun addPart(
        name: String,
        brand: String,
        category: String,
        priceToman: Long,
        note: String?,
    ) {
        val part = CarPart(
            id = 0,
            name = name.trim(),
            brand = brand.trim(),
            category = category.trim(),
            priceToman = priceToman,
            note = note?.trim()?.takeIf { it.isNotBlank() },
            createdAtEpochMs = System.currentTimeMillis(),
        )
        viewModelScope.launch(Dispatchers.IO) {
            addCarPart(part)
        }
    }

    fun deletePart(part: CarPart) {
        viewModelScope.launch(Dispatchers.IO) {
            deleteCarPart(part)
        }
    }
}