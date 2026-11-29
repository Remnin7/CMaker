package dev.cmaker.core

import org.junit.Assert.*
import org.junit.Test

class EnglishOrdinalTest {
    @Test fun referenceValuesAndCase() {
        for ((word, expected) in mapOf("FINCH" to 40L, "ABC" to 6L, "XYZ" to 75L)) {
            assertEquals(expected, EnglishOrdinal.calculate(word).total)
            assertEquals(expected, EnglishOrdinal.calculate(word.lowercase()).total)
        }
    }

    @Test fun emptyAndUnsupported() {
        for (text in listOf("", " \t\n ", "!?—123", "éΩא😀\uD800", "ßſK")) {
            val result = EnglishOrdinal.calculate(text)
            assertEquals(0L, result.total)
            assertEquals(0, result.letterCount)
            assertTrue(result.words.isEmpty())
            assertEquals("", result.letterLine(0, 0))
        }
    }

    @Test fun wordsAndRepeatedLetters() {
        val result = EnglishOrdinal.calculate(" aA,bb\nC2d-éZ! ")
        assertEquals(listOf("aA", "bb", "C", "d", "Z"), result.words.map(result::wordText))
        assertEquals(listOf(2L, 4L, 3L, 4L, 26L), result.words.map { it.value })
        assertEquals(7, result.letterCount)
        assertEquals(39L, result.total)
        assertEquals("A = 1   ·   B = 2   ·   B = 2   ·   C = 3", result.letterLine(1, 4))
        assertEquals("Z = 26", result.letterLine(6, 1))
    }

    @Test fun normalizationDoesNotTransliterate() {
        assertEquals(1L, EnglishOrdinal.calculate("A\u0301").total)
        assertEquals(0L, EnglishOrdinal.calculate("Á").total)
    }

    @Test fun completeCopyText() {
        assertEquals(
            "English Ordinal (A1Z26)\n\nFinch = 40\nF = 6\nI = 9\nN = 14\nC = 3\nH = 8\n\nLetters = 5\nTotal = 40",
            EnglishOrdinal.calculate("Finch").breakdown(),
        )
    }

    @Test fun totalAndWordValueCanExceed32Bits() {
        val result = EnglishOrdinal.calculate("Z".repeat(83_000_000))
        assertEquals(2_158_000_000L, result.total)
        assertEquals(result.total, result.words.single().value)
        assertEquals(83_000_000, result.letterCount)
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidDetailRange() { EnglishOrdinal.calculate("A").letterLine(1, 1) }

    @Test(expected = java.util.concurrent.CancellationException::class)
    fun calculationCanBeCancelled() {
        var checkpoints = 0
        EnglishOrdinal.calculate("x".repeat(10_000)) {
            if (++checkpoints == 2) throw java.util.concurrent.CancellationException()
        }
    }
}
