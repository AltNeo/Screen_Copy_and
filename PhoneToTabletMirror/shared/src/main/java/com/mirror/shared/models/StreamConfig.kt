package com.mirror.shared.models

/**
 * Configuration for video stream encoding/decoding
 */
data class StreamConfig(
    val width: Int = 1920,
    val height: Int = 1080,
    val fps: Int = 60,
    val bitrate: Int = 10_000_000, // 10 Mbps
    val iFrameInterval: Int = 1, // Key frame interval in seconds
    val codecName: String = "video/avc", // H.264
    val colorFormat: Int = 0x7F000789 // COLOR_FormatSurface
) {
    companion object {
        val DEFAULT_1080P = StreamConfig()
        val DEFAULT_720P = StreamConfig(
            width = 1280,
            height = 720,
            bitrate = 6_000_000
        )
    }
}
