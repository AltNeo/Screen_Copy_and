package com.mirror.shared.utils

import org.junit.Test

class LatencyTrackerTest {

    @Test
    fun `end without start is safe`() {
        val tracker = LatencyTracker()
        tracker.end("no-start")
        tracker.reset()
    }

    @Test
    fun `captures latencies and resets safely`() {
        val tracker = LatencyTracker()
        repeat(10) { i ->
            val op = "op-$i"
            tracker.start(op)
            tracker.end(op)
        }
        tracker.reset()
    }
}

