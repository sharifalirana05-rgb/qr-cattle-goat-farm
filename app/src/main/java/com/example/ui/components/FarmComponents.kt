package com.example.ui.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.ForestDeep
import com.example.ui.theme.EmeraldPrimary
import java.net.URLEncoder
import java.text.NumberFormat
import java.util.Locale

fun formatPkr(amount: Long): String {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    return "PKR ${formatter.format(amount)}"
}

@Composable
fun AsyncDrawableImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(drawableRes)
    } else {
        null
    }
    AsyncImage(
        model = drawableRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier,
    )
}

@Composable
fun FarmBrandCrest(
    size: Dp = 56.dp,
    borderColor: Color = Color.White.copy(alpha = 0.85f),
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color.White)
            .border(BorderStroke(2.dp, borderColor), CircleShape)
            .padding(2.dp),
        contentAlignment = Alignment.Center,
    ) {
        AsyncDrawableImage(
            drawableRes = R.drawable.app_icon_fg,
            contentDescription = stringResource(R.string.farm_logo_content_desc),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(size)
                .clip(CircleShape),
        )
    }
}

@Composable
fun FarmScreenTopBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    accentBrush: Brush = Brush.horizontalGradient(listOf(ForestDeep, EmeraldPrimary)),
    trailingAction: @Composable (() -> Unit)? = null,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.Transparent,
        shadowElevation = 4.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(accentBrush)
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("top_bar_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.back_content_desc),
                    tint = Color.White,
                )
            }
            Spacer(Modifier.width(4.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f),
                    )
                }
            }
            if (trailingAction != null) {
                trailingAction()
            }
        }
    }
}

fun openPhoneDialer(context: Context, phoneNumber: String, onError: (String) -> Unit) {
    val clean = phoneNumber.replace(" ", "").trim()
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$clean"))
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        onError("No phone dialer app available on this device.")
    }
}

fun openWhatsAppChat(
    context: Context,
    phoneNumber: String,
    message: String,
    onError: (String) -> Unit,
) {
    val digitsOnly = phoneNumber.filter { it.isDigit() }
    val normalized = when {
        digitsOnly.startsWith("0") && digitsOnly.length == 11 -> "92${digitsOnly.drop(1)}"
        digitsOnly.isNotEmpty() -> digitsOnly
        else -> ""
    }
    if (normalized.isEmpty()) {
        onError("Invalid WhatsApp phone number.")
        return
    }
    val encoded = URLEncoder.encode(message, "UTF-8")
    val uri = Uri.parse("https://wa.me/$normalized?text=$encoded")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        onError("WhatsApp or browser is not installed on this device.")
    }
}

fun openExternalUrl(
    context: Context,
    url: String,
    onError: (String) -> Unit,
) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        onError("No app or browser available to open this link.")
    }
}
