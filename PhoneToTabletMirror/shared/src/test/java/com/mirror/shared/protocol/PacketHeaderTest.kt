package com.mirror.shared.protocol

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PacketHeaderTest {

    @Test
    fun `serializes and deserializes with fixed size`() {
        val header = PacketHeader(
            type = PacketType.VIDEO_FRAME,
            payloadSize = 1024,
            timestamp = 1_000L,
            sequenceNumber = 42L
        )

        val bytes = header.toByteArray()
        assertThat(bytes.size).isEqualTo(PacketHeader.HEADER_SIZE)

        val parsed = PacketHeader.fromByteArray(bytes)
        assertThat(parsed.type).isEqualTo(header.type)
        assertThat(parsed.payloadSize).isEqualTo(header.payloadSize)
        assertThat(parsed.timestamp).isEqualTo(header.timestamp)
        assertThat(parsed.sequenceNumber).isEqualTo(header.sequenceNumber)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `throws on invalid packet type`() {
        val invalid = ByteArray(PacketHeader.HEADER_SIZE)
        invalid[0] = 0x7F // no matching PacketType
        PacketHeader.fromByteArray(invalid)
    }
}

