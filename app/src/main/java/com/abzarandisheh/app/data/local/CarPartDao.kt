package com.abzarandisheh.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CarPartDao {
    @Query("SELECT * FROM car_parts ORDER BY createdAtEpochMs DESC")
    fun observeAll(): Flow<List<CarPartEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(part: CarPartEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(parts: List<CarPartEntity>)

    @Delete
    suspend fun delete(part: CarPartEntity)

    @Query("DELETE FROM car_parts")
    suspend fun clear()

    @Query("SELECT COUNT(*) FROM car_parts")
    suspend fun count(): Int
}