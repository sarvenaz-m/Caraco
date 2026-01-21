package com.abzarandisheh.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.abzarandisheh.app.AppContainer
import com.abzarandisheh.app.presentation.ui.CarPartsViewModel

class CarPartsViewModelFactory(
    private val container: AppContainer,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CarPartsViewModel::class.java)) {
            return CarPartsViewModel(
                getCarParts = container.getCarParts,
                addCarPart = container.addCarPart,
                deleteCarPart = container.deleteCarPart,
                seedCarParts = container.seedCarParts,
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}