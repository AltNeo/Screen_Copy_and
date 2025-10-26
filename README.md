# PhoneToTabletMirror

**PhoneToTabletMirror** is a production-grade Android system that mirrors a phone display to a tablet through a USB-C to USB-C connection.  
It’s optimized for **low-latency performance (50–100 ms)** and real-time interaction, designed for gaming, media, and productivity mirroring.

---

## 🚀 Modules Overview

| Module | Description |
|--------|--------------|
| **app-phone** | Source app that captures, encodes, and streams the phone display. |
| **app-tablet** | Receiver app that decodes, renders, and interacts with the mirrored stream. |
| **shared** | Common models, protocol definitions, and utilities shared by both apps. |

---

## ⚙️ Tech Stack

- **Language:** Kotlin (Android Native)
- **Performance Layer:** Optional C++ (NDK r25c+) for encoder optimization
- **Architecture:** MVVM + Hilt Dependency Injection
- **Video Codec:** H.264 hardware-accelerated via MediaCodec
- **Connection:** USB-C to USB-C (OTG/Accessory Mode)
- **Async Operations:** Kotlin Coroutines + StateFlow/SharedFlow

---

## 📊 Performance Targets
- Latency: 50–100 ms
- Frame Rate: 60 FPS
- Resolution: 1080p (Configurable)
- Bitrate: 8–12 Mbps (Configurable)

---

## 🧠 Key Highlights
- MediaProjection + MediaCodec for high-performance screen capture.
- Foreground service for compliance and stability.
- USB Bulk Transfer for stable and fast data flow.
- Buffer pooling and coroutines for minimal GC overhead.

