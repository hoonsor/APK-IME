# 倬注音（APK-IME）— 專案狀態

> 目前版本：v0.14.1（分支 `feat/hash-tags-recent`，待倬同意合併與發版；正式版最新是 v0.14.0） ｜ 最後更新：2027/01/02
> 專案規則與架構見 `AGENTS.md`；每日開發細節見 `docs/STATUS_ZHUYIN.md`。

## 📌 專案概述
個人自用的 Android 輸入法：超注音式簡拼注音鍵盤，加上 Typeless 等級的 AI 語音輸入與 AI 改寫，兩者共用同一份個人詞庫。側載 debug APK 使用（OPPO Reno 14F），穩定性第一。

## 🚀 發布與手機端更新
- 發新版：改 `app/build.gradle.kts` 的 `versionCode`／`versionName` → 在「版本歷程」表格最上面新增 `| vX.Y.Z | … |` 一列（「變更內容」「為什麼」會成為 Release 更新說明）→ 推送 main 與同名 `vX.Y.Z` tag。CI 會檢查 tag 與 versionName 一致、跑單元測試、編譯並發布 `HoonsorIME-vX.Y.Z.apk`。
- 推送 main 會自動更新 `latest` 預先發行版（測試用，App 內更新與 Obtainium 不會追它）。
- 手機端：App 內更新（每天第一次開設定頁自動檢查、設定頁「6. App 更新」手動檢查）或 Obtainium（來源 `https://github.com/hoonsor/APK-IME`，不要勾 prereleases）。詳細步驟見 README「7. 手機端更新」。
- 簽章：共用金鑰 `hoonsor-release.jks`，Secrets 已寫入（2026/10/18）。憑證 SHA-256 `514ec00eea070dd3e67b4f6a0c722c9c779497bb0797e7a3446fcca4e4548825`。
- 第一次從 debug 版換成正式簽章版：先匯出字典、記下 API key → 解除安裝 → 安裝正式版 → 匯入字典、重貼 API key（只需一次）。

## ✅ 任務進度
- [x] 系統詞庫轉換與簡拼引擎（2026/10/09）
- [x] 可安裝的鍵盤 App：自繪鍵盤、扇子、標點手勢、候選列、編輯面板（2026/10/09）
- [x] 實機回饋 14 項：剪貼簿、字典編輯、繁簡、常用短語、撥號數字鍵盤、大寫鎖定（2026/10/10）
- [x] 語音輸入、AI 潤飾、AI 模型設定（Groq／MiniMax／OpenAI，各用途備援）（2026/10/10）
- [x] 英文詞加入字典不中斷、候選字放大（2026/10/11）
- [x] 編輯面板選取判斷、AI 全文改寫、候選列提示與上下滑、成對符號、語音面板版面（2026/10/11）
- [x] 符號表擴充與翻頁、備用 API key、額度用完提醒（2026/10/11）
- [x] 推上 GitHub（hoonsor/APK-IME）、README、CLAUDE.md、PROJECT_STATUS.md 版本歷程（2026/10/11）
- [x] 半形符號第一頁重排、字典匯出／分享／匯入（2026/10/12）
- [x] 補齊交接文件：AGENTS.md、README 使用說明、DESIGN.md、AGENT_API.md、agent-manifest.json（2026/10/13）
- [x] 四符號鍵：注音「。」鍵、英文「,」「.」鍵改為四符號手勢鍵，英文空白鍵縮窄（2026/10/25）
- [x] 空白鍵改為四符號鍵、設定頁可自訂六顆四符號鍵（2026/11/02）
- [ ] Hoonsor Agent API v1 實作（目前只有規劃，見 `docs/AGENT_API.md`）
- [x] 共用簽章、GitHub Actions 自動編譯（tag → Release、main → latest）、App 內更新（2026/10/18）
- [x] 每日自動備份 zip 到 Documents/HoonsorBackup/ZhuyinIME/（共用模組 android-auto-backup）＋從備份檔還原（2026/11/10）
- [x] 自動備份可自選資料夾、問題排查紀錄（匯出 Log）（v0.10.0，2026/12/05，android-auto-backup 1.1.0＋android-logkit 1.0.0；待實機驗證）
- [x] v0.11.0：android-logkit 升 1.1.0，問題排查紀錄加「傳給 Claude」按鈕、上傳狀態與資料夾、「自動傳給 Claude」開關；沒有語音動作（Agent API 尚未實作）（2026/12/06）
- [x] v0.12.0：android-auto-backup 升 1.2.0，桌面儀表板可一鍵叫輸入法備份（2026/12/19；待實機驗證）
- [ ] 流程標準補齊：健康檢查頁、LAB 版
- [ ] 聯絡人匯入（FEATURES D3；權限已宣告、功能未實作）

## 🧪 待實機驗證
- [ ] # 詞（v0.14.0；模擬器已驗過注音與英文鍵盤）：在 LINE、Claude App 輸入 # 是否跳出、點選後是否正確取代
- [ ] 鍵盤跳出來時底部閃一下（v0.12.1）：裝 v0.12.1 後照平常用一兩天，尤其是手機放一陣子沒用、再到 LINE 等 App 點輸入框的第一次。成功＝鍵盤一出現最下面一列就完整，不再有 1～2 秒被蓋住後跳一下。**還是會閃的話**：當下到倬注音設定頁「7. 問題排查紀錄」按「傳給 Claude」，再跟 AI 說 `#抓Log`；Log 裡 `createView：navSpacer 初始高度 …px（視窗 …px、上次 …px）` 與 `insets：底部 …px → …px（createView 後 … ms）` 兩種紀錄會說明當下發生什麼（模擬器重現不出停留 1～2 秒，原因要靠這份實機 Log 確認）
- [ ] 傳給 Claude（v0.11.0）：設定頁 7.「傳給 Claude」→ 顯示「已存成 ZhuyinIME-log-….txt」，備份資料夾（預設 `Documents/HoonsorBackup/ZhuyinIME/`）出現該檔，Dropsync 同步到 Dropbox 後電腦看得到；按鈕下方「上次上傳…／上傳到…」更新；關掉「自動傳給 Claude」後隔天不再自動出現新檔
- [ ] 自選備份資料夾（v0.10.0）：設定頁「選擇備份資料夾…」實際選一個資料夾（模擬器選資料夾會讓 System UI ANR，只能實機）→ 下方顯示「自選資料夾：…」→「立即備份」後 zip 出現在該資料夾；「改回預設資料夾」後回到 `Documents/HoonsorBackup/ZhuyinIME/`
- [ ] 問題排查紀錄（v0.10.0）：設定頁 7.「存成檔案…」選位置存檔、「分享 Log」分享到 LINE／雲端硬碟；打開檔案確認有 onCreate／onStartInput、語音開始／辨識完成（字數與模型）／語音結束，而且**沒有任何打的字或語音內容**
- [ ] 鍵盤在 v0.10.0 照常啟動（Application 新增後，輸入法第一次叫出來的速度沒有變慢）
- [ ] 每日自動備份（v0.9.0）：設定頁「立即備份」後 `Documents/HoonsorBackup/ZhuyinIME/` 出現 `ZhuyinIME-日期-時間.zip`；Dropsync 有同步到 Dropbox；隔天沒開設定頁也有自動備份（ColorOS 可能延後）；超過 7 份會刪最舊的；內容沒變不另存
- [ ] 從自動備份檔還原（v0.9.0）：選 zip → 確認對話框筆數正確 → 字典、鍵盤設定、AI 模型設定都回來；API key 與剪貼簿不受影響；「復原上次匯入前的字典」能反悔
- [ ] 錄音與真實 API 呼叫；靜音門檻 `SILENCE_RMS = 0.008` 校正（Logcat tag `VoiceController` 會印 peakRms／voicedFrames，不含文字）
- [ ] MiniMax-M3 延遲（文字 AI）；語音潤飾改用 Groq 後的速度
- [ ] 符號翻頁、半形第一頁順序、成對符號
- [ ] 空白鍵手勢（v0.8.0）：快打時會不會誤觸符號（門檻 24dp）、鍵面三角與左下圖示是否清楚、預設符號是否合用；設定頁自訂、留空、恢復預設是否正常
- [ ] 四符號鍵（v0.7.1）：四個方向是否好滑、英文右鍵「.com」字是否看得清楚、英文空白鍵寬度是否夠用、注音「（」自動補「）」是否想要
- [ ] 額度提醒視窗、備用 API key 切換
- [ ] AI 全文改寫（潤飾全文、AI 寫作、翻英全文）在 LINE、Messenger 等 App
- [ ] 字典匯出分享到 Google Drive／Dropbox；Excel 編輯後匯入（合併、取代、復原）
- [ ] 編輯面板：未選取時顯示「開選／全選／潤飾全文／AI 寫作／翻英全文」
- [ ] App 內更新：第一次從 debug 版換正式版，之後用「檢查更新」實際更新一次（字典與 API key 是否保留、鍵盤是否自動恢復）

## 🐛 已知問題 / 踩坑
| 問題 | 狀態 | 處理方式 |
|---|---|---|
| Android Studio 用 Java 25 跑 Gradle 8.9 失敗 | 已解決 | Gradle JDK 選 jbr-21 |
| `jvmToolchain(17)` 找不到 JDK | 已解決 | 改用 `compilerOptions.jvmTarget = 17` |
| 專案放中文路徑 Gradle 出錯 | 已規避 | 專案放 dev 底下的英文路徑 |
| Groq 模型 HTTP 403「blocked at the project level」 | 待倬處理 | 到 Groq 後台開放模型，或改用 `openai/gpt-oss-120b` |
| ColorOS 不顯示輸入法 Toast | 已解決 | 提示改顯示在候選列 |
| 用多個 Groq 帳號繞過額度違反 Groq 條款 | 規範 | 備用 key 只放同帳號其他專案或付費 key |
| 倬電腦的專案資料夾沒有追蹤 GitHub 分支，Pull 失敗 | 規避中 | AI 推上 GitHub 後用裝置橋接直接寫檔；或重新 clone 一份到英文路徑的新資料夾 |
| 雲端環境推不了 git tag（HTTP 403） | 規避 | 回滾以 commit hash 為準 |
| `versionCode／versionName` 未跟版號更新 | 已解決 | v0.7.0 起與 tag 一致，CI 會檢查 |
| `app/build.gradle.kts` 有未使用的 Compose／AndroidX 依賴 | 待處理 | 移除後需實機驗證 |

## 🕘 版本歷程
回滾方式：`git revert <commit>` 撤銷單一變更；`git checkout <commit>` 檢視舊版（Android Studio：Git → Log，在該筆提交按右鍵 → Checkout Revision）。版本 tag 目前只存在雲端工作副本（雲端環境無法推送 tag），以 Commit 欄為準。

| 版本 | 日期 | Commit | 變更內容 | 為什麼 |
|---|---|---|---|---|
| v0.14.1 | 2027-01-02 | 分支 feat/hash-tags-recent | feat(dict): # 詞依最近使用排序，點選、自己打完或剛加入的排最前面，其他順序不變 | 倬要求 # 指令顯示最近使用的 |
| v0.14.0 | 2027-01-02 | main（已發布） | feat(dict): 輸入 # 時候選列列出字典裡的 # 詞（例如 #新專案），點一下送出、繼續打字篩選；選取 # 開頭的文字納入字典不再要求注音，打注音時不會出現 | 倬要快速輸入 #新專案 這類指令，原本加入字典會顯示找不到注音 |
| v0.13.1 | 2026-12-28 | — | 共用模組 android-auto-backup 1.4.0：上一份備份檔不見時會重存（不再假成功）、備份資料夾被刪會重建、超過 7 天的舊備份自動刪但至少留最新 3 份 | 倬 2026-12-28 清空統一備份資料夾後按桌面一鍵備份，顯示 15 個完成但資料夾只有 5 個 App 有檔案：舊模組只比內容雜湊、不檢查上一份還在不在 |
| v0.13.0 | 2026-12-24 | kit/backup-1.3.0 | 共用模組升級：android-auto-backup 1.3.0、android-logkit 1.2.0（kit-add -Force，原檔未改）。桌面「App 備份位置」可以一次把這個 App 的備份改到統一資料夾；App 沒在跑時被叫起來備份不再失敗；「傳給 Claude」的 Log 跟著寫進同一個子資料夾 | 倬要從桌面統一管理各 App 的備份位置（108 號 v0.24.0） |
| v0.12.1 | 2026/12/23 | b4c25ae（合併 7b0a67b） | fix(keyboard): 鍵盤底下讓出手勢列的墊片（navSpacer）建立時就有高度：先用視窗回報的導覽列高度，拿不到就用上次記住的值（存在不進備份的 `ime_runtime` 偏好檔）；剛建立 2 秒內收到的 0 不覆蓋已知高度，2 秒後再向系統問一次。新增 `NavInset`（純邏輯）與 NavInsetTest 8 項；問題排查紀錄新增 createView 與 insets 變動兩種紀錄（只記像素與毫秒） | 倬回報在其他 App 點輸入框時，鍵盤最底下有時 1～2 秒沒有完整顯示、閃一下才正常；原本墊片高度從 0 開始，要等系統送來 insets 才撐高 |
| v0.12.0 | 2026/12/19 | （分支 feat/v0.12.0-backup-trigger） | feat(backup): android-auto-backup 1.1.0 → 1.2.0，新增 `tw.hoonsor.backup.BackupTriggerProvider`（authority `tw.hoonsor.ime.hoonsorbackup`），同簽章的桌面 App 可用 `run`／`status` 叫輸入法立即備份、讀回上次備份狀態；Manifest 新增 signature 權限 `tw.hoonsor.permission.AGENT`（本 App 原本沒有 Agent API） | 倬要在桌面儀表板一鍵叫所有自己的 App 備份 |
| v0.11.0 | 2026/12/06 | （分支 feat/log-upload） | feat(log): android-logkit 1.0.0 → 1.1.0；設定頁 7. 問題排查紀錄加「傳給 Claude」按鈕、上傳狀態與資料夾、「自動傳給 Claude」開關（沒有語音動作，APP 尚未實作 Agent API） | 倬要省掉「匯出 → 傳電腦 → 貼給 Claude」，Log 直接進備份資料夾由 Dropsync 同步 |
| v0.10.0 | 2026/12/05 | （本筆提交，分支 feat/logkit-backup） | feat: 自動備份升級 android-auto-backup 1.1.0，設定頁可「選擇備份資料夾／改回預設資料夾」；新增問題排查紀錄（hoonsor-kit android-logkit：`ImeApp`、設定頁「7. 問題排查紀錄」分享 Log／存成檔案／清除；`core/contracts` 新增 `Diag` 讓語音模組也能記錄）；記錄點：輸入法 onCreate／onStartInput／onFinishInput／onDestroy、語音開始／結束／錯誤碼／字數、STT 與潤飾模型、額度與備援、麥克風權限、錄音錯誤、備份與字典匯入匯出、所有 catch 到的例外；絕不記輸入內容 | 倬要每個 APP 的備份資料夾可自選，出問題時能一鍵匯出 Log 給 AI 排查 |
| v0.9.1 | 2026/11/29 | （本筆提交） | fix(voice): 語音辨識與潤飾對齊桌面版嘴炮輸入法 v2.10.1：潤飾 `max_tokens` 2048→4096、`gpt-oss` 加 `reasoning_effort=low`、輸出被截斷（`finish_reason=length`）改用備援模型或原文，不再顯示「沒有可輸出的內容」而整段消失；STT 加 `temperature=0`；STT 與潤飾逾時改 30 秒；沒經過潤飾時（關閉、太短、搜尋欄、潤飾失敗）刪除獨立成段的口頭禪（嗯、呃、所以說…），與桌面版相同 | 長段口述（最長 180 秒）可能被推理模型截斷而遺失；倬要手機與桌面的辨識邏輯一致 |
| v0.9.0 | 2026/11/10 | （本筆提交） | feat(backup): 每日自動備份：每天把字典（user_dict.tsv）、鍵盤設定、AI 模型設定打包成 zip 存到 `Documents/HoonsorBackup/ZhuyinIME/`（Dropsync 同步到 Dropbox），內容沒變不另存、只留 7 份；設定頁新增開關、狀態、「立即備份」與「從自動備份檔還原」（還原前自動保留目前字典，可復原）。不含 API key 與剪貼簿 | 倬要所有 APP 每天自動備份到 Dropbox，換機或誤刪都救得回來 |
| v0.8.0 | 2026/11/02 | （本筆提交） | feat(keyboard): 注音與英文空白鍵改為四符號鍵（點一下仍是空白／一聲；注音 ↖： ↗； ↘「、英文 ↖? ↗! ↘:）；設定頁新增「自訂四符號鍵」，六顆鍵都能改內容（空白鍵左下除外）、留空用預設、可恢復預設 | 倬要更多符號一滑就到，並能自己決定放什麼 |
| v0.7.1 | 2026/10/25 | （本筆提交） | feat(keyboard): 注音空白鍵右邊「。」改為四符號鍵（點。↖& ↗● ↘（）；英文空白鍵左右改為四符號鍵（點@ ↖, ↗- ↘_／點.com ↖. ↗~ ↘;），空白鍵縮窄；`.com` 也會累積進英文詞 | 倬要常用的 & ● （ 與 email 符號一鍵就到 |
| v0.7.0 | 2026/10/18 | （本筆提交） | feat: 免接線更新：GitHub Actions 用共用簽章編譯發布 Release（main 另發 latest 測試版）；設定頁「App 更新」可檢查、下載並用系統安裝新版，每天第一次開設定頁自動檢查。fix(voice): 幻聽過濾加強（黏在一起的重複套話、整段都是套話的子句） | 倬要手機不接線就能更新；debug 版每次簽章不同，無法覆蓋安裝 |
| v0.6.1 | 2026/10/13 | （本筆提交） | docs: 補齊交接文件與使用說明（AGENTS.md、README、DESIGN、AGENT_API、manifest、FEATURES 補項） | 讓其他 AI 不看對話紀錄也能接手；讓 AI 大腦知道能用語音呼叫哪些動作 |
| v0.6.0 | 2026/10/12 | 6caec39 | feat(dict): 字典匯出 CSV（Excel／Google 試算表可編輯）、分享到 Google Drive／Dropbox、匯入（合併／取代、自動補注音、匯入前自動備份可復原） | 倬要在電腦編輯字典再匯回手機，並定期備份到雲端 |
| v0.5.3 | 2026/10/12 | 9fabb75 | feat(keyboard): 半形符號第一頁改為鍵盤數字列順序（! @ # $ % ^ & * ( )）與常用標點 | 倬：& 常用要在第一頁，較少用的往後放 |
| v0.5.2 | 2026/10/11 | d7f97fe | docs: 版本歷程補上 v0.5.1 commit、回滾說明改用 commit hash | tag 推不上 GitHub，改以 commit hash 回滾 |
| v0.5.1 | 2026/10/11 | 33ba0ed | docs: 新增 CLAUDE.md、PROJECT_STATUS.md，補上歷史版本 tag | 倬改為「直接推送但保留版本紀錄以便回滾」 |
| v0.5.0 | 2026/10/11 | 391aaec | feat: 符號表擴充與翻頁、備用 API key、額度用完提醒（README 於 1f3ed7b 更新） | 倬：符號太少、要翻頁；希望額度用完能自動切換並提醒 |
| v0.4.2 | 2026/10/11 | 8c7c00a | feat: 編輯面板選取判斷、AI 全文、候選列提示與上下滑、成對符號、語音面板版面 | 倬實機回報：面板狀態錯、AI 按了沒反應、想快速回工具列、括號要成對、「還原原文」被遮 |
| v0.4.1 | 2026/10/11 | 04501d7 | fix: 符號打完回到原鍵盤（英文詞加入字典不中斷）、候選字放大 | 倬回報打 @ 後無法加入「123456@hotmail.com」；候選字太小 |
| v0.4.0 | 2026/10/10 | d14c2c1 | feat: 語音輸入、AI 潤飾、AI 模型設定 | 倬要求依 MOBILE_VOICE_HANDOFF 實作，且語音與潤飾可用不同模型（Groq、MiniMax） |
| v0.3.0 | 2026/10/10 | 34b6d74 | feat: 實機回饋 14 項（剪貼簿、字典編輯、繁簡、常用短語等） | 倬第一次實機安裝成功後的 14 項回饋 |
| v0.2.1 | 2026/10/10 | fabb210 | fix: 鍵盤無法顯示、設定頁被標題列蓋住；Gradle wrapper 與 JDK 設定 | 倬回報 Sync 失敗、鍵盤不出現、設定頁看不到上方 |
| v0.2.0 | 2026/10/09 | d83dcd2 | feat: 可安裝的鍵盤 App | 讓倬能實機試用並對照超注音 |
| v0.1.0 | 2026/10/09 | 70a0444 | feat: 系統詞庫轉換與簡拼引擎 | 倬指示先做注音引擎；簡拼是必備功能 |

## ➡️ 下一步
1. 倬實機驗證上面「待實機驗證」清單，用編號回報。
2. 實作 Hoonsor Agent API v1（`describe`／`execute`／`health`），先做 read 類動作（`dictionary_phrase_list`、`clipboard_list`、`ai_model_get`、`app_health`），並在設定頁加「API 測試台」。
3. 健康檢查頁：輸入法啟用與選用、麥克風權限、各用途 API key 是否設定、詞庫載入。
4. 推 `v0.7.0` tag 發布第一個正式簽章版；倬依 README「第一次切換到正式簽章版」換裝（先匯出字典）。之後評估 LAB 版。
5. 清掉未使用的 Compose／AndroidX／Room 依賴（需實機驗證）。
6. 倬實機驗證 v0.9.0 自動備份與還原後，推 `v0.9.0` tag 發版。`allowBackup=false` 維持不變（自動備份已改走 Documents＋Dropsync；是否另開 Android 系統備份待倬決定）。
7. 視需要：emoji 符號頁、聯絡人匯入（D3）、語音歷史（V9）。

## 🤝 交接紀錄
| 日期 | 電腦 | 完成 | 決定＋原因 | 放棄＋原因 | 未完成 | 下一步 | 環境注意事項 |
|---|---|---|---|---|---|---|---|
| 2027-01-02 | A（家裡） | v0.14.0 已發布；v0.14.1 # 詞依最近使用排序（`HashTags.promote`、`UserPhraseStore.useTag`、`ImeController.endWord`），HashTagsTest 7 項通過 | 用 `words` 的順序當最近使用順序，不改檔案格式 | 另存使用時間（要改 TSV、CSV、備份格式） | 手機實機驗證 | 倬同意後合併 main、推 `v0.14.1` tag | 無 |
| 2027-01-02 | A（家裡） | v0.14.0 # 詞：`HashTags`、候選列、納入字典、設定頁、CSV；HashTagsTest 5 項；模擬器實際操作通過；新增驗收技能 `.claude/skills/verify` | 存在英文詞（格式不變、注音引擎碰不到）；# 詞不帶進語音，避免「新專案」被寫成「#新專案」；點選前核對游標前文字，對不上就只插入不刪 | 新增第四種字典類型（備份與 CSV 都要改） | 手機實機驗證 | 倬更新手機後實測 # 詞 | 新增 AVD `ImeTest`（埠 5590） |
| 2026-12-24 | A（由 108 號桌面對話處理） | v0.13.0：共用模組升級：android-auto-backup 1.3.0、android-logkit 1.2.0（kit-add -Force，原檔未改）。桌面「App 備份位置」可以一次把這個 App 的備份改到統一資料夾；App 沒在跑時被叫起來備份不再失敗；「傳給 Claude」的 Log 跟著寫進同一個子資料夾；驗證：本機單元測試 63 項全過、正式版編譯通過（版號調整前跑的，版號改後由 CI 再跑）；桌面叫它換位置的流程用待辦在模擬器驗過，這個 App 本身沒個別實測 | 次版本號＋1，沿用上次升模組的做法 | 無 | 實機確認：桌面設定 › App 備份位置，選統一資料夾、勾選這個 App、按「改到統一資料夾」，這一列變成 ✓ | 倬實機驗證 | 用工作樹從 origin/main 開 kit/backup-1.3.0 分支合併，沒動到其他分支；合併前標籤 pre-merge-v0.13.0 |
| 2026/12/23 | A（分支 `fix/nav-spacer-initial-inset`，已 push，未合併） | v0.12.1：修鍵盤跳出時底部閃一下。先加診斷 Log 在模擬器（Medium_Phone_API_37.0，手勢導覽）重現：修正前每次 createView 都是 0px，25～50 ms 後才變 72px；修正後 createView 當下就是 72px，強制停止後重開 3 次、轉橫再轉回都沒有再變動。`:engine:zhuyin:test`、`:feature:voice:test`、`:app:testDebugUnitTest`（含新的 NavInsetTest 8 項）、`assembleDebug` 通過 | 初始值優先用 `windowManager.currentWindowMetrics`，再退回上次記住的值（兩層保險：不確定 ColorOS 在視窗還沒顯示時會不會回 0）；記住的值放 `ime_runtime` 偏好檔而不是 `ime`，因為 `ime` 會進每日備份，像素值換手機就不對；0 只在剛建立 2 秒內略過，之後照系統給的，避免全螢幕 App 藏起導覽列時底下永遠多一條 | 永遠不接受 0（全螢幕 App 會多一條空白）；把高度寫死成 dp（各機型、三鍵導覽不同） | **模擬器上 insets 在第一個畫面之前就到了，看不到停留 1～2 秒的殘缺**，所以「手機上為什麼會拖到 1～2 秒」沒有直接證據，要等實機 Log；全螢幕（藏導覽列）App 裡叫出鍵盤沒有測；API 29 沒有測（走記住的值） | 倬同意後打 `pre-merge-v0.12.1`、合併 main；實機驗證見「待實機驗證」第一項；正式 tag 等倬決定 | 模擬器測鍵盤要先 `settings put secure show_ime_with_hard_keyboard 1`（有實體鍵盤的 AVD 不會畫螢幕鍵盤）；`am force-stop` 輸入法後系統會把預設輸入法切回 Gboard，要再 `ime set`；GBTest 那台裝的是正式簽章版，debug 版裝不上去（不要解除安裝，會清資料） |
| 2026/12/19 | A（由 108 號桌面對話派工的子代理，分支 `feat/v0.12.0-backup-trigger`） | v0.12.0：升 android-auto-backup 1.2.0 讓桌面儀表板一鍵備份（kit-add 複製 BackupTriggerProvider.java，AutoBackup／BackupJobService 與模組相同；新增 `.hoonsor-kit.json`）；Manifest 加 provider 與 `tw.hoonsor.permission.AGENT`（signature）宣告；README、AGENTS 同步 | provider 名稱寫完整類別名 `tw.hoonsor.backup.BackupTriggerProvider`（applicationId 與程式套件不同，不能用「.」簡寫）；authority 用 `${applicationId}.hoonsorbackup`＝`tw.hoonsor.ime.hoonsorbackup` | 無 | 實機驗證：裝桌面 v0.22.0 後按儀表板「一鍵備份」，`Documents/HoonsorBackup/ZhuyinIME/` 出現新檔；正式 tag `v0.12.0` 等倬決定 | 倬決定發版時推 `v0.12.0` tag | 無新增環境變數；建置同上一筆 |
| 2026/12/06 | A（由 42 號對話派工的子代理，worktree `D:/dev/wt/zhuyin-voice-ime-logkit`、分支 `feat/log-upload`，從本機 `origin/main` 切出，未 push） | v0.11.0：HLog.java／HLogTest.kt 換成 android-logkit 1.1.0（專案沒有客製）；`SettingsActivity` 的「7. 問題排查紀錄」加「傳給 Claude」按鈕（進行中顯示「整理中…」並停用）、上傳狀態與資料夾兩行、「自動傳給 Claude」開關，「分享 Log」「存成檔案…」「清除紀錄」保留；README、AGENTS 同步 | 不做語音動作 `log_upload`：沒有 AgentProvider，`docs/agent-manifest.json` 是 `"status": "planned"` 規劃版，等實作 Agent API 時再加；設定頁是框架 View（沒有 Compose），維持同一種寫法 | 無 | 模擬器驗證（主線做）、實機驗證、push、合併、tag；這次 `git fetch` 失敗（Could not resolve host: github.com），分支是從本機既有的 `origin/main` 切的，合併前請先 fetch | 主線模擬器驗證 → 合併 main → 推 `v0.11.0` tag（versionCode 13） | 無新增環境變數；建置同上一筆 |
| 2026/12/05 | A（由 42 號對話派工的子代理，worktree `D:/dev/wt/zhuyin-voice-ime-logkit`、分支 `feat/logkit-backup`） | v0.10.0：android-auto-backup 升 1.1.0（原本 1.0.0 的 lambda 版直接換成模組檔）＋設定頁自選資料夾；android-logkit 1.0.0 放 `app/src/main/java/tw/hoonsor/log/`；新增 `ImeApp`；`core/contracts/Diag.kt`；app 內 `android.util.Log` 全換成 `HLog`；語音模組改用 `Diag`；設定頁「7. 問題排查紀錄」；測試補 HLogTest（模組附的）、DiagTest、ImeBackupTest 加 treeLabel | HLog 放 app、跨模組用 contracts 的 `Diag`＋`DiagSink`（app 注入），不讓 core／feature 依賴 app；排程從 ImeService＋設定頁合併到 Application；`onStartInput` 只在換輸入框時記一次（避免洗掉 Log）；只記套件名與 inputType、字數，不記文字；音訊焦點：本 App 沒有要求音訊焦點（錄音不需要），所以沒有焦點事件可記 | 在 feature:voice 直接用 android.util.Log（匯不出來）；讓 feature:voice 依賴 app（依賴方向錯誤）；記錄辨識文字前幾個字（個資風險） | 實機驗證（自選資料夾、存成檔案、分享到 LINE／雲端硬碟）、合併、推 tag | 主線檢視 → 合進 main（先打 `pre-merge-v0.10.0`）→ 倬實機驗證「待實機驗證」v0.10.0 各項 → 推 `v0.10.0` tag | 命令列建置 `JAVA_HOME=C:/Users/hoonsor/.jdks/jbr-21.0.11`；worktree 要自己複製 `local.properties` |
| 2026/10/08～10/09 | 未記錄（雲端對話） | 骨架、功能清單、詞庫轉換、簡拼引擎、可安裝的鍵盤 | 鍵盤自繪 View（IME 穩定）；使用者詞庫用文字檔（無依賴、好備份） | A／B 兩對話平行開發（後改單一對話，倬指示）；扇子兩圈（倬：一圈就好） | 語音模組 | 實機安裝 | 雲端無法連 Maven，只能型別檢查 |
| 2026/10/10 | 未記錄（雲端對話） | Gradle wrapper、鍵盤顯示修正、14 項回饋、語音與 AI | 剪貼簿直接做在 app（倬：以現有架構為主）；預設模型依 MOBILE_VOICE_HANDOFF | `feature:clipboard` 模組；`jvmToolchain(17)`（找不到 JDK） | 錄音與 API 實機驗證 | 倬實機測試 | 倬手機 OPPO Reno 14F（ColorOS） |
| 2026/10/11 | 未記錄（雲端對話） | 實機回饋修正、符號翻頁、備用 key、額度提醒、推上 GitHub、CLAUDE.md、技能改用 CLAUDE.md 與直接推送 | 直接 commit／push 並留版本紀錄（倬授權）；備用 key 只放同帳號或付費 key | 第二個 Groq 帳號（違反條款）；語音潤飾用 MiniMax（太慢）；Whisper 潤飾（做不到） | tag 推不上 GitHub | 實機驗證 | Gradle JDK 要選 jbr-21；專案要放英文路徑 |
| 2026/10/12 | 未記錄（雲端對話） | 半形第一頁重排、字典匯出／分享／匯入；用裝置橋接把 v0.6.0 寫進倬電腦的專案資料夾（`zhuyin-voice-ime`） | 字典用 CSV（倬要用 Excel 編輯）；自寫 ExportProvider（不依賴 AndroidX） | AndroidX FileProvider；叫倬在本機 Pull（本機分支無 upstream，試多次失敗） | 實機驗證匯出入 | 倬實機測試 | 本機資料夾不是 GitHub 的乾淨 clone |
| 2026/10/13 | A（家裡；依 Project 名稱推測，待倬確認） | 補齊交接文件（AGENTS.md 等） | 以 AGENTS.md 為唯一規則來源，舊文件標「已併入」保留 | — | Agent API 實作、流程標準補齊 | 見「下一步」 | — |
| 2026/11/02 | 未確認 | 空白鍵四符號化、`PunctSlot`＋`PunctKeysActivity` 自訂介面、PunctKeyTest 增至 9 項 | 空白鍵左下鎖定（一聲不能被改掉）；空白鍵手勢門檻 24dp 防誤觸；欄位留空＝預設；空白鍵預設符號由 AI 暫定，倬可自改 | 把自訂內容寫死在版面（倬要自訂）；讓空白鍵點一下也可改（會打不出一聲） | 實機驗證、推 v0.8.0 tag | 倬實機回饋 | 寫暫存腳本放 session scratchpad，不要用共用的 `$TMPDIR`（曾誤跑別專案留下的同名檔，未造成損害）；Git 工作副本可能是 CRLF，多行取代要處理換行 |
| 2026/11/10 | A（家裡；由 42 號對話派工的子代理，在 worktree `D:/dev/zhuyin-voice-ime-backup`、分支 `feat/auto-backup`） | 套用共用模組 android-auto-backup：`tw/hoonsor/backup/` 兩個 Java 檔、`settings/ImeBackup.kt`（zip 匯出入＋`ZhuyinBackupSource`）、`UserPhraseStore.replaceAllFromTsv`、設定頁自動備份區塊、ImeBackupTest／AutoBackupTest | zip 內容：manifest.json、user_dict.tsv（原格式）、prefs/ime.json、prefs/ai_config.json（帶型別 JSON，照語音總控 SettingsBackup）；偏好用白名單，名稱像金鑰的鍵一律排除（ai_config 目前沒有金鑰，key 都在 secrets）；zip 項目用固定時間，內容沒變位元組相同才能去重；排程進入點選 `ImeService.onCreate`（輸入法常駐，背景執行緒、錯誤吞掉）＋設定頁 onCreate；資料夾名 `ZhuyinIME`（沒有 lab flavor） | 備份 clip_history（可能有密碼）、secrets（Keystore 換機解不開）、app_update（無意義）；新增 Application 類別（ImeService 已足夠，少一個改動點）；還原用「合併」（自動備份還原應以備份為準） | 實機驗證、未 push、未發版 | 倬實機驗證後合併 main、推 v0.9.0 tag | 命令列建置 `JAVA_HOME=C:/Users/hoonsor/.jdks/jbr-21.0.11`；worktree 要自己複製 `local.properties`（不進 Git） |
| 2026/10/25 | 未確認（電腦名稱 DESKTOP-5DM4EDT） | 四符號鍵（注音右鍵、英文左右鍵）、`Punct` 改為帶四角符號的 data class、新增 PunctKeyTest | 四符號鍵沿用一般符號鍵流程（成對符號、英文詞累積、大寫一次性解除）；寬文字（.com）自動內縮或縮小字級 | — | 實機驗證、推 v0.7.1 tag | 倬實機回饋 | Android Studio 內建 JBR 是 Java 25（Gradle 8.9 不能用），命令列建置要設 `JAVA_HOME=C:/Users/hoonsor/.jdks/jbr-21.0.11` |
| 2026/10/18 | A（家裡） | 幻聽過濾提交、共用簽章、GitHub Actions、App 內更新（框架元件版，移植自鬧鐘 APP） | 更新 UI 用 AlertDialog＋執行緒（專案不用 AndroidX／coroutines）；只在設定頁檢查，鍵盤不連網 | — | 推 tag、實機驗證換簽章 | 見「下一步」 | 本機建置用 `C:/Users/hoonsor/.jdks/jbr-21.0.11` |
| 2026/11/29 | A（家裡） | v0.9.1：語音流程對齊桌面版（截斷保護、推理強度、STT temperature、逾時、未潤飾贅詞規則），`:feature:voice:test` 19 項、`:engine:zhuyin:test`、`:app:testDebugUnitTest`、`assembleDebug` 通過 | 截斷時拋錯走既有的備援→原文流程（不另寫分支）；贅詞清單照桌面版 soul.md 寫死在 `TextRules`（手機沒有 soul 檔） | 桌面版的詞庫模糊修正（手機改用潤飾提示的個人詞典，已涵蓋）；桌面 AGC（手機不需要） | 實機錄一段 1～3 分鐘的長段口述確認不會消失；v0.9.1 tag 尚未推送（倬決定何時發版） | 倬實機測長段口述後推 `v0.9.1` tag 發版 | 本機 Gradle 要用 `~/.jdks/jbr-21.0.11`（Android Studio 內建 JBR 是 25，Gradle 8.9 不支援）；倬的 Groq 組織封鎖 `openai/gpt-oss-120b`（403），若潤飾備援設成它會失敗 |
### 2026/12/28／電腦 A（v0.13.1 備份模組 1.4.0）
- 完成：共用模組 android-auto-backup 1.4.0：上一份備份檔不見時會重存（不再假成功）、備份資料夾被刪會重建、超過 7 天的舊備份自動刪但至少留最新 3 份。
- 原因：倬 2026-12-28 清空統一備份資料夾後按桌面一鍵備份，顯示 15 個完成但資料夾只有 5 個 App 有檔案：舊模組只比內容雜湊、不檢查上一份還在不在。
- 決定：清除規則是倬選的「超過 7 天就刪，至少留最新 3 份」（上限仍是 7 份）；不全刪是因為很少改資料的 App 會一份都不剩。
- 驗證：模擬器（桌面 debug 版）重現舊版假成功，1.4.0 在「資料夾清空／子資料夾被刪／選的資料夾整個被刪」都會重存，過期清除只動自己的檔；單元測試與編譯由 CI 跑。未驗證：OPPO 實機。
- 下一步：倬更新後在桌面按一次一鍵備份，確認每個 App 的子資料夾都有檔案。

