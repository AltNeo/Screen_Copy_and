package com.mirror.phone.capture

import android.content.Context
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.view.Surface
import com.mirror.shared.models.StreamConfig
import timber.log.Timber
// import javax.inject.Inject
// import javax.inject.Singleton

// @Singleton
class ScreenCaptureManager(
    private val context: Context
) {
    private var mediaProjection: MediaProjection? = null
    private var virtualDisplay: VirtualDisplay? = null
    
    fun startCapture(
        resultCode: Int,
        data: android.content.Intent,
        config: StreamConfig,
        surface: Surface
    ): Boolean {
        return try {
            val projectionManager = context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) 
                as MediaProjectionManager
            
            mediaProjection = projectionManager.getMediaProjection(resultCode, data)
            
            virtualDisplay = mediaProjection?.createVirtualDisplay(
                "PhoneMirror",
                config.width,
                config.height,
                context.resources.configuration.densityDpi,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                surface,
                null,
                null
            )
            
            Timber.d("Screen capture started: ${config.width}x${config.height}")
            true
        } catch (e: Exception) {
            Timber.e(e, "Failed to start screen capture")
            false
        }
    }
    
    fun stopCapture() {
        virtualDisplay?.release()
        virtualDisplay = null
        mediaProjection?.stop()
        mediaProjection = null
        Timber.d("Screen capture stopped")
    }
    
    fun isCapturing(): Boolean = mediaProjection != null
}
