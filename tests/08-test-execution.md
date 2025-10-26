# Test Execution Commands

## 8.1 Local Commands
```bash
./gradlew testDebugUnitTest --info
./gradlew testDebugUnitTest --tests "*VideoEncoderTest.initialize*"
./gradlew testDebugUnitTest --continuous
./gradlew clean testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

## 8.2 IDE Integration
- Configure Android Studio to run JUnit suites
- Enable coverage runner
- View test results and logs inline
