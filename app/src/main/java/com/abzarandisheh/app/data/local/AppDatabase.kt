package com.abzarandisheh.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [CarPartEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun carPartDao(): CarPartDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "car_catalog.db",
                )
                    .addCallback(SeedCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    /**
     * Sample Data.
     */
    private class SeedCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)

            CoroutineScope(Dispatchers.IO).launch {
                INSTANCE?.carPartDao()?.insertAll(
                    listOf(
                        CarPartEntity(
                            name = "Oil Filter",
                            brand = "MANN-FILTER",
                            category = "Maintenance",
                            priceToman = 450_000,
                            note = "Suitable for many 4-cylinder engines",
                        ),
                        CarPartEntity(
                            name = "Brake Pads (Front)",
                            brand = "Brembo",
                            category = "Brakes",
                            priceToman = 1_850_000,
                            note = "Low-dust ceramic pads",
                        ),
                        CarPartEntity(
                            name = "Spark Plug Set",
                            brand = "NGK",
                            category = "Ignition",
                            priceToman = 1_200_000,
                            note = "Iridium plugs (4-pack)",
                        ),
                        CarPartEntity(
                            name = "Air Filter",
                            brand = "Bosch",
                            category = "Maintenance",
                            priceToman = 620_000,
                            note = "Replace every 10,000–15,000 km",
                        ),
                        CarPartEntity(
                            name = "Coolant (4L)",
                            brand = "Total",
                            category = "Fluids",
                            priceToman = 980_000,
                            note = "Ready-to-use, long life",
                        ),
                    )
                )
            }
        }
    }
}