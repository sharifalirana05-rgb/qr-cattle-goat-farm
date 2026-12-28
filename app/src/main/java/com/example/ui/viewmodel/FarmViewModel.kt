package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.AnimalCategory
import com.example.data.model.AnimalListing
import com.example.data.model.ChatMessage
import com.example.data.model.VaccinationRecord
import com.example.data.repository.AiRepository
import com.example.data.repository.FarmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class FarmViewModel(
    private val farmRepository: FarmRepository,
    private val aiRepository: AiRepository,
) : ViewModel() {

    val allListings: StateFlow<List<AnimalListing>> = farmRepository.allListings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = emptyList(),
        )

    val allVaccinations: StateFlow<List<VaccinationRecord>> = farmRepository.allVaccinations
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = emptyList(),
        )

    private val _selectedMarketCategory = MutableStateFlow<AnimalCategory?>(null)
    val selectedMarketCategory: StateFlow<AnimalCategory?> = _selectedMarketCategory.asStateFlow()

    private val _selectedFeedCategory = MutableStateFlow(AnimalCategory.COW)
    val selectedFeedCategory: StateFlow<AnimalCategory> = _selectedFeedCategory.asStateFlow()

    private val _chatMessages = MutableStateFlow(initialWelcomeMessages())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isDoctorThinking = MutableStateFlow(false)
    val isDoctorThinking: StateFlow<Boolean> = _isDoctorThinking.asStateFlow()

    val isLiveGeminiEnabled: Boolean = aiRepository.isLiveGeminiEnabled

    init {
        viewModelScope.launch {
            farmRepository.ensureSeedData()
        }
    }

    fun selectMarketCategory(category: AnimalCategory?) {
        _selectedMarketCategory.value = category
    }

    fun selectFeedCategory(category: AnimalCategory) {
        _selectedFeedCategory.value = category
    }

    fun addAnimalListing(
        category: AnimalCategory,
        breed: String,
        ageLabel: String,
        weightKg: Int,
        pricePkr: Long,
        city: String,
        sellerName: String,
        phoneNumber: String,
        milkYield: String,
        description: String,
        isVaccinated: Boolean,
    ) {
        viewModelScope.launch {
            farmRepository.addListing(
                AnimalListing(
                    category = category.name,
                    breed = breed.trim(),
                    ageLabel = ageLabel.trim(),
                    weightKg = weightKg,
                    pricePkr = pricePkr,
                    city = city.trim(),
                    sellerName = sellerName.trim().ifBlank { "Local Farmer" },
                    phoneNumber = phoneNumber.trim(),
                    milkYieldLiters = milkYield.trim(),
                    description = description.trim(),
                    isVaccinated = isVaccinated,
                    isUserAdded = true,
                    createdAt = System.currentTimeMillis(),
                )
            )
            // Switch to "All" or matching category so farmer sees their new ad immediately
            if (_selectedMarketCategory.value != null && _selectedMarketCategory.value != category) {
                _selectedMarketCategory.value = category
            }
        }
    }

    fun deleteListing(id: Long) {
        viewModelScope.launch {
            farmRepository.deleteListing(id)
        }
    }

    fun toggleVaccination(record: VaccinationRecord) {
        viewModelScope.launch {
            farmRepository.toggleVaccinationCompleted(record)
        }
    }

    fun addVaccinationRecord(
        category: AnimalCategory,
        vaccineName: String,
        targetDisease: String,
        animalTag: String,
        seasonOrSchedule: String,
        nextDueLabel: String,
        notes: String,
    ) {
        viewModelScope.launch {
            farmRepository.addVaccination(
                VaccinationRecord(
                    animalCategory = category.name,
                    vaccineName = vaccineName.trim(),
                    targetDisease = targetDisease.trim().ifBlank { "Preventive livestock care" },
                    animalTag = animalTag.trim().ifBlank { "${category.displayName} Group" },
                    seasonOrSchedule = seasonOrSchedule.trim().ifBlank { "As advised by vet" },
                    nextDueLabel = nextDueLabel.trim().ifBlank { "Upcoming" },
                    isCompleted = false,
                    notes = notes.trim(),
                    updatedAt = System.currentTimeMillis(),
                )
            )
        }
    }

    fun deleteVaccination(id: Long) {
        viewModelScope.launch {
            farmRepository.deleteVaccination(id)
        }
    }

    fun sendDoctorQuestion(rawText: String) {
        val text = rawText.trim()
        if (text.isBlank() || _isDoctorThinking.value) return

        val nowLabel = currentTimeLabel()
        val userMsg = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = text,
            isFromUser = true,
            timestampLabel = nowLabel,
        )
        _chatMessages.value = _chatMessages.value + userMsg
        _isDoctorThinking.value = true

        viewModelScope.launch {
            val reply = try {
                aiRepository.askDoctor(text)
            } catch (e: Exception) {
                "[Sample Offline Response]\nCould not generate a response right now. Please try again or consult your local veterinarian."
            }
            val doctorMsg = ChatMessage(
                id = UUID.randomUUID().toString(),
                text = reply,
                isFromUser = false,
                isSampleOffline = !aiRepository.isLiveGeminiEnabled,
                timestampLabel = currentTimeLabel(),
            )
            _chatMessages.value = _chatMessages.value + doctorMsg
            _isDoctorThinking.value = false
        }
    }

    fun clearChat() {
        _chatMessages.value = initialWelcomeMessages()
        _isDoctorThinking.value = false
    }

    private fun initialWelcomeMessages(): List<ChatMessage> = listOf(
        ChatMessage(
            id = "welcome_1",
            text = "Assalam-o-Alaikum! I am your QR Farm Livestock Health Helper.\n\n" +
                "Ask about animal fever, FMD (Munh Khur), bloat (Afara), mastitis, milk drop, or deworming in English or Urdu.\n\n" +
                "السلام علیکم! اپنے جانور کی بیماری، بخار، منہ کھر، افارہ، دودھ کی کمی یا کرم کشی کے بارے میں اردو یا انگلش میں پوچھیں۔",
            isFromUser = false,
            isSampleOffline = !aiRepository.isLiveGeminiEnabled,
            timestampLabel = currentTimeLabel(),
        )
    )

    private fun currentTimeLabel(): String =
        SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())

    class Factory(
        private val farmRepository: FarmRepository,
        private val aiRepository: AiRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(FarmViewModel::class.java)) {
                return FarmViewModel(farmRepository, aiRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
