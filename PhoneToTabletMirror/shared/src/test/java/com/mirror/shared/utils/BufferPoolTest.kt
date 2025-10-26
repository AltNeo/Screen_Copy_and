package com.mirror.shared.utils

import com.google.common.truth.Truth.assertThat
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

class BufferPoolTest {

    @Test
    fun `acquire release and clear maintain pool size`() {
        val pool = BufferPool(bufferSize = 4096, maxPoolSize = 2)

        val b1 = pool.acquire()
        assertThat(b1.capacity()).isAtLeast(4096)
        pool.release(b1)
        assertThat(pool.size).isEqualTo(1)

        val b2 = pool.acquire()
        // Pool consumed the one buffer
        assertThat(pool.size).isEqualTo(0)

        val b3 = pool.acquire()
        // When empty, it creates a fresh buffer
        assertThat(pool.size).isEqualTo(0)

        pool.release(b2)
        pool.release(b3)
        // Max pool size caps the queue
        assertThat(pool.size).isAtMost(2)

        pool.clear()
        assertThat(pool.size).isEqualTo(0)
    }

    @Test
    fun `concurrent access is safe`() {
        val pool = BufferPool(bufferSize = 1024, maxPoolSize = 5)
        val executor = Executors.newFixedThreadPool(8)
        val latch = CountDownLatch(50)

        repeat(50) {
            executor.execute {
                try {
                    val b = pool.acquire()
                    // Simulate some use
                    pool.release(b)
                } finally {
                    latch.countDown()
                }
            }
        }

        latch.await(5, TimeUnit.SECONDS)
        executor.shutdown()

        assertThat(pool.size).isAtMost(5)
    }
}

