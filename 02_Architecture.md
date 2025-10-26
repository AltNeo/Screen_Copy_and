# Architecture

### 🧩 Overview
The project has two independent Android apps:
- **Phone App (Source):** Captures, encodes, and transmits screen frames.
- **Tablet App (Display):** Receives, decodes, and renders frames in real time.

### 🔄 Data Flow
```
[Phone: MediaProjection] → [MediaCodec Encoder] → [USB Transmission]
   → [Tablet: USB Receiver] → [MediaCodec Decoder] → [Surface Renderer]
```

### 🧱 Core Layers
| Layer | Component | Description |
|--------|------------|-------------|
| Capture | `MediaProjectionService` | Captures device screen frames. |
| Encode | `VideoEncoder` | Compresses using H.264 hardware codec. |
| Transfer | `UsbDataTransmitter` | Streams encoded data via USB. |
| Decode | `VideoDecoder` | Decodes stream with hardware acceleration. |
| Render | `VideoRenderer` | Displays video via `SurfaceView`. |
| Input | `InputInjector` / `TouchEventCapture` | Manages touch and control signals. |

### 🧩 Design Patterns
- **MVVM Architecture** using Hilt DI.
- **Coroutines and StateFlow** for asynchronous streaming.
- **Buffer pooling** via `BufferPool` for efficient memory reuse.

