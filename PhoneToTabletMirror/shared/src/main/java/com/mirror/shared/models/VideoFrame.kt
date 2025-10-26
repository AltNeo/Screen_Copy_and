package com.mirror.shared.models

import java.nio.ByteBuffer

/**
 * Represents an encoded video frame with metadata
 */
data class VideoFrame(
    val data: ByteBuffer,
    val timestamp: Long,
    val sequenceNumber: Long,
    val isKeyFrame: Boolean,
    val presentationTimeUs: Long
) {
    val size: Int get() = data.remaining()
    
    fun toByteArray(): ByteArray {
        val array = ByteArray(data.remaining())
        data.duplicate().get(array)
        return array
    }
}
