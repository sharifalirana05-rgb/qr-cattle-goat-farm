package com.example
import com.example.ui.screens.LoginScreen
import com.google.firebase.auth.FirebaseAuth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.FarmDatabase
import com.example.data.model.AppScreen
import com.example.data.repository.FarmRepository
import com.example.data.repository.SamplePlaceholderAiRepository
import com.example.ui.screens.AiDoctorScreen
import com.example.ui.screens.FeedChartScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SalePurchaseScreen
import com.example.ui.screens.VaccinationScreen
import com.example.ui.theme.QrFarmTheme
import com.example.ui.viewmodel.FarmViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
        )

        val database = FarmDatabase.getInstance(applicationContext)
        val farmRepository = FarmRepository(
            animalListingDao = database.animalListingDao(),
            vaccinationDao = database.vaccinationDao(),
        )
        val aiRepository = SamplePlaceholderAiRepository()

        setContent {
            QrFarmTheme {
                val farmViewModel: FarmViewModel = viewModel(
                    factory = FarmViewModel.Factory(farmRepository, aiRepository),
                )
                var signedIn by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser != null) }
if (!signedIn) { LoginScreen { signedIn = true } } else {QrFarmApp(viewModel = farmViewModel)
}
            }
        }
    }
}

@Composable
private fun QrFarmApp(viewModel: FarmViewModel) {
    var currentScreen by rememberSaveable { mutableStateOf(AppScreen.HOME) }

    val listings by viewModel.allListings.collectAsStateWithLifecycle()
    val vaccinations by viewModel.allVaccinations.collectAsStateWithLifecycle()
    val selectedMarketCategory by viewModel.selectedMarketCategory.collectAsStateWithLifecycle()
    val selectedFeedCategory by viewModel.selectedFeedCategory.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isDoctorThinking by viewModel.isDoctorThinking.collectAsStateWithLifecycle()

    val dueVaccinesCount = remember(vaccinations) { vaccinations.count { !it.isCompleted } }

    Crossfade(
        targetState = currentScreen,
        animationSpec = tween(durationMillis = 220),
        label = "screen_crossfade",
    ) { screen ->
        when (screen) {
            AppScreen.HOME -> HomeScreen(
                listingsCount = listings.size,
                dueVaccinesCount = dueVaccinesCount,
                onNavigate = { target -> currentScreen = target },
            )

            AppScreen.AI_DOCTOR -> AiDoctorScreen(
                messages = chatMessages,
                isThinking = isDoctorThinking,
                isLiveGeminiEnabled = viewModel.isLiveGeminiEnabled,
                onSendMessage = viewModel::sendDoctorQuestion,
                onClearChat = viewModel::clearChat,
                onBack = { currentScreen = AppScreen.HOME },
            )

            AppScreen.SALE_PURCHASE -> SalePurchaseScreen(
                listings = listings,
                selectedCategory = selectedMarketCategory,
                onSelectCategory = viewModel::selectMarketCategory,
                onAddListing = viewModel::addAnimalListing,
                onDeleteListing = viewModel::deleteListing,
                onBack = { currentScreen = AppScreen.HOME },
            )

            AppScreen.FEED_CHART -> FeedChartScreen(
                selectedCategory = selectedFeedCategory,
                onSelectCategory = viewModel::selectFeedCategory,
                onBack = { currentScreen = AppScreen.HOME },
            )

            AppScreen.VACCINATION -> VaccinationScreen(
                records = vaccinations,
                onToggleRecord = viewModel::toggleVaccination,
                onAddRecord = viewModel::addVaccinationRecord,
                onDeleteRecord = viewModel::deleteVaccination,
                onBack = { currentScreen = AppScreen.HOME },
            )
        }
    }
}
