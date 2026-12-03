package com.itera.pam.p11.solusi

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

class FakeClockProviderSolusi(
    val source: TestTimeSource = TestTimeSource()
) : ClockProvider, TimeSource by source

class SessionLoggerTestSolusi {
    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        val fakeClock = FakeClockProviderSolusi()
        val logger = SessionLogger(fakeClock)

        logger.startSession()
        fakeClock.source += 5.seconds

        assertEquals(5.seconds, logger.endSession())
    }
}
