package tw.hoonsor.ime.app

/**
 * 鍵盤底下讓出手勢列（導覽列）的高度怎麼決定。純邏輯，方便 JVM 測試。
 *
 * 背景（v0.12.1）：墊片原本建立時高度是 0，等系統送來 insets 才撐高；
 * 鍵盤畫面剛建立時（輸入法被系統關掉後重開、旋轉、改設定）最下面一列會先被手勢列蓋住，
 * 之後整個鍵盤再長高一次，看起來就是「閃一下」。
 */
object NavInset {
    /** 剛建立的這段時間內，系統送來的 0 視為「還沒準備好」，不覆蓋已知的高度。 */
    const val GRACE_MS = 2000L

    /**
     * 建立鍵盤畫面時的初始高度：先用視窗目前回報的導覽列高度，拿不到（0）就用上次記住的值。
     * [maxPx] 是合理上限，擋掉壞掉的紀錄（鍵盤絕不能因為一個壞值被推到畫面外）。
     */
    fun initial(fromWindow: Int, remembered: Int, maxPx: Int): Int {
        val v = if (fromWindow > 0) fromWindow else remembered
        return if (v in 1..maxPx) v else 0
    }

    /**
     * 系統送來新的高度時要套用多少。
     * 剛建立（[sinceCreateMs] 小於 [GRACE_MS]）時收到 0、而且已經有已知高度，就維持原值；其他情況照系統給的。
     */
    fun resolve(current: Int, incoming: Int, sinceCreateMs: Long): Int {
        val v = incoming.coerceAtLeast(0)
        if (v == 0 && current > 0 && sinceCreateMs in 0 until GRACE_MS) return current
        return v
    }
}
