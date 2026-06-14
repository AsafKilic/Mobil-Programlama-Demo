package com.example.qa_demo

import org.junit.Test
import org.junit.Assert.*

class KarakterSayaciTest {
    @Test
    fun sayici_dogruCalisiyorMu() {
        val metin = "Merhaba"
        assertEquals(7, metin.length)
    }
}