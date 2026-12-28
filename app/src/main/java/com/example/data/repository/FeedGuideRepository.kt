package com.example.data.repository

import com.example.data.model.AnimalCategory
import com.example.data.model.FeedRationItem
import com.example.data.model.FeedStagePlan

object FeedGuideRepository {
    val plans: List<FeedStagePlan> = listOf(
        // COW
        FeedStagePlan(
            id = "cow_milking",
            category = AnimalCategory.COW,
            stageTitle = "Milking Cow (12–16 L/day)",
            dailyTotalNote = "Total dry matter ~ 11–13 kg/day",
            waterIntake = "60–80 Liters clean cool water",
            items = listOf(
                FeedRationItem("Green Fodder (Berseem / Maize)", "سبز چارہ", "25–30 kg", "Morning & Evening"),
                FeedRationItem("Wheat Straw (Toori / Bhusa)", "بھوسہ / توڑی", "4–5 kg", "Mixed with fodder"),
                FeedRationItem("Dairy Wanda (16–18% CP)", "ونڈا", "4–5 kg", "Split at milking"),
                FeedRationItem("Mineral Mixture + Salt", "منرل مکسچر", "100 g + 50 g", "Once daily in wanda"),
            ),
            farmerTip = "Give 1 kg wanda extra for every 2.5 liters of milk above maintenance.",
        ),
        FeedStagePlan(
            id = "cow_fattening",
            category = AnimalCategory.COW,
            stageTitle = "Fattening / Qurbani Bull",
            dailyTotalNote = "Target gain: 0.9–1.2 kg/day",
            waterIntake = "45–60 Liters fresh water",
            items = listOf(
                FeedRationItem("Corn Silage / Green Fodder", "سائلیج / سبز چارہ", "16–20 kg", "Morning & Evening"),
                FeedRationItem("Wheat Straw (Bhusa)", "بھوسہ", "2–3 kg", "Afternoon"),
                FeedRationItem("Fattening Wanda (Energy Rich)", "موٹا کرنے والا ونڈا", "5–6 kg", "2 equal meals"),
                FeedRationItem("Baking Soda + Minerals", "میٹھا سوڈا اور منرل", "40 g + 80 g", "Mixed in wanda"),
            ),
            farmerTip = "Introduce extra grain slowly over 10 days to avoid acidosis (afara/tezabiat).",
        ),
        // BUFFALO
        FeedStagePlan(
            id = "buffalo_milking",
            category = AnimalCategory.BUFFALO,
            stageTitle = "Milking Nili-Ravi / Kundi",
            dailyTotalNote = "Rich fiber + bypass fat support",
            waterIntake = "75–100 Liters cool water",
            items = listOf(
                FeedRationItem("Fresh Green Chara", "تازہ سبز چارہ", "30–35 kg", "Morning & Evening"),
                FeedRationItem("Wheat Straw (Toori)", "توڑی", "5–6 kg", "Mixed ration"),
                FeedRationItem("Cottonseed Cake + Wanda", "کھل بنولہ اور ونڈا", "5–6 kg", "Half each milking"),
                FeedRationItem("Mineral Mix & DCP", "منرل مکسچر", "120 g", "Daily"),
            ),
            farmerTip = "Shade and afternoon showering in Punjab summer boosts buffalo milk yield by 15%.",
        ),
        // GOAT
        FeedStagePlan(
            id = "goat_adult",
            category = AnimalCategory.GOAT,
            stageTitle = "Adult / Milking Goat",
            dailyTotalNote = "40–55 kg live weight",
            waterIntake = "5–8 Liters clean water",
            items = listOf(
                FeedRationItem("Green Leaves / Lucerne", "لوسن / درختوں کے پتے", "3–4 kg", "Twice daily"),
                FeedRationItem("Dry Chara / Hay", "خشک چارہ / توڑی", "0.5–0.8 kg", "Afternoon"),
                FeedRationItem("Goat Wanda / Crushed Gram", "ونڈا / چنا", "400–600 g", "Evening"),
                FeedRationItem("Rock Salt Lick + Minerals", "کالا نمک اور منرل", "15–20 g", "Free access"),
            ),
            farmerTip = "Keep feeders raised off the floor so goats do not waste or soil their chara.",
        ),
        FeedStagePlan(
            id = "goat_fattening",
            category = AnimalCategory.GOAT,
            stageTitle = "Bakra Fattening (Qurbani)",
            dailyTotalNote = "Target gain: 120–160 g/day",
            waterIntake = "5–7 Liters clean water",
            items = listOf(
                FeedRationItem("Lucerne / Berseem Hay", "خشک لوسن", "1–1.5 kg", "Morning"),
                FeedRationItem("Concentrate Mix (Corn/Barley)", "دانہ مکس", "600–800 g", "2 split feeds"),
                FeedRationItem("Green Fodder (Chopped)", "کٹا ہوا سبز چارہ", "2 kg", "Evening"),
                FeedRationItem("Mineral Mixture", "منرل مکسچر", "20 g", "Mixed daily"),
            ),
            farmerTip = "Deworm every 3 months before increasing grain ration for best weight gain.",
        ),
        // DUMBA
        FeedStagePlan(
            id = "dumba_flock",
            category = AnimalCategory.DUMBA,
            stageTitle = "Dumba / Fat-Tail Sheep",
            dailyTotalNote = "50–70 kg live weight",
            waterIntake = "6–9 Liters fresh water",
            items = listOf(
                FeedRationItem("Dry Hay / Grazing Pasture", "گھاس اور خشک چارہ", "1.5–2 kg", "Morning & Afternoon"),
                FeedRationItem("Green Fodder (Berseem / Oat)", "سبز چارہ", "2–3 kg", "Evening"),
                FeedRationItem("Crushed Barley / Wanda", "جو اور ونڈا", "500–750 g", "Twice daily"),
                FeedRationItem("Sheep Mineral Mix", "منرل مکسچر", "20 g", "Daily"),
            ),
            farmerTip = "Avoid copper-heavy cattle minerals for sheep; always use sheep-safe mineral mix.",
        ),
        // CAMEL
        FeedStagePlan(
            id = "camel_adult",
            category = AnimalCategory.CAMEL,
            stageTitle = "Adult Working / Milking Camel",
            dailyTotalNote = "500–650 kg live weight",
            waterIntake = "40–60 Liters (clean brackish ok)",
            items = listOf(
                FeedRationItem("Acacia / Beri Leaves / Fodder", "کیکر / بیری کے پتے", "12–16 kg", "Morning grazing"),
                FeedRationItem("Dry Gram Straw / Bhusa", "چنے کا بھوسہ", "5–7 kg", "Afternoon"),
                FeedRationItem("Barley / Bajra / Wanda", "باجرہ / جو / ونڈا", "2–3 kg", "Evening"),
                FeedRationItem("Common Salt (Namak)", "نمک", "100–120 g", "Daily — essential"),
            ),
            farmerTip = "Camels need higher salt intake than cattle to stay hydrated and maintain appetite.",
        ),
    )

    fun plansFor(category: AnimalCategory): List<FeedStagePlan> =
        plans.filter { it.category == category }
}
