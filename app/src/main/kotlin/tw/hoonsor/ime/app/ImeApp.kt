package tw.hoonsor.ime.app

import android.app.Application
import tw.hoonsor.backup.AutoBackup
import tw.hoonsor.ime.contracts.Diag
import tw.hoonsor.ime.contracts.DiagSink
import tw.hoonsor.log.HLog

/**
 * v0.10.0 新增的 Application：輸入法服務與設定頁都會先經過這裡。
 *
 * 1. 最先啟動問題排查紀錄（hoonsor-kit android-logkit 的 HLog）。名稱和 ZhuyinBackupSource.appName() 同一套：ZhuyinIME
 *    （目前沒有 LAB 版；日後加 `.lab` applicationId 時自動變 ZhuyinIME-LAB）。
 * 2. 把 core:contracts 的 [Diag] 接到 HLog：feature:voice 等模組只依賴 contracts，不依賴 app。
 * 3. 每日自動備份的紀錄接進同一份 Log，並排每日備份（原本在 ImeService.onCreate 與設定頁，移到這裡）。
 *
 * 穩定優先：這裡任何錯誤都不能讓輸入法起不來，所以全部包起來。
 */
class ImeApp : Application() {

    override fun onCreate() {
        super.onCreate()
        try {
            HLog.init(this, if (packageName.endsWith(".lab")) "ZhuyinIME-LAB" else "ZhuyinIME")
            Diag.sink = DiagSink { level, tag, msg, error -> HLog.log(level, tag, msg, error) }
            AutoBackup.logger = AutoBackup.Logger { HLog.i("Backup", it) }
        } catch (t: Throwable) {
            android.util.Log.e("ImeApp", "log init failed", t)
        }
        // 背景執行緒、吞掉所有錯誤：排程失敗不能影響打字。已排好就不會重排。
        Thread({
            try {
                AutoBackup.ensureScheduled(this)
            } catch (t: Throwable) {
                HLog.e("Backup", "排程每日備份失敗", t)
            }
        }, "auto-backup-schedule").start()
    }
}
