package dev.cmaker.core

/** One contiguous run of ASCII letters. All offsets are zero-based and end-exclusive. */
class WordValue internal constructor(
    val start: Int,
    val end: Int,
    val firstLetter: Int,
    val value: Long,
)

class OrdinalResult internal constructor(
    private val source: String,
    val words: List<WordValue>,
    val letterCount: Int,
    val total: Long,
) {
    fun wordText(word: WordValue): String = source.substring(word.start, word.end)

    /** Formats only the visible slice, even for a single very long word. */
    fun letterLine(first: Int, count: Int): String {
        require(first in 0..letterCount && count in 0..(letterCount - first))
        if (count == 0) return ""
        val match = words.binarySearchBy(first) { it.firstLetter }
        var wordIndex = if (match >= 0) match else -match - 2
        var offset = words[wordIndex].start + (first - words[wordIndex].firstLetter)
        return buildString {
            repeat(count) { index ->
                if (offset == words[wordIndex].end) offset = words[++wordIndex].start
                if (index > 0) append("   ·   ")
                appendLetter(source[offset++])
            }
        }
    }

    fun breakdown(): String = buildString {
        appendLine("English Ordinal (A1Z26)")
        for (word in words) {
            appendLine()
            append(source, word.start, word.end).append(" = ").appendLine(word.value)
            for (index in word.start until word.end) {
                appendLetter(source[index])
                appendLine()
            }
        }
        appendLine()
        append("Letters = ").appendLine(letterCount)
        append("Total = ").append(total)
    }

    private fun StringBuilder.appendLetter(char: Char) {
        val upper = char.uppercaseChar()
        append(upper).append(" = ").append(upper - 'A' + 1)
    }
}

object EnglishOrdinal {
    /** Non-ASCII letters and all other unsupported code units separate words. */
    fun calculate(text: String, checkActive: () -> Unit = {}): OrdinalResult {
        val words = mutableListOf<WordValue>()
        var start = 0
        var value = 0L
        var total = 0L
        var letters = 0

        fun finishWord(end: Int) {
            if (value == 0L) return
            words.add(WordValue(start, end, letters, value))
            letters += end - start
            total += value
            value = 0
        }

        for (index in text.indices) {
            if (index % 4096 == 0) checkActive()
            val char = text[index]
            val ordinal = when (char) {
                in 'a'..'z' -> char - 'a' + 1
                in 'A'..'Z' -> char - 'A' + 1
                else -> 0
            }
            if (ordinal == 0) {
                finishWord(index)
            } else {
                if (value == 0L) start = index
                value += ordinal
            }
        }
        finishWord(text.length)
        return OrdinalResult(text, words, letters, total)
    }
}
