package com.xpress.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.xpress.app.i18n.Message
import com.xpress.app.ui.LocalLanguage
import com.xpress.app.ui.components.XPressLogo

@Composable
fun HomeScreen(
    loading: Boolean,
    error: String?,
    onPickVideo: () -> Unit,
    onPickFile: (() -> Unit)?,
    hint: String,
    hintIcon: ImageVector,
    languageMenu: @Composable () -> Unit,
) {
    val language = LocalLanguage.current
    Box(
        Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(Modifier.align(Alignment.TopEnd)) { languageMenu() }
        Column(
            modifier = Modifier.padding(top = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(32.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(112.dp),
            ) {
                Icon(
                    XPressLogo,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(22.dp),
                )
            }
            Spacer(Modifier.height(4.dp))
            Text("XPress", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
            Text(
                language[Message.HOME_DESCRIPTION],
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(20.dp))

            if (loading) {
                CircularProgressIndicator()
                Text(language[Message.READING_VIDEO], color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                Button(onClick = onPickVideo, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                    Icon(Icons.Outlined.VideoLibrary, null)
                    Spacer(Modifier.width(10.dp))
                    Text(language[Message.CHOOSE_VIDEO], style = MaterialTheme.typography.titleMedium)
                }
                if (onPickFile != null) {
                    OutlinedButton(onClick = onPickFile, modifier = Modifier.fillMaxWidth().height(52.dp)) {
                        Icon(Icons.Outlined.FolderOpen, null)
                        Spacer(Modifier.width(10.dp))
                        Text(language[Message.OPEN_FILE])
                    }
                }
            }

            if (error != null) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.WarningAmber, null, tint = MaterialTheme.colorScheme.onErrorContainer)
                        Spacer(Modifier.width(12.dp))
                        Text(error, color = MaterialTheme.colorScheme.onErrorContainer)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    hintIcon, null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    hint,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
