# Integration Tests

## 5.1 ScreenMirrorIntegrationTest
Integration coverage for `ScreenCaptureManager` and `UsbConnectionManager` components using **Robolectric**.

### Goals
- Ensure no crashes during initialization
- Validate consistent `StreamConfig` checks
- Lifecycle management across capture and connection layers
- Cleanup reliability

### Example
```kotlin
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class ScreenMirrorIntegrationTest { ... }
```
