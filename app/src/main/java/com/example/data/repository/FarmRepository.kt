package com.example.data.repository

import com.example.data.local.AnimalListingDao
import com.example.data.local.FarmSeedData
import com.example.data.local.VaccinationDao
import com.example.data.model.AnimalListing
import com.example.data.model.VaccinationRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class FarmRepository(
    private val animalListingDao: AnimalListingDao,
    private val vaccinationDao: VaccinationDao,
) {
    val allListings: Flow<List<AnimalListing>> = animalListingDao.getAllListings()
    val allVaccinations: Flow<List<VaccinationRecord>> = vaccinationDao.getAllRecords()

    suspend fun ensureSeedData() = withContext(Dispatchers.IO) {
        // Keep Sale Purchase empty of dummy listings while preserving any user-added ads.
        animalListingDao.deleteSeededListings()
        if (vaccinationDao.count() == 0) {
            vaccinationDao.insertAll(FarmSeedData.initialVaccinations())
        }
    }

    suspend fun addListing(listing: AnimalListing) = withContext(Dispatchers.IO) {
        animalListingDao.insertListing(listing)
    }

    suspend fun deleteListing(id: Long) = withContext(Dispatchers.IO) {
        animalListingDao.deleteListingById(id)
    }

    suspend fun addVaccination(record: VaccinationRecord) = withContext(Dispatchers.IO) {
        vaccinationDao.insertRecord(record)
    }

    suspend fun toggleVaccinationCompleted(record: VaccinationRecord) = withContext(Dispatchers.IO) {
        vaccinationDao.updateRecord(
            record.copy(
                isCompleted = !record.isCompleted,
                nextDueLabel = if (!record.isCompleted) "Completed" else "Due soon",
                updatedAt = System.currentTimeMillis(),
            )
        )
    }

    suspend fun deleteVaccination(id: Long) = withContext(Dispatchers.IO) {
        vaccinationDao.deleteRecordById(id)
    }
}
