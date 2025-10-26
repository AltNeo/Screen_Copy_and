package com.mirror.phone.capture

import android.content.Context
import android.content.Intent
import android.hardware.display.VirtualDisplay
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.view.Surface
import androidx.test.core.app.ApplicationProvider
import com.google.common.truth.Truth.assertThat
import com.mirror.shared.models.StreamConfig
import io.mockk.*
import org.junit.After
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class ScreenCaptureManagerTest {

    @After
    fun teardown() {
        unmockkAll()
    }

    @Test
    fun `startCapture configures projection and virtual display`() {
        val realContext = ApplicationProvider.getApplicationContext<Context>()
        val context = spyk(realContext)

        val projectionManager = mockk<MediaProjectionManager>()
        every { context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) } returns projectionManager

        val projection = mockk<MediaProjection>()
        every { projectionManager.getMediaProjection(any(), any()) } returns projection

        val virtualDisplay = mockk<VirtualDisplay>()
        every { projection.createVirtualDisplay(any(), any(), any(), any(), any(), any(), any(), any()) } returns virtualDisplay

        val surface = mockk<Surface>(relaxed = true)
        val sut = ScreenCaptureManager(context)

        val ok = sut.startCapture(
            resultCode = 1,
            data = Intent(),
            config = StreamConfig.DEFAULT_720P,
            surface = surface
        )

        assertThat(ok).isTrue()
        assertThat(sut.isCapturing()).isTrue()

        sut.stopCapture()
        assertThat(sut.isCapturing()).isFalse()
    }

    @Test
    fun `startCapture returns false on exception`() {
        val realContext = ApplicationProvider.getApplicationContext<Context>()
        val context = spyk(realContext)

        val projectionManager = mockk<MediaProjectionManager>()
        every { context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) } returns projectionManager
        every { projectionManager.getMediaProjection(any(), any()) } throws RuntimeException("boom")

        val surface = mockk<Surface>(relaxed = true)
        val sut = ScreenCaptureManager(context)

        val ok = sut.startCapture(1, Intent(), StreamConfig.DEFAULT_720P, surface)
        assertThat(ok).isFalse()
        assertThat(sut.isCapturing()).isFalse()
    }
}

