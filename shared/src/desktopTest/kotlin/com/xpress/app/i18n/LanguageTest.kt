package com.xpress.app.i18n

import com.xpress.app.ui.formatBytes
import com.xpress.app.ui.formatTimePrecise
import org.junit.Assert.assertEquals
import org.junit.Test

class LanguageTest {
    @Test
    fun systemUsesRussianOnlyForRussian() {
        assertEquals(AppLanguage.RUSSIAN, LanguagePreference.SYSTEM.resolve("ru"))
        for (language in listOf("en", "de", "uk", null)) {
            assertEquals(AppLanguage.ENGLISH, LanguagePreference.SYSTEM.resolve(language))
        }
    }

    @Test
    fun storedOverridesTakePrecedenceAndMissingPreferencesUseSystem() {
        assertEquals(AppLanguage.ENGLISH, LanguagePreference.fromStored("ENGLISH").resolve("ru"))
        assertEquals(AppLanguage.RUSSIAN, LanguagePreference.fromStored("RUSSIAN").resolve("en"))
        assertEquals(LanguagePreference.SYSTEM, LanguagePreference.fromStored(null))
        assertEquals(LanguagePreference.SYSTEM, LanguagePreference.fromStored("unknown"))
    }

    @Test
    fun numbersFollowTheSelectedLanguage() {
        assertEquals("1.25 MB", AppLanguage.ENGLISH.formatBytes(1_250_000))
        assertEquals("1,25 МБ", AppLanguage.RUSSIAN.formatBytes(1_250_000))
        assertEquals("0:01.2", AppLanguage.ENGLISH.formatTimePrecise(1_200))
        assertEquals("0:01,2", AppLanguage.RUSSIAN.formatTimePrecise(1_200))
        assertEquals("99.5% of limit used · Passes: 2 · 5 s", AppLanguage.ENGLISH.format(Message.RESULT_STATS, 99.5, 2, "5 s"))
    }
}
