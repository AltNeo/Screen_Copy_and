# Phone App (Source)

The phone app captures the display, encodes it into H.264, and transmits the video stream to the tablet over USB.

### 🧠 Core Components
| Component | Description |
|------------|-------------|
| `ScreenCaptureManager` | Starts MediaProjection for screen capture. |
| `MediaProjectionService` | Foreground service managing active capture. |
| `VideoEncoder` | Hardware H.264 encoder with low-latency configuration. |
| `UsbDataTransmitter` | Sends encoded frames to tablet via USB. |
| `InputInjector` | Injects control inputs received from tablet. |

### ⚙️ Encoding Configuration Example
```kotlin
StreamConfig(
    width = 1920,
    height = 1080,
    fps = 60,
    bitrate = 10_000_000,
    codecName = "video/avc"
)
```

### 🔋 Optimization
- Low-latency encoder mode on Android 11+.
- Frame buffer pooling with `BufferPool`.
- Background coroutine collection for video frames.

