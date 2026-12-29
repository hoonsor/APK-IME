package tw.hoonsor.ime.app.clipboard

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import tw.hoonsor.log.HLog

/** 從一段文字抓網址。純邏輯，方便 JVM 測試。 */
object ClipUrl {
    /**
     * 規則和語音總控的 ShareText.firstUrl 一致（同一段文字兩邊要抓到同一個網址），另外多擋幾個全形標點。
     * 中文字不當成結尾：有些網址（例如維基百科）路徑裡就有中文。
     */
    private val URL = Regex("""https?://[\p{L}\p{N}\[][^\s<>"'，。、）！？；：」』】》…]*""", RegexOption.IGNORE_CASE)

    /** 第一個 http(s) 網址（去掉句尾標點）；沒有就回傳 null。 */
    fun first(text: String): String? = URL.find(text)?.value?.trimEnd('.', ',', '!', '?', ')', ';', ':')
}

/**
 * 把剪貼簿裡的網址交給「語音總控」的分享畫面（社群 App 只能複製連結、沒有分享鍵時用）。
 * 只開畫面、不送出；要送去哪裡、要不要送由倬在那個畫面按。
 */
object ClipShare {
    private const val TAG = "ClipShare"

    /** 語音總控正式版；LAB 版（.lab）不接。Manifest 的 <queries> 要跟著改。 */
    private const val PACKAGE = "tw.hoonsor.voicehub"
    private const val ACTIVITY = "tw.hoonsor.voicehub.share.ShareActivity"

    /** 開啟分享畫面。成功回傳 null，失敗回傳給使用者看的說明。Log 不記網址。 */
    fun open(context: Context, url: String): String? = try {
        context.startActivity(
            Intent(Intent.ACTION_SEND)
                .setClassName(PACKAGE, ACTIVITY)
                .setType("text/plain")
                .putExtra(Intent.EXTRA_TEXT, url)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
        HLog.i(TAG, "已開啟語音總控分享畫面")
        null
    } catch (e: Exception) {
        // 只記例外類型：ActivityNotFoundException 的訊息會帶 Intent 內容
        val installed = isInstalled(context)
        HLog.w(TAG, "開不了語音總控（已安裝=$installed）：${e.javaClass.simpleName}")
        if (installed) "語音總控開不了，請更新" else "請先安裝語音總控"
    }

    private fun isInstalled(context: Context): Boolean = try {
        context.packageManager.getPackageInfo(PACKAGE, 0)
        true
    } catch (e: PackageManager.NameNotFoundException) {
        false
    }
}
