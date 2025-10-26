package com.mirror.phone.encode

import android.media.MediaCodec
import android.media.MediaFormat
import android.view.Surface
import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.mirror.shared.models.StreamConfig
import io.mockk.Runs
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class VideoEncoderTest {

    @After
    fun teardown() {
        unmockkAll()
    }

    @Test
    fun `configure returns surface when codec initializes`() {
        mockkStatic("android.media.MediaCodec")
        val codec = mockk<MediaCodec>(relaxed = true)
        val surface = mockk<Surface>(relaxed = true)

        every { MediaCodec.createEncoderByType(any()) } returns codec
        every { codec.createInputSurface() } returns surface
        every { codec.configure(any<MediaFormat>(), null, null, any()) } returns Unit
        every { codec.start() } returns Unit

        val encoder = VideoEncoder()
        val got = encoder.configure(StreamConfig.DEFAULT_720P)

        assertThat(got).isNotNull()
        assertThat(got).isEqualTo(surface)
    }

    @Test
    fun `configure returns null on codec failure`() {
        mockkStatic("android.media.MediaCodec")
        every { MediaCodec.createEncoderByType(any()) } throws RuntimeException("fail")

        val encoder = VideoEncoder()
        val got = encoder.configure(StreamConfig.DEFAULT_720P)
        assertThat(got).isNull()
    }

    @Test
    fun `encodeFrames completes when encoder not configured`() = runTest {
        val encoder = VideoEncoder()
        encoder.encodeFrames().test {
            awaitComplete()
        }
    }

    @Test
    fun `release without configure does not crash`() {
        val encoder = VideoEncoder()
        encoder.release()
    }
}

