package com.mirror.phone.encode

import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.os.Build
import android.view.Surface
import com.mirror.shared.models.StreamConfig
import com.mirror.shared.models.VideoFrame
import com.mirror.shared.protocol.ProtocolConstants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import timber.log.Timber
import java.nio.ByteBuffer
// import javax.inject.Inject

class VideoEncoder {
    private var encoder: MediaCodec? = null
    private var inputSurface: Surface? = null
    private var sequenceNumber = 0L
    
    fun configure(config: StreamConfig): Surface? {
        return try {
            val format = MediaFormat.createVideoFormat(
                config.codecName,
                config.width,
                config.height
            ).apply {
                setInteger(MediaFormat.KEY_COLOR_FORMAT, config.colorFormat)
                setInteger(MediaFormat.KEY_BIT_RATE, config.bitrate)
                setInteger(MediaFormat.KEY_FRAME_RATE, config.fps)
                setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, config.iFrameInterval)
                
                // Low latency configuration
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    setInteger(MediaFormat.KEY_LOW_LATENCY, 1)
                }
                setInteger(MediaFormat.KEY_PRIORITY, 0) // Realtime priority
            }
            
            encoder = MediaCodec.createEncoderByType(config.codecName).apply {
                configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
                inputSurface = createInputSurface()
                start()
            }
            
            Timber.d("Encoder configured: ${config.width}x${config.height} @ ${config.fps}fps")
            inputSurface
        } catch (e: Exception) {
            Timber.e(e, "Failed to configure encoder")
            null
        }
    }
    
    fun encodeFrames(): Flow<VideoFrame> = flow {
        val bufferInfo = MediaCodec.BufferInfo()
        val encoder = this@VideoEncoder.encoder ?: return@flow
        
        while (true) {
            try {
                val outputBufferId = encoder.dequeueOutputBuffer(
                    bufferInfo,
                    ProtocolConstants.ENCODER_TIMEOUT_US
                )
                
                when {
                    outputBufferId >= 0 -> {
                        val outputBuffer = encoder.getOutputBuffer(outputBufferId)
                        
                        if (outputBuffer != null && bufferInfo.size > 0) {
                            val isKeyFrame = (bufferInfo.flags and MediaCodec.BUFFER_FLAG_KEY_FRAME) != 0
                            
                            val frame = VideoFrame(
                                data = outputBuffer.duplicate(),
                                timestamp = System.currentTimeMillis(),
                                sequenceNumber = sequenceNumber++,
                                isKeyFrame = isKeyFrame,
                                presentationTimeUs = bufferInfo.presentationTimeUs
                            )
                            
                            emit(frame)
                        }
                        
                        encoder.releaseOutputBuffer(outputBufferId, false)
                        
                        if ((bufferInfo.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
                            break
                        }
                    }
                    outputBufferId == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                        Timber.d("Encoder output format changed")
                    }
                }
            } catch (e: Exception) {
                Timber.e(e, "Error during encoding")
                break
            }
        }
    }
    
    fun release() {
        try {
            inputSurface?.release()
            encoder?.stop()
            encoder?.release()
        } catch (e: Exception) {
            Timber.e(e, "Error releasing encoder")
        }
        inputSurface = null
        encoder = null
        Timber.d("Encoder released")
    }
}
