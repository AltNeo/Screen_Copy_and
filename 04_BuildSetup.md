# Build & Dependency Setup

### Root build.gradle.kts
```kotlin
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("com.android.library") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    id("com.google.dagger.hilt.android") version "2.48" apply false
}
```

### Key Dependencies
```kotlin
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
implementation("com.google.dagger:hilt-android:2.48")
kapt("com.google.dagger:hilt-compiler:2.48")
implementation("com.jakewharton.timber:timber:5.0.1")
implementation(project(":shared"))
```

### Compile Configuration
- **compileSdk:** 34  
- **minSdk:** 21  
- **targetSdk:** 34  
- **jvmTarget:** 17  
- **C++ Optional:** via CMake for encoder optimization.

