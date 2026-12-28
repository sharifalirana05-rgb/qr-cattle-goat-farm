package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Grass
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppScreen
import com.example.ui.components.AsyncDrawableImage
import com.example.ui.components.ContactUsSection
import com.example.ui.components.FarmBrandCrest
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestDarkest
import com.example.ui.theme.ForestDeep
import com.example.ui.theme.HarvestGold
import com.example.ui.theme.UrduFontFamily
import com.example.ui.theme.VetTeal

@Composable
fun HomeScreen(
    listingsCount: Int,
    dueVaccinesCount: Int,
    onNavigate: (AppScreen) -> Unit,
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Rich Emerald Green Header with Branding, Greeting & Featured Cow Photo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(ForestDarkest, ForestDeep, EmeraldPrimary),
                    )
                ),
        ) {
            // Subtle decorative sunlit circle glow in top-right
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(210.dp)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                HarvestGold.copy(alpha = 0.22f),
                                Color.Transparent,
                            )
                        )
                    ),
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .align(Alignment.Center)
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp)
                    .padding(top = 16.dp, bottom = 24.dp),
            ) {
                // Brand Row: Logo + Title
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    FarmBrandCrest(
                        size = 56.dp,
                        borderColor = HarvestGold.copy(alpha = 0.85f),
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Pakistan Livestock Care",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.8f),
                        )
                    }
                    Surface(
                        color = Color.White.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                    ) {
                        Text(
                            text = "PKR",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                // Greeting
                Text(
                    text = stringResource(R.string.home_greeting),
                    style = MaterialTheme.typography.displaySmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "صحت مند مویشی، خوشحال کسان  •  Healthy herd, strong harvest",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = UrduFontFamily),
                    color = Color.White.copy(alpha = 0.88f),
                )

                Spacer(Modifier.height(18.dp))

                // Featured Cow Image Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.35f)),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f),
                    ) {
                        AsyncDrawableImage(
                            drawableRes = R.drawable.img_hero_cow,
                            contentDescription = stringResource(R.string.hero_cow_content_desc),
                            modifier = Modifier.fillMaxSize(),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colorStops = arrayOf(
                                            0.45f to Color.Transparent,
                                            1.0f to ForestDarkest.copy(alpha = 0.82f),
                                        )
                                    )
                                ),
                        )
                        Row(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom,
                        ) {
                            Column {
                                Text(
                                    text = "Sahiwal & Herd Hub",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "Cow • Buffalo • Goat • Dumba • Camel",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.88f),
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                HeroStatPill(label = "$listingsCount Ads")
                                HeroStatPill(
                                    label = "$dueVaccinesCount Due",
                                    tint = if (dueVaccinesCount > 0) HarvestGold else EmeraldPrimary,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Main Content: 4 Big Feature Buttons
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Farm Services",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "4 quick tools",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            // Row 1: AI Doctor & Sale Purchase
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                HomeFeatureButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_ai_doctor_button"),
                    title = stringResource(R.string.nav_ai_doctor),
                    subtitle = stringResource(R.string.desc_ai_doctor),
                    urduTag = "ڈاکٹر مشورہ",
                    icon = Icons.Rounded.MedicalServices,
                    accentColor = VetTeal,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                    onClick = { onNavigate(AppScreen.AI_DOCTOR) },
                )
                HomeFeatureButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_sale_purchase_button"),
                    title = stringResource(R.string.nav_sale_purchase),
                    subtitle = stringResource(R.string.desc_sale_purchase),
                    urduTag = "خرید و فروخت",
                    icon = Icons.Rounded.Storefront,
                    accentColor = EmeraldPrimary,
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                    onClick = { onNavigate(AppScreen.SALE_PURCHASE) },
                )
            }

            // Row 2: Feed Chart & Vaccination
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                HomeFeatureButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_feed_chart_button"),
                    title = stringResource(R.string.nav_feed_chart),
                    subtitle = stringResource(R.string.desc_feed_chart),
                    urduTag = "خوراک چارٹ",
                    icon = Icons.Rounded.Grass,
                    accentColor = HarvestGold,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                    onClick = { onNavigate(AppScreen.FEED_CHART) },
                )
                HomeFeatureButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_vaccination_button"),
                    title = stringResource(R.string.nav_vaccination),
                    subtitle = stringResource(R.string.desc_vaccination),
                    urduTag = "ویکسین شیڈول",
                    icon = Icons.Rounded.Vaccines,
                    accentColor = ForestDeep,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    onClick = { onNavigate(AppScreen.VACCINATION) },
                )
            }

            Spacer(Modifier.height(4.dp))

            // Daily Care Tip Banner
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onNavigate(AppScreen.AI_DOCTOR) }
                    .testTag("home_tip_card"),
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                tonalElevation = 1.dp,
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.secondaryContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TipsAndUpdates,
                            contentDescription = null,
                            tint = HarvestGold,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Seasonal Herd Reminder",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Check FMD & PPR boosters before weather changes and provide cool clean water.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            ContactUsSection()

            Spacer(Modifier.height(14.dp))

            // Footer credit explicitly requested by the user
            Text(
                text = stringResource(R.string.home_credit),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .testTag("home_credit_text"),
            )
        }
    }
}

@Composable
private fun HeroStatPill(
    label: String,
    tint: Color = Color.White.copy(alpha = 0.24f),
) {
    Surface(
        color = tint.copy(alpha = if (tint == Color.White.copy(alpha = 0.24f)) 0.22f else 0.92f),
        shape = RoundedCornerShape(50.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
        )
    }
}

@Composable
private fun HomeFeatureButton(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    urduTag: String,
    icon: ImageVector,
    accentColor: Color,
    containerColor: Color,
    onClick: () -> Unit,
) {
    Surface(
        modifier = modifier
            .height(166.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        color = containerColor,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.2.dp, accentColor.copy(alpha = 0.22f)),
        tonalElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(accentColor),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp),
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = accentColor.copy(alpha = 0.8f),
                    modifier = Modifier.size(20.dp),
                )
            }

            Column {
                Text(
                    text = urduTag,
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = UrduFontFamily),
                    color = accentColor,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                )
            }
        }
    }
}
