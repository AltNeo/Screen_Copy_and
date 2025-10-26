package com.mirror.shared.protocol

/**
 * Constants for USB communication and transfer configuration
 */
object ProtocolConstants {
    // USB Configuration
    const val USB_TIMEOUT_MS = 1000
    const val USB_BULK_TRANSFER_SIZE = 16384 // 16KB chunks
    const val MAX_FRAME_SIZE = 524288 // 512KB
    
    // Connection
    const val HEARTBEAT_INTERVAL_MS = 5000L
    const val CONNECTION_TIMEOUT_MS = 10000L
    
    // Buffer Configuration
    const val BUFFER_POOL_SIZE = 10
    const val MAX_QUEUE_SIZE = 30
    
    // Encoder/Decoder
    const val ENCODER_TIMEOUT_US = 10000L
    const val DECODER_TIMEOUT_US = 10000L
}
