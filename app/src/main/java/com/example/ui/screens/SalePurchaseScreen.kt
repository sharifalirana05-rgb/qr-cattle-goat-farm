package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AnimalCategory
import com.example.data.model.AnimalListing
import com.example.ui.components.AsyncDrawableImage
import com.example.ui.components.FarmScreenTopBar
import com.example.ui.components.formatPkr
import com.example.ui.components.openPhoneDialer
import com.example.ui.components.openWhatsAppChat
import com.example.ui.theme.CallBlue
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestDeep
import com.example.ui.theme.UrduFontFamily
import com.example.ui.theme.WhatsAppGreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalePurchaseScreen(
    listings: List<AnimalListing>,
    selectedCategory: AnimalCategory?,
    onSelectCategory: (AnimalCategory?) -> Unit,
    onAddListing: (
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
    ) -> Unit,
    onDeleteListing: (Long) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showSellSheet by remember { mutableStateOf(false) }

    val filteredListings = remember(listings, selectedCategory) {
        if (selectedCategory == null) listings
        else listings.filter { it.category.equals(selectedCategory.name, ignoreCase = true) }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            FarmScreenTopBar(
                title = stringResource(R.string.nav_sale_purchase),
                subtitle = "Livestock Mandi • Prices in PKR",
                onBack = onBack,
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showSellSheet = true },
                containerColor = EmeraldPrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("sell_animal_button"),
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null,
                    )
                },
                text = {
                    Text(
                        text = stringResource(R.string.sell_animal_cta),
                        fontWeight = FontWeight.Bold,
                    )
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            // Category filter strip: All, Cow, Buffalo, Goat, Dumba/Sheep, Camel
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item {
                    CategoryFilterPill(
                        label = stringResource(R.string.reset_filter_label),
                        selected = selectedCategory == null,
                        onClick = { onSelectCategory(null) },
                        testTag = "category_chip_all",
                    )
                }
                items(AnimalCategory.entries) { cat ->
                    CategoryFilterPill(
                        label = cat.displayName,
                        selected = selectedCategory == cat,
                        onClick = { onSelectCategory(cat) },
                        testTag = "category_chip_${cat.name.lowercase()}",
                    )
                }
            }

            // Results count strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = if (selectedCategory == null) {
                        "All Livestock (${filteredListings.size})"
                    } else {
                        "${selectedCategory.displayName} • ${selectedCategory.urduName} (${filteredListings.size})"
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = UrduFontFamily),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "Direct Call / WhatsApp",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            if (filteredListings.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(84.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                painter = androidx.compose.ui.res.painterResource(R.drawable.ic_cow_empty),
                                contentDescription = "Cow icon",
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(46.dp),
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.no_animals_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.testTag("empty_sale_message"),
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = stringResource(R.string.no_animals_tip),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    items(filteredListings, key = { it.id }) { animal ->
                        AnimalSaleCard(
                            animal = animal,
                            onCall = {
                                openPhoneDialer(context, animal.phoneNumber) { err ->
                                    scope.launch { snackbarHostState.showSnackbar(err) }
                                }
                            },
                            onWhatsApp = {
                                val msg = "Assalam-o-Alaikum, I saw your ${animal.breed} (${formatPkr(animal.pricePkr)}, ${animal.city}) on QR Cattle Goat Farm app. Is it still available?"
                                openWhatsAppChat(context, animal.phoneNumber, msg) { err ->
                                    scope.launch { snackbarHostState.showSnackbar(err) }
                                }
                            },
                            onDelete = if (animal.isUserAdded) {
                                {
                                    onDeleteListing(animal.id)
                                    scope.launch { snackbarHostState.showSnackbar("Listing removed") }
                                }
                            } else null,
                        )
                    }
                }
            }
        }
    }

    if (showSellSheet) {
        SellAnimalBottomSheet(
            initialCategory = selectedCategory ?: AnimalCategory.COW,
            onDismiss = { showSellSheet = false },
            onSubmit = { category, breed, age, weight, price, city, seller, phone, milk, desc, vaccinated ->
                onAddListing(category, breed, age, weight, price, city, seller, phone, milk, desc, vaccinated)
                showSellSheet = false
                scope.launch {
                    snackbarHostState.showSnackbar("$breed added to Sale Purchase!")
                }
            },
        )
    }
}

@Composable
private fun CategoryFilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            )
        },
        shape = RoundedCornerShape(50.dp),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = EmeraldPrimary,
            selectedLabelColor = Color.White,
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = MaterialTheme.colorScheme.outlineVariant,
            selectedBorderColor = EmeraldPrimary,
        ),
        modifier = Modifier
            .height(48.dp)
            .testTag(testTag),
    )
}

@Composable
private fun AnimalSaleCard(
    animal: AnimalListing,
    onCall: () -> Unit,
    onWhatsApp: () -> Unit,
    onDelete: (() -> Unit)? = null,
) {
    val category = remember(animal.category) { AnimalCategory.fromKey(animal.category) }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 600.dp),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 2.dp,
    ) {
        Column {
            // Animal Photo Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
            ) {
                AsyncDrawableImage(
                    drawableRes = category.imageRes,
                    contentDescription = "${animal.breed} in ${animal.city}",
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colorStops = arrayOf(
                                    0.0f to Color.Black.copy(alpha = 0.25f),
                                    0.45f to Color.Transparent,
                                    1.0f to Color.Black.copy(alpha = 0.62f),
                                )
                            )
                        ),
                )
                // Category chip top-left
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    color = ForestDeep.copy(alpha = 0.90f),
                    shape = RoundedCornerShape(50.dp),
                ) {
                    Text(
                        text = category.displayName,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    )
                }

                // Vaccinated badge top-right
                if (animal.isVaccinated) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp),
                        color = WhatsAppGreen.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(50.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = "Vaccinated",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp),
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "Vaccinated",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }

                // Price overlay bottom-right
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp),
                    color = Color.White,
                    shape = RoundedCornerShape(12.dp),
                    shadowElevation = 4.dp,
                ) {
                    Text(
                        text = formatPkr(animal.pricePkr),
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestDeep,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }

            // Card Details
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = animal.breed,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(15.dp),
                            )
                            Spacer(Modifier.width(3.dp))
                            Text(
                                text = "${animal.city}  •  ${animal.sellerName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    if (onDelete != null) {
                        IconButton(onClick = onDelete) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "Remove listing",
                                tint = MaterialTheme.colorScheme.error,
                            )
                        }
                    }
                }

                // Spec Pills: Age, Weight, Optional Milk Yield
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SpecBadge(icon = Icons.Rounded.Schedule, text = animal.ageLabel)
                    SpecBadge(icon = Icons.Rounded.MonitorWeight, text = "${animal.weightKg} kg")
                    if (animal.milkYieldLiters.isNotBlank()) {
                        SpecBadge(icon = Icons.Rounded.WaterDrop, text = animal.milkYieldLiters)
                    }
                }

                if (animal.description.isNotBlank()) {
                    Text(
                        text = animal.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                // Call & WhatsApp Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    OutlinedButton(
                        onClick = onCall,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("call_seller_${animal.id}"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, CallBlue.copy(alpha = 0.65f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CallBlue),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.call_label),
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    Button(
                        onClick = onWhatsApp,
                        modifier = Modifier
                            .weight(1.15f)
                            .height(48.dp)
                            .testTag("whatsapp_seller_${animal.id}"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = Color.White,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Chat,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.whatsapp_label),
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SpecBadge(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(10.dp),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = EmeraldPrimary,
                modifier = Modifier.size(14.dp),
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SellAnimalBottomSheet(
    initialCategory: AnimalCategory,
    onDismiss: () -> Unit,
    onSubmit: (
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
    ) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var category by remember { mutableStateOf(initialCategory) }
    var breed by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var seller by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var milkYield by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isVaccinated by remember { mutableStateOf(true) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Sell Your Animal",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "Add details so buyers can Call or WhatsApp you directly.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            // Category picker
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AnimalCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = category == cat,
                        onClick = { category = cat },
                        label = { Text(cat.displayName) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = EmeraldPrimary,
                            selectedLabelColor = Color.White,
                        ),
                        modifier = Modifier.height(48.dp),
                    )
                }
            }

            OutlinedTextField(
                value = breed,
                onValueChange = { breed = it; errorMsg = null },
                label = { Text("Breed (e.g. Sahiwal, Beetal, Nili-Ravi) *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("sell_breed_input"),
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it; errorMsg = null },
                    label = { Text("Age *") },
                    placeholder = { Text("2 years") },
                    singleLine = true,
                    modifier = Modifier.weight(1f).testTag("sell_age_input"),
                )
                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it.filter { ch -> ch.isDigit() }; errorMsg = null },
                    label = { Text("Weight (kg) *") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f).testTag("sell_weight_input"),
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it.filter { ch -> ch.isDigit() }; errorMsg = null },
                    label = { Text("Price (PKR) *") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1.2f).testTag("sell_price_input"),
                )
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it; errorMsg = null },
                    label = { Text("City *") },
                    placeholder = { Text("Lahore") },
                    singleLine = true,
                    modifier = Modifier.weight(1f).testTag("sell_city_input"),
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = seller,
                    onValueChange = { seller = it },
                    label = { Text("Seller Name") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it; errorMsg = null },
                    label = { Text("Phone / WhatsApp *") },
                    placeholder = { Text("03001234567") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    modifier = Modifier.weight(1.1f).testTag("sell_phone_input"),
                )
            }

            OutlinedTextField(
                value = milkYield,
                onValueChange = { milkYield = it },
                label = { Text("Daily Milk Yield (optional, e.g. 12 L/day)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Health & Notes (optional)") },
                minLines = 2,
                maxLines = 3,
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Animal is vaccinated",
                    style = MaterialTheme.typography.titleSmall,
                )
                Switch(
                    checked = isVaccinated,
                    onCheckedChange = { isVaccinated = it },
                )
            }

            if (errorMsg != null) {
                Text(
                    text = errorMsg!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            Button(
                onClick = {
                    val weightInt = weight.toIntOrNull()
                    val priceLong = price.toLongOrNull()
                    when {
                        breed.isBlank() -> errorMsg = "Please enter the animal breed."
                        age.isBlank() -> errorMsg = "Please enter the animal age."
                        weightInt == null || weightInt <= 0 -> errorMsg = "Please enter a valid weight in kg."
                        priceLong == null || priceLong <= 0 -> errorMsg = "Please enter a valid price in PKR."
                        city.isBlank() -> errorMsg = "Please enter the city name."
                        phone.filter { it.isDigit() }.length < 10 -> errorMsg = "Please enter a valid phone/WhatsApp number."
                        else -> onSubmit(category, breed, age, weightInt, priceLong, city, seller, phone, milkYield, description, isVaccinated)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("sell_submit_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
            ) {
                Text(
                    text = "Post Animal for Sale",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
        }
    }
}
