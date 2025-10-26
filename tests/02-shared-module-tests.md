# Shared Module Tests

## 2.1 VideoFrameTest
Tests creation, validation, and cleanup of `VideoFrame` objects.

### Key Assertions
- Valid frame attributes (width, height, timestamp)
- Handles zero-dimension frames safely
- Verifies buffer release without data loss

### Example
```kotlin
@Test fun `videoFrame creation with valid parameters`() {
    val data = ByteBuffer.allocate(1024)
    val frame = VideoFrame(data, System.currentTimeMillis(), true, 1920, 1080, 1L)
    assertThat(frame.isKeyFrame).isTrue()
}
```

## 2.2 PacketHeaderTest
Ensures proper serialization/deserialization of protocol headers.

### Highlights
- Validates fixed byte size (21 bytes)
- Preserves data integrity
- Throws exception for invalid types

## 2.3 BufferPoolTest
Tests `BufferPool` initialization, reuse, and concurrency safety.

### Coverage
- Buffer reuse verification  
- Clear and reacquire logic  
- Concurrent access handling with threads  
