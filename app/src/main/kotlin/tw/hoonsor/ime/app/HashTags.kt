package tw.hoonsor.ime.app

/**
 * 「#」詞（例如 #新專案）：存在字典的英文詞裡，不需要注音；輸入 # 時才在候選列跳出（倬，2027-01-02）。
 * 純邏輯，方便單元測試。
 */
object HashTags {
    /** 正在輸入的 # 詞最多追蹤幾個字，超過就當成一般文章。 */
    const val MAX_TYPING = 20
    const val MAX_SUGGESTIONS = 50

    private fun isHash(c: Char) = c == '#' || c == '＃'

    /** 輸入中的文字是不是以 # 開頭（全形＃也算）。 */
    fun isTyping(buf: CharSequence) = buf.isNotEmpty() && isHash(buf[0])

    /** 可以存成 # 詞時回傳統一成半形 # 的內容，否則回傳 null。 */
    fun normalize(text: String): String? {
        val t = text.trim()
        if (t.length < 2 || !isHash(t[0]) || t.any { it.isWhitespace() }) return null
        if (t.drop(1).all { isHash(it) }) return null
        return "#" + t.substring(1)
    }

    /** 送出 text 之後是否還在同一個 # 詞裡（文字、數字、-、_ 才算，標點代表結束）。 */
    fun continues(buf: CharSequence, text: String) =
        isTyping(buf) && text.isNotEmpty() && buf.length + text.length <= MAX_TYPING &&
            text.all { Character.isLetterOrDigit(it) || it == '-' || it == '_' }

    /** 字典裡開頭相符、還沒打完的 # 詞。 */
    fun suggest(words: List<String>, typed: String): List<String> {
        if (!isTyping(typed)) return emptyList()
        val t = "#" + typed.substring(1)
        return words.filter { it.length > t.length && it.startsWith(t, ignoreCase = true) }.take(MAX_SUGGESTIONS)
    }
}
