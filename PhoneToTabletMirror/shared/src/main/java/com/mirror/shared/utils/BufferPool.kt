package com.mirror.shared.utils

import java.nio.ByteBuffer
import java.util.concurrent.ConcurrentLinkedQueue

/**
 * Object pool for ByteBuffers to minimize GC overhead
 */
class BufferPool(
    private val bufferSize: Int,
    private val maxPoolSize: Int = 10
) {
    private val pool = ConcurrentLinkedQueue<ByteBuffer>()
    
    fun acquire(): ByteBuffer {
        return pool.poll() ?: ByteBuffer.allocateDirect(bufferSize)
    }
    
    fun release(buffer: ByteBuffer) {
        if (pool.size < maxPoolSize) {
            buffer.clear()
            pool.offer(buffer)
        }
    }
    
    fun clear() {
        pool.clear()
    }
    
    val size: Int get() = pool.size
}
