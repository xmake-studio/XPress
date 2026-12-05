package com.xpress.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import com.xpress.app.i18n.LanguagePreference
import com.xpress.app.i18n.Message
import com.xpress.app.ui.LocalLanguage

@Composable
fun LanguageMenu(current: LanguagePreference, onSelect: (LanguagePreference) -> Unit) {
    val language = LocalLanguage.current
    var open by remember { mutableStateOf(false) }
    Box {
        IconButton(onClick = { open = true }) {
            Icon(Icons.Outlined.Language, language[Message.LANGUAGE])
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            LanguagePreference.entries.forEach { preference ->
                val label = when (preference) {
                    LanguagePreference.SYSTEM -> language[Message.SYSTEM_LANGUAGE]
                    LanguagePreference.ENGLISH -> "English"
                    LanguagePreference.RUSSIAN -> "Русский"
                }
                DropdownMenuItem(
                    text = { Text(label) },
                    trailingIcon = { if (preference == current) Icon(Icons.Outlined.Check, null) },
                    modifier = Modifier.semantics { selected = preference == current },
                    onClick = {
                        open = false
                        onSelect(preference)
                    },
                )
            }
        }
    }
}
