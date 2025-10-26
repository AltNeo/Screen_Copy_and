# Phone App Tests

## 3.1 ScreenCaptureManagerTest
Validates lifecycle of screen capture management including permission intents and virtual display creation.

### Scenarios
- Intent creation success
- Null projection failure
- Virtual display creation errors
- State update after stop

## 3.2 VideoEncoderTest
Ensures proper initialization and teardown of the encoder pipeline.

### Checks
- Valid codec selection and initialization
- Error handling on codec failure
- Resource cleanup under exceptions

## 3.3 HardwareEncoderSelectorTest
Verifies encoder preference logic (Qualcomm > NVIDIA > Generic).

### Edge Cases
- Excludes software encoders
- Throws exception when no encoder matches

## 3.4 UsbConnectionManagerTest
Tests USB connection lifecycle and state flow updates.

### Includes
- State initialization  
- Permission request logic  
- Connection teardown and cleanup safety  
