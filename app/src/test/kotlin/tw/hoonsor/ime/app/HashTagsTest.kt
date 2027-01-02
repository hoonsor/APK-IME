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
    fun `用過的井號詞排到最前面，其他順序不變`() {
        val set = LinkedHashSet(words)
        assertTrue(HashTags.promote(set, "#新功能"))
        assertEquals(listOf("#新功能", "#新專案", "#開工", "#APP"), HashTags.suggest(set.toList(), "#"))
        assertTrue(HashTags.promote(set, "＃app"))   // 全形＃、大小寫不同也算同一個
        assertEquals(listOf("#APP", "#新功能", "#新專案", "#開工"), HashTags.suggest(set.toList(), "#"))
        assertEquals(listOf("#新功能", "#新專案"), HashTags.suggest(set.toList(), "#新"))
        assertEquals(words.toSet(), set)   // 沒有多也沒有少
    }

    @Test
    fun `已在最前面、不在字典或不是井號詞時不動`() {
        val set = LinkedHashSet(words)
        for (w in listOf("#沒有", "abc@gmail.com", "#", "")) assertFalse(HashTags.promote(set, w))
        HashTags.promote(set, "#開工")
        assertFalse(HashTags.promote(set, "#開工"))
        assertFalse(HashTags.promote(LinkedHashSet(), "#開工"))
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
