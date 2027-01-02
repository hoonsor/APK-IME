---
name: verify
description: 倬注音改完程式後的驗收：單元測試、編譯，並在無視窗模擬器實際按鍵盤截圖確認。改到鍵盤、候選列、字典、設定頁時使用。
---

# 倬注音驗收步驟（2027-01-02 實際跑通）

1. **測試與編譯**（約 2.5 分鐘）：`JAVA_HOME=C:/Users/hoonsor/.jdks/jbr-21.0.11`，執行
   `./gradlew :app:testDebugUnitTest :engine:zhuyin:test :feature:voice:test :app:assembleDebug --parallel --console=plain -q`
2. **騰出記憶體**：`./gradlew --status` 確認都是自己開的而且 IDLE，再 `./gradlew --stop`。可用記憶體低於 4 GB 時不要開模擬器。
3. **模擬器**：AVD `ImeTest`（這個專案專用）、埠 5590：
   `emulator -avd ImeTest -port 5590 -no-window -no-audio -no-boot-anim -no-snapshot -memory 2048 -cores 2 -gpu swiftshader_indirect`。
   adb 一律加 `-s emulator-5590`，不要碰別的對話的模擬器。Git Bash 要先 `export MSYS_NO_PATHCONV=1`。
4. **啟用鍵盤**：`settings put secure show_ime_with_hard_keyboard 1`（不設定鍵盤不會顯示）→ `ime enable`／`ime set tw.hoonsor.ime/.app.ImeService`
   → `am start -n tw.hoonsor.ime/tw.hoonsor.ime.app.settings.SettingsActivity`，等 12 秒 → 點「試打」欄位（400,870）。
5. **放測試字典**：debug 版可用 `run-as tw.hoonsor.ime cp /data/local/tmp/u.tsv files/user_dict.tsv`，放完要 `am force-stop` 才會重讀。
6. **按鍵座標**（1080×2400、預設高度）：候選列 y=1664（第一個詞 x≈220）；注音四排 y=1804／1922／2040／2158，每鍵間隔約 107；
   底列要點 y=2240（再往下會點到系統導覽列，鍵盤會被收起）；扇子 (195,2240) → 半 (80,1896) → # (335,1804)；編輯面板 (848,1664)。
7. `adb exec-out screencap -p` 截圖，親眼看過輸入框與候選列；`logcat -d -b crash` 確認沒有當機。
8. 做完 `adb -s emulator-5590 emu kill`。

模擬器驗不到的：ColorOS 專屬行為、麥克風錄音、LINE 等 App 的輸入框，要請倬用手機確認。
