package tw.hoonsor.ime.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import tw.hoonsor.ime.app.settings.DictionaryCsv

class HashTagsTest {

    private val words = listOf("abc@gmail.com", "#新專案", "#開工", "#新功能", "#APP", "C#")

    @Test
    fun `輸入井號列出所有井號詞，不含其他英文詞`() {
        assertEquals(listOf("#新專案", "#開工", "#新功能", "#APP"), HashTags.suggest(words, "#"))
        assertEquals(HashTags.suggest(words, "#"), HashTags.suggest(words, "＃"))
    }

    @Test
    fun `繼續打字會篩選，英文不分大小寫，打完就不再建議自己`() {
        assertEquals(listOf("#新專案", "#新功能"), HashTags.suggest(words, "#新"))
        assertEquals(listOf("#APP"), HashTags.suggest(words, "#a"))
        assertEquals(emptyList<String>(), HashTags.suggest(words, "#開工"))
        assertEquals(emptyList<String>(), HashTags.suggest(words, "新"))
        assertEquals(emptyList<String>(), HashTags.suggest(words, ""))
    }

    @Test
    fun `存檔前統一成半形，空格與只有井號的不收`() {
        assertEquals("#新專案", HashTags.normalize(" ＃新專案 "))
        assertNull(HashTags.normalize("#"))
        assertNull(HashTags.normalize("##"))
        assertNull(HashTags.normalize("#新 專案"))
        assertNull(HashTags.normalize("新專案"))
    }

    @Test
    fun `標點或太長就結束井號詞`() {
        assertTrue(HashTags.continues("#", "新"))
        assertTrue(HashTags.continues("#新", "專案"))
        assertTrue(HashTags.continues("#a", "-"))
        assertFalse(HashTags.continues("#新", "，"))
        assertFalse(HashTags.continues("新", "專"))
        assertFalse(HashTags.continues("#" + "字".repeat(HashTags.MAX_TYPING - 1), "字"))
    }

    @Test
    fun `CSV 匯出匯入保留井號詞，填成中文詞也不要求注音`() {
        val d = DictionaryCsv.Data(emptyList(), listOf("#新專案"), emptyList(), emptyList())
        assertEquals(listOf("#新專案"), DictionaryCsv.parse(DictionaryCsv.decode(DictionaryCsv.export(d))).data.words)
        val r = DictionaryCsv.parse("類型,內容,注音,使用次數\r\n中文詞,#開工,,\r\n")
        assertEquals(listOf("#開工"), r.data.words)
        assertTrue(r.pending.isEmpty() && r.errors.isEmpty())
    }
}
