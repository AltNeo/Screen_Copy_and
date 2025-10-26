# Project File Structure

```
PhoneToTabletMirror/
├── app-phone/
│   ├── capture/ – ScreenCaptureManager, MediaProjectionService
│   ├── encode/ – VideoEncoder, EncoderConfig, HardwareEncoderSelector
│   ├── usb/ – UsbConnectionManager, UsbDataTransmitter
│   ├── input/ – AccessibilityInputService, InputInjector
│   ├── ui/, viewmodel/, di/
│   └── MirrorApplication.kt
│
├── app-tablet/
│   ├── decode/ – VideoDecoder, DecoderConfig
│   ├── render/ – VideoRenderer, SurfaceManager
│   ├── usb/ – UsbDataReceiver
│   ├── input/ – TouchEventCapture, InputCommandSender
│   ├── ui/, viewmodel/, di/
│   └── MirrorApplication.kt
│
├── shared/
│   ├── models/ – VideoFrame, InputEvent, StreamConfig
│   ├── protocol/ – PacketHeader, PacketType, ProtocolConstants
│   ├── utils/ – BufferPool, LatencyTracker
│   └── build.gradle.kts
└── settings.gradle.kts, build.gradle.kts, gradle.properties
```

This modular design isolates responsibilities, improves testability, and allows independent development of phone/tablet apps.

