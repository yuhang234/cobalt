package com.hanan_bhatti.cobalt.util

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.hanan_bhatti.cobalt.R
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ChineseLocalizationTest {

    @Test
    fun localesConfigIncludesSimplifiedChineseAndResolvesResources() {
        val previousLocale = Locale.getDefault()
        val baseContext = ApplicationProvider.getApplicationContext<Context>()
        try {
            val supported = AppLanguageManager.supportedLanguageTags(baseContext)
            assertTrue("Expected zh-CN in locales_config.xml", supported.contains("zh-CN"))

            AppLanguageManager.applySelection(baseContext, "zh-CN")
            val zhContext = AppLanguageManager.wrapContextPreservingBase(baseContext, "zh-CN")

            assertEquals("设置", zhContext.getString(R.string.settings_title))
            assertEquals("主页", zhContext.getString(R.string.nav_tab_home))
            assertEquals("取消", zhContext.getString(R.string.trash_cancel))
            assertEquals("应用语言", zhContext.getString(R.string.settings_language))
            assertEquals("回收站", zhContext.getString(R.string.trash_title))
            assertEquals("ZH", AppLanguageManager.badgeCodeForTag("zh-CN"))

            val (code, nativeName) = AppLanguageManager.previewTarget(baseContext, "zh-CN")
            assertEquals("ZH", code)
            assertTrue("Expected Chinese native display name, got: $nativeName", nativeName.contains("中文"))

            val ocrMessages = zhContext.resources.getStringArray(R.array.ocr_loading_messages)
            assertEquals(30, ocrMessages.size)
            val pluralItems = zhContext.resources.getQuantityString(R.plurals.filter_show_items, 5, 5)
            assertEquals("显示 5 项", pluralItems)
        } finally {
            AppLanguageManager.applySelection(baseContext, AppLanguageManager.SYSTEM_LANGUAGE_KEY)
            Locale.setDefault(previousLocale)
        }
    }
}
