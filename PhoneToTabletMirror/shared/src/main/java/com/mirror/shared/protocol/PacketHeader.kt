package com.mirror.shared.protocol

import java.nio.ByteBuffer

/**
 * Header for each transmitted packet
 * Format: [Type(1)] [PayloadSize(4)] [Timestamp(8)] [SequenceNumber(8)]
 * Total: 21 bytes
 */
data class PacketHeader(
    val type: PacketType,
    val payloadSize: Int,
    val timestamp: Long,
    val sequenceNumber: Long
) {
    fun toByteArray(): ByteArray {
        val buffer = ByteBuffer.allocate(HEADER_SIZE)
        buffer.put(type.value)
        buffer.putInt(payloadSize)
        buffer.putLong(timestamp)
        buffer.putLong(sequenceNumber)
        return buffer.array()
    }
    
    companion object {
        const val HEADER_SIZE = 21
        
        fun fromByteArray(data: ByteArray): PacketHeader {
            val buffer = ByteBuffer.wrap(data)
            val type = PacketType.fromValue(buffer.get()) 
                ?: throw IllegalArgumentException("Invalid packet type")
            val payloadSize = buffer.getInt()
            val timestamp = buffer.getLong()
            val sequenceNumber = buffer.getLong()
            return PacketHeader(type, payloadSize, timestamp, sequenceNumber)
        }
    }
}
