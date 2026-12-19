package com.arjundixit.callmind.ui.welcome

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.arjundixit.callmind.ui.theme.CallMindTheme
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** Draws the welcome screen in light and dark, the way a typical phone shows it. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-xhdpi")
class WelcomeScreenshotTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun welcomeLight() = capture(darkTheme = false, name = "welcome_light")

    @Test
    fun welcomeDark() = capture(darkTheme = true, name = "welcome_dark")

    private fun capture(darkTheme: Boolean, name: String) {
        compose.mainClock.autoAdvance = false
        compose.setContent {
            CallMindTheme(darkTheme = darkTheme) { WelcomeScreen(versionName = "1.0.1") }
        }
        compose.mainClock.advanceTimeBy(1_500) // let the entrance animation finish
        compose.onRoot().captureRoboImage("src/test/screenshots/$name.png")
    }
}
