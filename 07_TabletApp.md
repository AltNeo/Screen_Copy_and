# Tablet App (Receiver)

Receives the H.264 video stream from the phone, decodes, renders, and sends back input.

### 🧩 Core Components
| Component | Description |
|------------|-------------|
| `VideoDecoder` | Hardware decoding via `MediaCodec`. |
| `VideoRenderer` | Draws decoded frames onto `SurfaceView`. |
| `UsbDataReceiver` | Listens to USB data stream. |
| `InputCommandSender` | Sends back touch & key events. |

### 📺 Rendering Flow
```
USB Bulk Data → Decode → SurfaceView → Display
```

### 🖐 Input Capture
The tablet captures touch input using `TouchEventCapture.kt`, serializes it via shared protocol, and transmits it back over USB.

