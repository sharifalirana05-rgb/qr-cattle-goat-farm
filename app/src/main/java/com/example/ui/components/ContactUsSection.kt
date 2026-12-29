package com.example.ui.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.FacebookBlue
import com.example.ui.theme.ForestDeep
import com.example.ui.theme.InstagramPink
import com.example.ui.theme.TikTokBlack
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.theme.XTwitterBlack

private const val FARM_PHONE = "03272543423"
private const val FACEBOOK_URL = "https://www.facebook.com/profile.php?id=61595221406229"
private const val INSTAGRAM_URL = "https://www.instagram.com/qrcattlegoatfarmingmilk"
private const val TIKTOK_URL = "https://www.tiktok.com/@qrcattlegoatfarm"
private const val X_TWITTER_URL = "https://x.com/QRCATTLEGOAT"

@Composable
fun ContactUsSection(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val showError: (String) -> Unit = { msg ->
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("contact_us_section"),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        tonalElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.contact_us_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = stringResource(R.string.contact_phone_display),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            // Row 1: Call Now & WhatsApp
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ContactActionButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_call_button"),
                    label = stringResource(R.string.contact_call_now),
                    containerColor = ForestDeep,
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = stringResource(R.string.contact_call_now),
                            tint = Color.White,
                            modifier = Modifier.size(18.dp),
                        )
                    },
                    onClick = { openPhoneDialer(context, FARM_PHONE, showError) },
                )

                ContactActionButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_whatsapp_button"),
                    label = stringResource(R.string.contact_whatsapp),
                    containerColor = WhatsAppGreen,
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.Chat,
                            contentDescription = stringResource(R.string.contact_whatsapp),
                            tint = Color.White,
                            modifier = Modifier.size(18.dp),
                        )
                    },
                    onClick = {
                        openWhatsAppChat(
                            context = context,
                            phoneNumber = FARM_PHONE,
                            message = "Assalam-o-Alaikum, I am contacting QR Cattle Goat Farm.",
                            onError = showError,
                        )
                    },
                )
            }

            // Row 2: Facebook Page & Instagram
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ContactActionButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_facebook_button"),
                    label = stringResource(R.string.contact_facebook),
                    containerColor = FacebookBlue,
                    icon = {
                        Text(
                            text = "f",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 19.sp,
                        )
                    },
                    onClick = { openExternalUrl(context, FACEBOOK_URL, showError) },
                )

                ContactActionButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_instagram_button"),
                    label = stringResource(R.string.contact_instagram),
                    containerColor = InstagramPink,
                    icon = { InstagramGlyph(modifier = Modifier.size(18.dp)) },
                    onClick = { openExternalUrl(context, INSTAGRAM_URL, showError) },
                )
            }

            // Row 3: TikTok & X (Twitter)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ContactActionButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_tiktok_button"),
                    label = stringResource(R.string.contact_tiktok),
                    containerColor = TikTokBlack,
                    icon = { TikTokGlyph(modifier = Modifier.size(18.dp)) },
                    onClick = { openExternalUrl(context, TIKTOK_URL, showError) },
                )

                ContactActionButton(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_x_button"),
                    label = stringResource(R.string.contact_x_twitter),
                    containerColor = XTwitterBlack,
                    icon = { XTwitterGlyph(modifier = Modifier.size(16.dp)) },
                    onClick = { openExternalUrl(context, X_TWITTER_URL, showError) },
                )
            }
        }
    }
}

@Composable
private fun ContactActionButton(
    modifier: Modifier = Modifier,
    label: String,
    containerColor: Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(50.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = Color.White,
        ),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp),
    ) {
        icon()
        Spacer(Modifier.width(7.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun InstagramGlyph(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val stroke = size.minDimension * 0.11f
        val pad = stroke / 2f
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(pad, pad),
            size = Size(size.width - stroke, size.height - stroke),
            cornerRadius = CornerRadius(size.minDimension * 0.28f, size.minDimension * 0.28f),
            style = Stroke(width = stroke),
        )
        drawCircle(
            color = Color.White,
            radius = size.minDimension * 0.22f,
            center = Offset(size.width / 2f, size.height / 2f),
            style = Stroke(width = stroke),
        )
        drawCircle(
            color = Color.White,
            radius = size.minDimension * 0.06f,
            center = Offset(size.width * 0.75f, size.height * 0.25f),
        )
    }
}

@Composable
private fun TikTokGlyph(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = w * 0.13f
        // Vertical stem
        drawLine(
            color = Color.White,
            start = Offset(w * 0.56f, h * 0.12f),
            end = Offset(w * 0.56f, h * 0.72f),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        // Top hook / flag
        drawLine(
            color = Color.White,
            start = Offset(w * 0.56f, h * 0.16f),
            end = Offset(w * 0.80f, h * 0.30f),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        // Note head ring
        drawCircle(
            color = Color.White,
            radius = w * 0.20f,
            center = Offset(w * 0.39f, h * 0.72f),
            style = Stroke(width = stroke),
        )
    }
}

@Composable
private fun XTwitterGlyph(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val stroke = size.minDimension * 0.15f
        val pad = stroke * 0.6f
        drawLine(
            color = Color.White,
            start = Offset(pad, pad),
            end = Offset(size.width - pad, size.height - pad),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color.White,
            start = Offset(size.width - pad, pad),
            end = Offset(pad, size.height - pad),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
    }
}
