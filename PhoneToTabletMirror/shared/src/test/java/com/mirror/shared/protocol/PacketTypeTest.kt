package com.mirror.shared.protocol

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PacketTypeTest {

    @Test
    fun `fromValue returns correct enum`() {
        assertThat(PacketType.fromValue(0x01)).isEqualTo(PacketType.VIDEO_FRAME)
        assertThat(PacketType.fromValue(0x02)).isEqualTo(PacketType.INPUT_EVENT)
        assertThat(PacketType.fromValue(0x03)).isEqualTo(PacketType.CONTROL_COMMAND)
        assertThat(PacketType.fromValue(0x04)).isEqualTo(PacketType.HEARTBEAT)
        assertThat(PacketType.fromValue(0x05)).isEqualTo(PacketType.CONFIG_UPDATE)
        assertThat(PacketType.fromValue(0x7F)).isNull()
    }
}

