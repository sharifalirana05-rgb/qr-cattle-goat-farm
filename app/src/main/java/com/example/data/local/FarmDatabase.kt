package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.AnimalCategory
import com.example.data.model.AnimalListing
import com.example.data.model.VaccinationRecord

@Database(
    entities = [AnimalListing::class, VaccinationRecord::class],
    version = 1,
    exportSchema = false,
)
abstract class FarmDatabase : RoomDatabase() {
    abstract fun animalListingDao(): AnimalListingDao
    abstract fun vaccinationDao(): VaccinationDao

    companion object {
        @Volatile
        private var INSTANCE: FarmDatabase? = null

        fun getInstance(context: Context): FarmDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    FarmDatabase::class.java,
                    "qr_cattle_goat_farm.db",
                ).build().also { INSTANCE = it }
            }
    }
}

object FarmSeedData {
    fun initialVaccinations(): List<VaccinationRecord> = listOf(
        VaccinationRecord(
            animalCategory = AnimalCategory.COW.name,
            vaccineName = "FMD (Munh Khur)",
            targetDisease = "Foot & Mouth Disease",
            animalTag = "Cow Shed A • 12 head",
            seasonOrSchedule = "Every 6 months (Spring & Autumn)",
            nextDueLabel = "Due in 14 days",
            isCompleted = false,
            notes = "Keep animals dry & cool 24h after injection.",
        ),
        VaccinationRecord(
            animalCategory = AnimalCategory.BUFFALO.name,
            vaccineName = "HS (Gal Ghotu)",
            targetDisease = "Hemorrhagic Septicemia",
            animalTag = "Buffalo Herd • 8 head",
            seasonOrSchedule = "Pre-Monsoon (May – June)",
            nextDueLabel = "Completed",
            isCompleted = true,
            notes = "Boost before heavy rainy season.",
        ),
        VaccinationRecord(
            animalCategory = AnimalCategory.GOAT.name,
            vaccineName = "PPR (Bakrioon ki Taun)",
            targetDisease = "Peste des Petits Ruminants",
            animalTag = "Goat Pen B • 24 head",
            seasonOrSchedule = "Once yearly (ages 3 months+)",
            nextDueLabel = "Due in 7 days",
            isCompleted = false,
            notes = "Avoid vaccinating weak or feverish kids.",
        ),
        VaccinationRecord(
            animalCategory = AnimalCategory.DUMBA.name,
            vaccineName = "ET (Enterotoxaemia)",
            targetDisease = "Overeating / Pulpy Kidney",
            animalTag = "Dumba Flock • 16 head",
            seasonOrSchedule = "Before lush green fodder season",
            nextDueLabel = "Due in 21 days",
            isCompleted = false,
            notes = "Essential when increasing concentrate grain.",
        ),
        VaccinationRecord(
            animalCategory = AnimalCategory.COW.name,
            vaccineName = "BQ (Churka / Black Quarter)",
            targetDisease = "Clostridial muscle infection",
            animalTag = "Calves 6–24 months",
            seasonOrSchedule = "Annual (Before Monsoon)",
            nextDueLabel = "Completed",
            isCompleted = true,
            notes = "Repeat annually for young stock.",
        ),
        VaccinationRecord(
            animalCategory = AnimalCategory.CAMEL.name,
            vaccineName = "Surra / Trypanosomiasis Check",
            targetDisease = "Preventive blood parasite dose",
            animalTag = "Camel Yard • 3 head",
            seasonOrSchedule = "Post-Monsoon screening",
            nextDueLabel = "Due in 30 days",
            isCompleted = false,
            notes = "Consult local veterinary officer for dosage.",
        ),
    )
}
