package tw.hoonsor.ime.app

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test
import tw.hoonsor.ime.contracts.Diag
import tw.hoonsor.ime.contracts.DiagSink

/** core:contracts 的 Diag：app 注入的 sink 收得到；sink 出錯或沒設定時絕不拋例外（不能影響打字） */
class DiagTest {
    @After fun reset() { Diag.sink = null }

    @Test fun forwardsLevelTagMessageAndError() {
        val got = ArrayList<String>()
        Diag.sink = DiagSink { level, tag, msg, error -> got += "$level|$tag|$msg|${error?.message}" }
        Diag.i("Voice", "語音開始")
        Diag.w("Voice", "潤飾失敗", IllegalStateException("x"))
        Diag.e("Recorder", "錄音錯誤")
        assertEquals(listOf("I|Voice|語音開始|null", "W|Voice|潤飾失敗|x", "E|Recorder|錄音錯誤|null"), got)
    }

    @Test fun noSinkAndThrowingSinkAreSilent() {
        Diag.sink = null
        Diag.e("t", "沒有 sink")
        Diag.sink = DiagSink { _, _, _, _ -> throw RuntimeException("boom") }
        Diag.e("t", "sink 丟例外")
    }
}
