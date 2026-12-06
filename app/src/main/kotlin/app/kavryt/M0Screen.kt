package app.kavryt

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

// Écran provisoire de l'étape M0.
//
// Les jetons ci-dessous sont ceux du dossier de conception (section 6.2, thème sombre).
// À l'étape M1 ils migrent vers :core:designsystem et ce fichier disparaît.
private val TokenBg = Color(0xFF07080C)
private val TokenSurface = Color(0xFF0E1017)
private val TokenSurfaceHigh = Color(0xFF161A25)
private val TokenText = Color(0xFFF4F7FF)
private val TokenTextMuted = Color(0xFFA9B2C7)
private val TokenRed = Color(0xFFD7263D)
private val TokenFir = Color(0xFF14694B)
private val TokenFirText = Color(0xFF4ADE9A)
private val TokenIce = Color(0xFF8FD8FF)
private val TokenOutline = Color(0xFF2A3042)

private val M0ColorScheme = darkColorScheme(
    primary = TokenRed,
    onPrimary = Color.White,
    secondary = TokenFir,
    onSecondary = Color.White,
    tertiary = TokenIce,
    background = TokenBg,
    onBackground = TokenText,
    surface = TokenSurface,
    onSurface = TokenText,
    surfaceVariant = TokenSurfaceHigh,
    onSurfaceVariant = TokenTextMuted,
    outline = TokenOutline,
)

@Composable
fun M0Theme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = M0ColorScheme, content = content)
}

@Composable
fun M0Screen(versionName: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = listOf(TokenBg, TokenSurface))),
    ) {
        SnowDots(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = stringResource(R.string.app_name),
                color = TokenText,
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 8.sp,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(R.string.edition_christmas),
                color = TokenIce,
                fontSize = 16.sp,
                letterSpacing = 3.sp,
                textAlign = TextAlign.Center,
            )
            PaletteDots()
            StatusCard(versionName = versionName)
        }
    }
}

@Composable
private fun PaletteDots() {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        listOf(TokenRed, TokenFir, TokenText, TokenIce).forEach { dotColor ->
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .background(dotColor, CircleShape),
            )
        }
    }
}

@Composable
private fun StatusCard(versionName: String) {
    Surface(
        modifier = Modifier
            .padding(top = 12.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = TokenSurfaceHigh,
        border = BorderStroke(1.dp, TokenOutline),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(R.string.m0_title),
                color = TokenFirText,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = stringResource(R.string.m0_body),
                color = TokenTextMuted,
                fontSize = 15.sp,
                lineHeight = 22.sp,
            )
            Text(
                text = stringResource(R.string.m0_version, versionName),
                color = TokenText,
                fontSize = 14.sp,
            )
        }
    }
}

/** Flocons fixes et discrets (décor statique : aucune animation avant le registre de mouvement de M1). */
@Composable
private fun SnowDots(modifier: Modifier = Modifier, count: Int = 42) {
    val flakes = remember(count) {
        val random = Random(2026)
        List(count) {
            Flake(
                x = random.nextFloat(),
                y = random.nextFloat(),
                radius = 1.2f + random.nextFloat() * 2.4f,
                alpha = 0.25f + random.nextFloat() * 0.5f,
            )
        }
    }
    Canvas(modifier = modifier) {
        flakes.forEach { flake ->
            drawCircle(
                color = TokenText.copy(alpha = flake.alpha),
                radius = flake.radius.dp.toPx(),
                center = Offset(flake.x * size.width, flake.y * size.height),
            )
        }
    }
}

private data class Flake(val x: Float, val y: Float, val radius: Float, val alpha: Float)

@Preview(showBackground = true, backgroundColor = 0xFF07080C)
@Composable
private fun M0ScreenPreview() {
    M0Theme {
        M0Screen(versionName = "1.0.0-m0")
    }
}
