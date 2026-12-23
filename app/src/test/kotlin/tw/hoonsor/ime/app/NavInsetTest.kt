package tw.hoonsor.ime.app

import org.junit.Assert.assertEquals
import org.junit.Test

class NavInsetTest {

    private val max = 252 // 96dp @ 2.625

    @Test
    fun `初始高度優先用視窗回報的值`() {
        assertEquals(72, NavInset.initial(fromWindow = 72, remembered = 60, maxPx = max))
    }

    @Test
    fun `視窗回報 0 時用上次記住的值`() {
        assertEquals(60, NavInset.initial(fromWindow = 0, remembered = 60, maxPx = max))
    }

    @Test
    fun `兩個都沒有就是 0`() {
        assertEquals(0, NavInset.initial(fromWindow = 0, remembered = 0, maxPx = max))
    }

    @Test
    fun `超過上限或負數的壞值不採用`() {
        assertEquals(0, NavInset.initial(fromWindow = 0, remembered = 5000, maxPx = max))
        assertEquals(0, NavInset.initial(fromWindow = 9999, remembered = 60, maxPx = max))
        assertEquals(0, NavInset.initial(fromWindow = 0, remembered = -3, maxPx = max))
    }

    @Test
    fun `剛建立時收到 0 不覆蓋已知高度`() {
        assertEquals(72, NavInset.resolve(current = 72, incoming = 0, sinceCreateMs = 30))
        assertEquals(72, NavInset.resolve(current = 72, incoming = 0, sinceCreateMs = NavInset.GRACE_MS - 1))
    }

    @Test
    fun `過了剛建立的時間 0 照樣套用`() {
        assertEquals(0, NavInset.resolve(current = 72, incoming = 0, sinceCreateMs = NavInset.GRACE_MS))
        assertEquals(0, NavInset.resolve(current = 72, incoming = 0, sinceCreateMs = 60_000))
    }

    @Test
    fun `非 0 的新高度隨時套用`() {
        assertEquals(126, NavInset.resolve(current = 72, incoming = 126, sinceCreateMs = 10))
        assertEquals(72, NavInset.resolve(current = 0, incoming = 72, sinceCreateMs = 10))
        assertEquals(48, NavInset.resolve(current = 72, incoming = 48, sinceCreateMs = 99_999))
    }

    @Test
    fun `原本就是 0 時收到 0 維持 0，負數當成 0`() {
        assertEquals(0, NavInset.resolve(current = 0, incoming = 0, sinceCreateMs = 10))
        assertEquals(0, NavInset.resolve(current = 0, incoming = -5, sinceCreateMs = 10))
    }
}
