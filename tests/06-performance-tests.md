# Performance & Latency Tests

## 6.1 LatencyTrackerTest
Measures time differences between `markStart` and `markEnd` calls to ensure responsiveness.

### Key Features
- Graceful handling of missing events
- Concurrent access safety
- Overwrite behavior validation

## 6.2 BufferPoolPerformanceTest
Benchmarks buffer pool efficiency against direct allocations.

### Metrics Captured
- Allocation vs reuse performance
- Threaded acquisition timing
- Memory usage efficiency
