package tw.hoonsor.ime.app

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import tw.hoonsor.log.HLog

/**
 * 輸入法服務：只負責把系統事件轉給 [ImeController]。
 */
class ImeService : InputMethodService() {

    private lateinit var controller: ImeController

    /**
     * 安全網：任何單一功能出錯只記錄並提示，不讓整個輸入法當掉（穩定優先）。
     * 錯誤寫進問題排查紀錄（設定頁 7. 匯出），Logcat 也看得到（tag「H/ImeService」）。
     */
    private inline fun safe(where: String, block: () -> Unit) {
        try {
            block()
        } catch (e: Exception) {
            HLog.e(TAG, "error in $where", e)
            Toast.makeText(this, "倬注音發生錯誤（$where）：${e.javaClass.simpleName}", Toast.LENGTH_SHORT).show()
        }
    }

    /** 上一次記錄的輸入框（套件＋inputType）；同一個輸入框反覆 focus 不重複記，免得 Log 被洗掉 */
    private var lastInputKey: String? = null
    private var startLogged = false

    override fun onCreate() {
        super.onCreate()
        HLog.i(TAG, "onCreate")
        controller = ImeController(this)
        controller.loadAsync()
        // 每日自動備份的排程與 HLog 初始化在 ImeApp（v0.10.0 新增的 Application）
    }

    /** 只記套件名與 inputType（輸入框種類），不記任何文字 */
    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        val key = "${attribute?.packageName}|${attribute?.inputType}"
        if (key != lastInputKey) {
            lastInputKey = key
            startLogged = true
            HLog.i(TAG, "onStartInput：${attribute?.packageName}，inputType=0x${Integer.toHexString(attribute?.inputType ?: 0)}" +
                if (restarting) "（restarting）" else "")
        }
    }

    override fun onFinishInput() {
        if (startLogged) {
            startLogged = false
            HLog.i(TAG, "onFinishInput")
        }
        super.onFinishInput()
    }

    override fun onCreateInputView(): View = controller.createView()

    /** 不使用橫向全螢幕的擷取模式，維持與直向相同的鍵盤。 */
    override fun onEvaluateFullscreenMode(): Boolean = false

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        safe("onStartInputView") { controller.onStartInputView(info) }
    }

    override fun onFinishInputView(finishingInput: Boolean) {
        safe("onFinishInputView") { controller.onFinishInputView() }
        super.onFinishInputView(finishingInput)
    }

    override fun onUpdateSelection(
        oldSelStart: Int, oldSelEnd: Int, newSelStart: Int, newSelEnd: Int,
        candidatesStart: Int, candidatesEnd: Int,
    ) {
        super.onUpdateSelection(oldSelStart, oldSelEnd, newSelStart, newSelEnd, candidatesStart, candidatesEnd)
        safe("onUpdateSelection") { controller.onSelectionChanged(newSelStart, newSelEnd) }
    }

    override fun onComputeInsets(outInsets: Insets) {
        super.onComputeInsets(outInsets)
        safe("onComputeInsets") { controller.adjustInsets(outInsets) }
    }

    override fun onDestroy() {
        HLog.i(TAG, "onDestroy")
        safe("onDestroy") { controller.release() }
        super.onDestroy()
    }

    companion object {
        private const val TAG = "ImeService"
    }
}
