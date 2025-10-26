# Project Overview

The **PhoneToTabletMirror** project enables seamless mirroring between Android devices using USB connections with **real-time interaction**.

### 🎯 Objectives
- Mirror a phone’s display to a tablet.
- Maintain latency under 100 ms.
- Support full-resolution mirroring at 60 FPS.
- Allow tablet touch inputs to control the phone.

### 🔧 Key Features
- **Real-time Mirroring:** 30–60 FPS video stream via H.264 codec.
- **Bidirectional Input:** Tablet sends touch gestures back to the phone.
- **Automatic Connection Management:** Detect and connect via USB automatically.
- **Configurable Quality:** Resolution, bitrate, and FPS are user-adjustable.

### 📱 Requirements
| Component | Version |
|------------|----------|
| **Min SDK** | 21 (Android 5.0 - MediaProjection support) |
| **Target SDK** | 34 |
| **Gradle** | 8.2+ (Kotlin DSL) |
| **NDK** | r25c or newer (optional) |
| **IDE** | Android Studio Hedgehog (2023.1.1)+ |

