package dev.cmaker.core

import org.junit.Assert.assertEquals
import org.junit.Test

/** Checks the specification's examples independently until their production tools exist. */
class FutureReferenceTest {
    @Test fun anagramReference() {
        assertEquals("SILENT".toList().sorted(), "LISTEN".toList().sorted())
    }

    @Test fun hexadecimalReferences() {
        for ((decimal, hex) in mapOf("666" to "29A", "777" to "309", "888" to "378")) {
            assertEquals(hex, decimal.toBigInteger().toString(16).uppercase())
        }
    }
}
