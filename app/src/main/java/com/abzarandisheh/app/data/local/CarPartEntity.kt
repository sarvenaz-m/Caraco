package com.abzarandisheh.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "car_parts")
data class CarPartEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val brand: String,
    val category: String,
    val priceToman: Long,
    val note: String? = null,
    val createdAtEpochMs: Long = System.currentTimeMillis(),
)