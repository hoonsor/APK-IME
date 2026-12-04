package tw.hoonsor.ime.contracts

/**
 * 問題排查紀錄的跨模組入口（v0.10.0）。
 *
 * 實際寫檔與匯出在 app 模組的 HLog（hoonsor-kit android-logkit）；其他模組（feature:voice 等）只依賴這個介面，
 * 不依賴 app。app 在 Application.onCreate 設定 [Diag.sink]；沒設定時（例如 voice-sandbox、單元測試）什麼都不做。
 *
 * 規則：只記狀態、長度、次數、錯誤碼，**絕不記使用者輸入或辨識出來的文字內容**。
 * 任何例外都在這裡吞掉：記錄失敗不能影響打字或語音。
 */
fun interface DiagSink {
    /** level：'I'、'W'、'E' */
    fun log(level: Char, tag: String, msg: String, error: Throwable?)
}

object Diag {
    @Volatile
    var sink: DiagSink? = null

    fun i(tag: String, msg: String) = emit('I', tag, msg, null)

    fun w(tag: String, msg: String, error: Throwable? = null) = emit('W', tag, msg, error)

    fun e(tag: String, msg: String, error: Throwable? = null) = emit('E', tag, msg, error)

    private fun emit(level: Char, tag: String, msg: String, error: Throwable?) {
        val s = sink ?: return
        try {
            s.log(level, tag, msg, error)
        } catch (_: Throwable) {
        }
    }
}
