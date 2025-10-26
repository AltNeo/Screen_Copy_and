# Flow-Based Reactive Tests

## 4.1 VideoFrame Flow Tests
Use **Turbine** to validate emission and completion behavior in reactive flows.

### Tested Behaviors
- Emission order maintenance
- Replay buffer correctness
- Handling multiple subscribers
- Overflow buffer trimming

## 4.2 Connection State Flow Tests
Checks state transitions and conflation behavior of `MutableStateFlow`.

### Focus
- Emits correct sequence (Disconnected → Connecting → Connected → Error)
- Handles rapid emissions correctly
- Validates equality between `ConnectionState` types
