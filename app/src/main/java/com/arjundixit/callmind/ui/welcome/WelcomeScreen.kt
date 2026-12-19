package com.arjundixit.callmind.ui.welcome

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arjundixit.callmind.R
import com.arjundixit.callmind.ui.theme.BrandIndigo
import com.arjundixit.callmind.ui.theme.BrandIndigoBright
import com.arjundixit.callmind.ui.theme.CallMindTheme
import kotlin.math.PI
import kotlin.math.sin

/** First screen: the brand mark, the app name and one line on what it does. */
@Composable
fun WelcomeScreen(versionName: String, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val glowAlpha = if (colors.background.luminance() < 0.5f) 0.22f else 0.10f

    // Content rises and fades in once, gently, when the screen opens.
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { shown = true }
    val enter by animateFloatAsState(
        targetValue = if (shown) 1f else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "enter",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .drawBehind {
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(BrandIndigoBright.copy(alpha = glowAlpha), Color.Transparent),
                        center = Offset(size.width / 2f, size.height * 0.42f),
                        radius = size.maxDimension * 0.55f,
                    ),
                )
            }
            .safeDrawingPadding(),
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 32.dp)
                .graphicsLayer {
                    alpha = enter
                    translationY = (1f - enter) * 24.dp.toPx()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ListeningMark(Modifier.size(96.dp))
            Spacer(Modifier.height(32.dp))
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayMedium,
                color = colors.onBackground,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.welcome_tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }

        Text(
            text = stringResource(R.string.welcome_version, versionName),
            style = MaterialTheme.typography.labelMedium,
            color = colors.onSurfaceVariant.copy(alpha = 0.7f),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
                .graphicsLayer { alpha = enter },
        )
    }
}

/** The brand mark: five rounded sound bars on an indigo tile, breathing slowly as if listening. */
@Composable
private fun ListeningMark(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "listening")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(durationMillis = 2600, easing = LinearEasing)),
        label = "phase",
    )
    val barHeights = floatArrayOf(0.30f, 0.52f, 0.74f, 0.52f, 0.30f)

    Canvas(modifier) {
        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(BrandIndigoBright, BrandIndigo),
                start = Offset.Zero,
                end = Offset(size.width, size.height),
            ),
            cornerRadius = CornerRadius(size.minDimension * 0.28f),
        )

        val barWidth = size.width * 0.075f
        val gap = size.width * 0.06f
        val total = barHeights.size * barWidth + (barHeights.size - 1) * gap
        var x = (size.width - total) / 2f
        barHeights.forEachIndexed { i, h ->
            val breathe = 0.84f + 0.16f * sin(phase - i * 0.9f)
            val barHeight = size.height * h * breathe
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(x, (size.height - barHeight) / 2f),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(barWidth / 2f),
            )
            x += barWidth + gap
        }
    }
}

@Preview(name = "Light", showBackground = true, widthDp = 360, heightDp = 760)
@Composable
private fun WelcomeLightPreview() {
    CallMindTheme(darkTheme = false) { WelcomeScreen(versionName = "1.0.1") }
}

@Preview(name = "Dark", showBackground = true, widthDp = 360, heightDp = 760)
@Composable
private fun WelcomeDarkPreview() {
    CallMindTheme(darkTheme = true) { WelcomeScreen(versionName = "1.0.1") }
}
