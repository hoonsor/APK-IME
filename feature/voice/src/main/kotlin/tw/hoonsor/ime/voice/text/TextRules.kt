package tw.hoonsor.ime.voice.text

/**
 * 送字前的文字規則（MOBILE_VOICE_HANDOFF §8.2，桌面版已驗證）。不論有沒有經過 LLM 都要做。
 * 倬確認的格式：單句結尾保留「。」；中文與英文、數字之間加一個半形空格。
 */
object TextRules {
    private const val CJK = "[\\u4e00-\\u9fff\\u3400-\\u4dbf]"
    private val HALF_PUNCT_AFTER_CJK = Regex("(?<=$CJK)([,?!:;])(?!\\d)")
    private val FULL = mapOf(',' to "，", '?' to "？", '!' to "！", ':' to "：", ';' to "；")
    private val CJK_THEN_ASCII = Regex("($CJK)([A-Za-z0-9])")
    private val ASCII_THEN_CJK = Regex("([A-Za-z0-9%])($CJK)")

    // ---------- 未潤飾時的贅詞規則（桌面版 utils/text_rules.remove_fillers ＋ soul.md「贅詞清除規則」） ----------

    /** 不論出現在哪裡都可以安全刪除的純語氣詞。 */
    private val ALWAYS_SAFE = listOf("嗯哼", "嗯嗯", "呃呃", "嗯", "呃", "欸")

    /** 只在「獨立成段」（前後是句首、句尾、標點或空白）時刪除，避免「這個方案」→「方案」。 */
    private val STANDALONE = listOf("所以說", "就是說", "然後呢", "那對", "你覺得的話", "怎麼講", "怎麼說呢", "其實確實就是")

    private const val BOUNDARY = "[\\s，。、！？,.!?；;：:]"
    private val STANDALONE_RE = STANDALONE.sortedByDescending { it.length }.map { w ->
        Regex("(^|$BOUNDARY)\\s*${Regex.escape(w)}\\s*(?=$BOUNDARY|$)[，,、]?")
    }
    private val LEADING_COMMA = Regex("^[，,、\\s]+")
    private val DOUBLE_PUNCT = Regex("([，,])\\s*([，,。！？])")

    /** 沒有經過 LLM 潤飾時（關閉潤飾、太短、搜尋欄、潤飾失敗）使用，與桌面版相同。 */
    fun removeFillers(s: String): String {
        if (s.isEmpty()) return s
        var t = s
        for (re in STANDALONE_RE) t = re.replace(t) { it.groupValues[1] }
        for (w in ALWAYS_SAFE) t = t.replace(w, "")
        t = LEADING_COMMA.replace(t, "")
        t = DOUBLE_PUNCT.replace(t, "$2")
        return t.trim()
    }

    fun finalizeText(s: String): String {
        var t = s.replace('﹐', '，') // Groq Whisper 會輸出 U+FE50 小型逗號
        t = HALF_PUNCT_AFTER_CJK.replace(t) { FULL.getValue(it.value[0]) }
        t = t.replace(CJK_THEN_ASCII, "$1 $2").replace(ASCII_THEN_CJK, "$1 $2")
        return t
    }
}
