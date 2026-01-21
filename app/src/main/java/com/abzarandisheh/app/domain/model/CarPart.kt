package com.abzarandisheh.app.domain.model

data class CarPart(
    val id: Long,
    val name: String,
    val brand: String,
    val category: String,
    val priceToman: Long,
    val note: String?,
    val createdAtEpochMs: Long,
)