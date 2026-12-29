package tw.hoonsor.ime.app.clipboard

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ClipUrlTest {

    @Test
    fun `整段就是網址`() {
        assertEquals("https://youtu.be/abc123?si=x_Y-z", ClipUrl.first("https://youtu.be/abc123?si=x_Y-z"))
        assertEquals("http://example.com", ClipUrl.first("http://example.com"))
    }

    @Test
    fun `標題加網址只取網址`() {
        assertEquals("https://www.threads.net/@a/post/B1", ClipUrl.first("這篇好看\nhttps://www.threads.net/@a/post/B1\n快來看"))
    }

    @Test
    fun `多個網址取第一個`() {
        assertEquals("https://a.com/1", ClipUrl.first("https://a.com/1 https://b.com/2"))
    }

    @Test
    fun `去掉緊接的標點`() {
        assertEquals("https://a.com/x", ClipUrl.first("看 https://a.com/x. 謝謝"))
        assertEquals("https://a.com/x", ClipUrl.first("（https://a.com/x）"))
        assertEquals("https://a.com/x", ClipUrl.first("(https://a.com/x)"))
        assertEquals("https://a.com/x", ClipUrl.first("https://a.com/x，複製本條訊息"))
        assertEquals("https://a.com/x", ClipUrl.first("「https://a.com/x」！"))
        assertEquals("https://a.com/x", ClipUrl.first("<a href=\"https://a.com/x\">"))
    }

    @Test
    fun `保留網址裡的中文和錨點`() {
        assertEquals("https://zh.wikipedia.org/wiki/台灣#歷史", ClipUrl.first("https://zh.wikipedia.org/wiki/台灣#歷史"))
    }

    @Test
    fun `大小寫不拘`() {
        assertEquals("HTTPS://A.com/X", ClipUrl.first("HTTPS://A.com/X"))
    }

    @Test
    fun `沒有 http 網址就是 null`() {
        assertNull(ClipUrl.first(""))
        assertNull(ClipUrl.first("今天天氣很好"))
        assertNull(ClipUrl.first("www.example.com"))
        assertNull(ClipUrl.first("ftp://a.com/x"))
        assertNull(ClipUrl.first("intent://a.com/x"))
        assertNull(ClipUrl.first("https:// 後面沒有東西"))
        assertNull(ClipUrl.first("https://..."))
    }
}
