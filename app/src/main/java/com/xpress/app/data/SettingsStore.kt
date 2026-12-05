package com.xpress.app.data

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import androidx.core.content.edit
import com.xpress.app.engine.CompressSettings
import com.xpress.app.i18n.LanguagePreference

/** Remembers the last used settings between launches. */
class SettingsStore(context: Context) {

    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    var languagePreference: LanguagePreference
        get() = LanguagePreference.fromStored(prefs.getString("language", null))
        set(value) = prefs.edit { putString("language", value.name) }

    fun load(): CompressSettings {
        val d = CompressSettings()
        return CompressSettings(
            mode = enumOr(prefs.getString("mode", null), d.mode),
            targetSizeMb = prefs.getFloat("targetSizeMb", d.targetSizeMb.toFloat()).toDouble(),
            videoBitrateKbps = prefs.getInt("videoBitrateKbps", d.videoBitrateKbps),
            quality = prefs.getInt("quality", d.quality),
            codec = enumOr(prefs.getString("codec", null), d.codec),
            resolution = prefs.getInt("resolution", d.resolution),
            fps = prefs.getInt("fps", d.fps),
            audioKbps = prefs.getInt("audioKbps", d.audioKbps),
            speed = enumOr(prefs.getString("speed", null), d.speed),
        )
    }

    fun save(s: CompressSettings) = prefs.edit {
        putString("mode", s.mode.name)
        putFloat("targetSizeMb", s.targetSizeMb.toFloat())
        putInt("videoBitrateKbps", s.videoBitrateKbps)
        putInt("quality", s.quality)
        putString("codec", s.codec.name)
        putInt("resolution", s.resolution)
        putInt("fps", s.fps)
        putInt("audioKbps", s.audioKbps)
        putString("speed", s.speed.name)
    }

    private inline fun <reified T : Enum<T>> enumOr(name: String?, default: T): T =
        name?.let { n -> enumValues<T>().firstOrNull { it.name == n } } ?: default
}

fun Context.systemLanguage(): String? {
    val locales = if (Build.VERSION.SDK_INT >= 33) {
        getSystemService(LocaleManager::class.java).systemLocales
    } else {
        resources.configuration.locales
    }
    return locales[0]?.language
}
