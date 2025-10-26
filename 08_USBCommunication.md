# USB Communication Layer

USB is used for full-duplex data streaming between devices.

### 🔌 Protocol
Each transfer includes:
- **Header:** `PacketHeader` with packet type and payload size.
- **Payload:** Frame or input event data.

| Constant | Value | Description |
|-----------|--------|-------------|
| `USB_TIMEOUT_MS` | 1000 | Timeout for bulk transfers |
| `USB_BULK_TRANSFER_SIZE` | 16384 | Chunk size for streaming |
| `MAX_FRAME_SIZE` | 512 KB | Frame size limit |

### 🧱 Components
- **Phone:** `UsbConnectionManager`, `UsbDataTransmitter`
- **Tablet:** `UsbDataReceiver`
- All use Kotlin coroutines for async read/write operations.

