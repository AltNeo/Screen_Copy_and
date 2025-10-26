package com.mirror.shared.models

import com.google.common.truth.Truth.assertThat
import org.junit.Test
import java.nio.ByteBuffer

class VideoFrameTest {

    @Test
    fun `videoFrame creation and properties`() {
        val bytes = byteArrayOf(1, 2, 3, 4)
        val buffer = ByteBuffer.allocate(4)
        buffer.put(bytes)
        buffer.flip()

        val timestamp = 123L
        val seq = 7L
        val pts = 456L
        val frame = VideoFrame(
            data = buffer,
            timestamp = timestamp,
            sequenceNumber = seq,
            isKeyFrame = true,
            presentationTimeUs = pts
        )

        assertThat(frame.isKeyFrame).isTrue()
        assertThat(frame.timestamp).isEqualTo(timestamp)
        assertThat(frame.sequenceNumber).isEqualTo(seq)
        assertThat(frame.presentationTimeUs).isEqualTo(pts)
        assertThat(frame.size).isEqualTo(bytes.size)

        val copy = frame.toByteArray()
        assertThat(copy).isEqualTo(bytes)
        // Ensure original buffer position is not consumed by toByteArray()
        assertThat(buffer.position()).isEqualTo(0)
    }

    @Test
    fun `videoFrame handles empty buffer`() {
        val empty = ByteBuffer.allocate(0)
        val frame = VideoFrame(
            data = empty,
            timestamp = 0L,
            sequenceNumber = 0L,
            isKeyFrame = false,
            presentationTimeUs = 0L
        )

        assertThat(frame.size).isEqualTo(0)
        assertThat(frame.toByteArray()).isEmpty()
    }
}

