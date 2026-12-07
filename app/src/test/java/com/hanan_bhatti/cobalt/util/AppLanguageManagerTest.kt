package com.hanan_bhatti.cobalt.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppLanguageManagerTest {

    @Test
    fun systemSelectionMatchesTurkishAndBrazilianPortugueseOrFallsBackToEnglish() {
        val supported = listOf("en", "pt-BR", "tr", "zh-CN")

        val exactBr = AppLanguageManager.resolveLanguageSelection("system", listOf("pt-BR"), supported)
        assertEquals("system", exactBr.selectedKey)
        assertEquals("pt-BR", exactBr.effectiveTag)
        assertTrue(exactBr.systemLanguageSupported)

        val basePt = AppLanguageManager.resolveLanguageSelection("system", listOf("pt-PT", "en-US"), supported)
        assertEquals("pt-BR", basePt.effectiveTag)
        assertTrue(basePt.systemLanguageSupported)

        val turkishRegional = AppLanguageManager.resolveLanguageSelection("system", listOf("tr-TR"), supported)
        assertEquals("tr", turkishRegional.effectiveTag)
        assertTrue(turkishRegional.systemLanguageSupported)

        val chineseHans = AppLanguageManager.resolveLanguageSelection("system", listOf("zh-Hans-CN", "en-US"), supported)
        assertEquals("zh-CN", chineseHans.effectiveTag)
        assertTrue(chineseHans.systemLanguageSupported)

        val chineseBase = AppLanguageManager.resolveLanguageSelection("system", listOf("zh"), supported)
        assertEquals("zh-CN", chineseBase.effectiveTag)
        assertTrue(chineseBase.systemLanguageSupported)

        val unsupported = AppLanguageManager.resolveLanguageSelection("system", listOf("fr-FR"), supported)
        assertEquals("system", unsupported.selectedKey)
        assertEquals("en", unsupported.effectiveTag)
        assertEquals("fr-FR", unsupported.systemLanguageTag)
        assertFalse(unsupported.systemLanguageSupported)
    }

    @Test
    fun explicitSelectionUsesSupportedLanguageOrFallsBackToEnglish() {
        val supported = listOf("en", "pt-BR", "tr", "zh-CN")

        val explicitTr = AppLanguageManager.resolveLanguageSelection("tr", listOf("en-US"), supported)
        assertEquals("tr", explicitTr.selectedKey)
        assertEquals("tr", explicitTr.effectiveTag)

        val explicitPtBr = AppLanguageManager.resolveLanguageSelection("pt-BR", listOf("en-US"), supported)
        assertEquals("pt-BR", explicitPtBr.selectedKey)
        assertEquals("pt-BR", explicitPtBr.effectiveTag)

        val explicitZhCn = AppLanguageManager.resolveLanguageSelection("zh-CN", listOf("en-US"), supported)
        assertEquals("zh-CN", explicitZhCn.selectedKey)
        assertEquals("zh-CN", explicitZhCn.effectiveTag)

        val unknown = AppLanguageManager.resolveLanguageSelection("ja", listOf("tr-TR"), supported)
        assertEquals("en", unknown.selectedKey)
        assertEquals("en", unknown.effectiveTag)
    }
}
