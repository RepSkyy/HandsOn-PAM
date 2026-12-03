package com.itera.pam.p11.solusi

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

class CounterTestSolusi {
    @Test
    fun incrementMenambahNilaiCounter() {
        val counter = Counter()

        counter.increment()
        counter.increment()

        assertEquals(2, counter.value.value)
    }

    @Test
    fun decrementTidakMembuatNilaiDiBawahNol() {
        val counter = Counter()

        counter.decrement()

        assertEquals(0, counter.value.value)
    }

    @Test
    fun resetMengembalikanNilaiKeNol() {
        val counter = Counter().apply {
            increment()
            increment()
            increment()
        }

        counter.reset()

        assertEquals(0, counter.value.value)
    }
}
