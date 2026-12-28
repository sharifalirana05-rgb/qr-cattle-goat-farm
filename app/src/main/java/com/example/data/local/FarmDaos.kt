package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.AnimalListing
import com.example.data.model.VaccinationRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimalListingDao {
    @Query("SELECT * FROM animal_listings ORDER BY createdAt DESC")
    fun getAllListings(): Flow<List<AnimalListing>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertListing(listing: AnimalListing): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(listings: List<AnimalListing>)

    @Query("DELETE FROM animal_listings WHERE id = :id")
    suspend fun deleteListingById(id: Long)

    @Query("DELETE FROM animal_listings WHERE isUserAdded = 0")
    suspend fun deleteSeededListings()

    @Query("SELECT COUNT(*) FROM animal_listings")
    suspend fun count(): Int
}

@Dao
interface VaccinationDao {
    @Query("SELECT * FROM vaccination_records ORDER BY isCompleted ASC, id ASC")
    fun getAllRecords(): Flow<List<VaccinationRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: VaccinationRecord): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(records: List<VaccinationRecord>)

    @Update
    suspend fun updateRecord(record: VaccinationRecord)

    @Query("DELETE FROM vaccination_records WHERE id = :id")
    suspend fun deleteRecordById(id: Long)

    @Query("SELECT COUNT(*) FROM vaccination_records")
    suspend fun count(): Int
}
