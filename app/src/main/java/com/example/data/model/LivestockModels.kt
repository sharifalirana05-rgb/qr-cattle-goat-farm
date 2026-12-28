package com.example.data.model

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.R

enum class AnimalCategory(
    val displayName: String,
    val urduName: String,
    @DrawableRes val imageRes: Int,
) {
    COW("Cow", "گائے", R.drawable.img_hero_cow),
    BUFFALO("Buffalo", "بھینس", R.drawable.img_buffalo),
    GOAT("Goat", "بکری", R.drawable.img_goat),
    DUMBA("Dumba/Sheep", "دنبہ / بھیڑ", R.drawable.img_dumba),
    CAMEL("Camel", "اونٹ", R.drawable.img_camel);

    companion object {
        fun fromKey(key: String): AnimalCategory =
            entries.firstOrNull { it.name.equals(key, ignoreCase = true) } ?: COW
    }
}

@Entity(tableName = "animal_listings")
data class AnimalListing(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val breed: String,
    val ageLabel: String,
    val weightKg: Int,
    val pricePkr: Long,
    val city: String,
    val sellerName: String,
    val phoneNumber: String,
    val description: String = "",
    val milkYieldLiters: String = "",
    val isVaccinated: Boolean = true,
    val isUserAdded: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "vaccination_records")
data class VaccinationRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val animalCategory: String,
    val vaccineName: String,
    val targetDisease: String,
    val animalTag: String,
    val seasonOrSchedule: String,
    val nextDueLabel: String,
    val isCompleted: Boolean = false,
    val notes: String = "",
    val updatedAt: Long = System.currentTimeMillis(),
)

data class FeedRationItem(
    val ingredient: String,
    val urduName: String,
    val quantity: String,
    val timing: String,
)

data class FeedStagePlan(
    val id: String,
    val category: AnimalCategory,
    val stageTitle: String,
    val dailyTotalNote: String,
    val waterIntake: String,
    val items: List<FeedRationItem>,
    val farmerTip: String,
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isFromUser: Boolean,
    val isSampleOffline: Boolean = false,
    val timestampLabel: String = "",
)

enum class AppScreen(val route: String) {
    HOME("home"),
    AI_DOCTOR("ai_doctor"),
    SALE_PURCHASE("sale_purchase"),
    FEED_CHART("feed_chart"),
    VACCINATION("vaccination"),
}
