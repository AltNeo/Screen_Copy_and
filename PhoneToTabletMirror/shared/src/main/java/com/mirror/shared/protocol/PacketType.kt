package com.mirror.shared.protocol

/**
 * Defines the type of data packet being transmitted
 */
enum class PacketType(val value: Byte) {
    VIDEO_FRAME(0x01),
    INPUT_EVENT(0x02),
    CONTROL_COMMAND(0x03),
    HEARTBEAT(0x04),
    CONFIG_UPDATE(0x05);
    
    companion object {
        fun fromValue(value: Byte): PacketType? {
            return values().find { it.value == value }
        }
    }
}
