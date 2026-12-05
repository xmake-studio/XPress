package com.xpress.app.ui

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.xpress.app.i18n.Message

actual object PlatformText {
    actual val saving = Message.SAVING
    actual val keepsRunning = Message.DESKTOP_BACKGROUND
    actual val savedTo = Message.SAVED_TO_FOLDER
}

@Composable
actual fun PlatformBackHandler(onBack: () -> Unit) = Unit

actual fun Modifier.excludeSystemGestures(): Modifier = this

@Composable
actual fun platformColorScheme(dark: Boolean): ColorScheme? = null
