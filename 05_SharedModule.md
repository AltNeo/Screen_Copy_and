# Shared Module

Contains all communication, protocol, and model classes for both apps.

### 📦 Models
- `VideoFrame.kt` — Represents encoded video data with timestamp & sequence.
- `InputEvent.kt` — Encapsulates touch, scroll, and key events.
- `StreamConfig.kt` — Defines resolution, bitrate, FPS, codec profile.

### 🔌 Protocol
- `PacketHeader.kt` — Metadata for transmitted data packets.
- `PacketType.kt` — Enum for differentiating video, input, and control packets.
- `ProtocolConstants.kt` — USB and transfer configuration (timeouts, chunk sizes).

### ⚙️ Utilities
- **BufferPool** — Efficient buffer reuse to avoid garbage collection stalls.
- **LatencyTracker** — Logs latency per operation for profiling.

