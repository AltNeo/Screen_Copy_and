# Gradle & CI Configuration

## 7.1 Gradle Test Options
```kotlin
android {
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            isReturnDefaultValues = true
        }
        execution = "ANDROIDX_TEST_ORCHESTRATOR"
    }
}
```

## 7.2 JaCoCo Coverage
- XML + HTML reports generated via `jacocoTestReport`
- Coverage thresholds:
  - **Min:** 85% total
  - **Per-class:** ≥80%

## 7.3 CI Workflow (GitHub Actions)
Automated with `.github/workflows/tests.yml`:

Steps:
1. Checkout code  
2. Set up JDK 17  
3. Run tests and coverage  
4. Upload reports  
5. Comment results in PRs  
