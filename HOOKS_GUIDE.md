# Cucumber Hooks Guide

## Overview

Cucumber Hooks are special methods that run at specific times during test execution. They are used to set up preconditions and clean up after test scenarios without being explicitly called in step definitions.

## File Location

```
src/test/java/com/api/automation/stepDefinitions/Hooks.java
```

## Hook Types & Order

### Execution Sequence

```
┌─────────────────────────────────────────────────────┐
│         TEST SUITE INITIALIZATION                    │
├─────────────────────────────────────────────────────┤
│ @Before(order=0) → initializeReport()               │
│   - Initialize SparkReport for entire suite         │
│   - Runs ONCE at the start                          │
└─────────────────────────────────────────────────────┘
                        ↓
┌─────────────────────────────────────────────────────┐
│      SCENARIO 1 SETUP & EXECUTION                    │
├─────────────────────────────────────────────────────┤
│ @Before(order=1) → beforeScenario()                 │
│   - Create test instance for scenario               │
│   - Runs BEFORE each scenario                       │
├─────────────────────────────────────────────────────┤
│ [SCENARIO STEPS EXECUTE]                            │
├─────────────────────────────────────────────────────┤
│ @After(order=1) → afterScenario()                   │
│   - Log pass/fail status                            │
│   - Runs AFTER each scenario                        │
└─────────────────────────────────────────────────────┘
                        ↓
            [REPEAT FOR EACH SCENARIO]
                        ↓
┌─────────────────────────────────────────────────────┐
│      TEST SUITE CLEANUP                             │
├─────────────────────────────────────────────────────┤
│ @After(order=0) → flushReport()                     │
│   - Flush report and generate HTML                  │
│   - Runs ONCE at the end                            │
└─────────────────────────────────────────────────────┘
```

## Hook Details

### 1. initializeReport() - Suite Initialization

```java
@Before(order = 0)
public void initializeReport() {
    synchronized (LOCK) {
        if (!reportInitialized) {
            // Clean up old reports before initializing new one
            cleanupOldReports();
            
            SparkReportManager.initializeReport();
            LoggerUtil.info("SparkReport initialized for test suite");
            reportInitialized = true;
            scenarioExecutionCount = 0;
        }
    }
}
```

**Purpose:**
- Cleans up old HTML report files from previous test runs
- Initializes the Extent Report system once for the entire test suite
- Creates report directory if it doesn't exist
- Sets up report configuration and styling
- Uses synchronization to prevent race conditions in concurrent execution

**Key Features:**
- **Automatic Cleanup**: Deletes all old `APITestReport_*.html` files before starting new run
- **Fresh Reports**: Ensures each test run has a clean slate
- **Thread-Safe**: Uses synchronized locks to prevent multiple initializations
- **Smart Filtering**: Preserves other files like `cucumber-report.json`

**When it runs:**
- Once at the very beginning (before any scenario)
- Automatically cleans up previous reports
- Logs each deleted file for audit trail

**Why order=0:**
- Highest priority, ensures report cleanup and initialization happens before other hooks

---

### Cleanup Method - cleanupOldReports()

```java
private static void cleanupOldReports() {
    File reportsDir = new File(System.getProperty("user.dir") + "/reports");
    if (reportsDir.exists() && reportsDir.isDirectory()) {
        File[] htmlFiles = reportsDir.listFiles((dir, name) -> 
            name.endsWith(".html") && name.startsWith("APITestReport_"));
        
        if (htmlFiles != null && htmlFiles.length > 0) {
            for (File file : htmlFiles) {
                if (file.delete()) {
                    LoggerUtil.info("Cleaned up old report: " + file.getName());
                }
            }
        }
    }
}
```

**Purpose:**
- Safely removes old test report files
- Filters by name pattern to avoid deleting other HTML files
- Provides logging for each deleted file
- Handles missing directory gracefully

---

### 2. beforeScenario() - Scenario Setup

```java
@Before(order = 1)
public void beforeScenario(io.cucumber.java.Scenario scenario) {
    SparkReportManager.createTest(scenario.getName(), scenario.getId());
    LoggerUtil.info("Test created: " + scenario.getName());
}
```

**Purpose:**
- Creates a test instance in the report for each scenario
- Captures scenario metadata (name, ID)
- Initializes logging for the scenario

**When it runs:**
- Before each scenario execution

**Parameters:**
- `scenario` - Cucumber Scenario object containing scenario metadata

---

### 3. afterScenario() - Scenario Teardown

```java
@After(order = 1)
public void afterScenario(io.cucumber.java.Scenario scenario) {
    if (scenario.isFailed()) {
        SparkReportManager.logFail("Test failed: " + scenario.getName());
        LoggerUtil.error("Test failed: " + scenario.getName());
    } else {
        SparkReportManager.logPass("Test passed: " + scenario.getName());
        LoggerUtil.info("Test passed: " + scenario.getName());
    }
}
```

**Purpose:**
- Logs the final status of each scenario
- Records pass/fail in both report and logs
- Provides clear status information for each test

**When it runs:**
- After each scenario (regardless of pass/fail)

**Automatic Failure Detection:**
- Uses `scenario.isFailed()` to automatically detect failures
- No need to manually check assertion results

---

### 4. beforeScenario() - Scenario Counter

```java
@Before(order = 1)
public void beforeScenario(io.cucumber.java.Scenario scenario) {
    synchronized (LOCK) {
        scenarioExecutionCount++;
    }
    SparkReportManager.createTest(scenario.getName(), scenario.getId());
    LoggerUtil.info("Test created: " + scenario.getName());
}
```

**Purpose:**
- Increments thread-safe counter for scenario tracking
- Creates a test instance in the report for each scenario
- Enables smart report flushing after all scenarios complete

**Key Features:**
- **Scenario Counting**: Increments counter in synchronized block
- **Thread-Safe**: Uses locks to ensure accurate count in concurrent execution
- **Timing-Independent**: Works regardless of scenario execution order

**When it runs:**
- Before each scenario execution
- Counter used later to determine when to flush report

---

### 5. afterScenario() - Scenario Teardown

```java
@After(order = 1)
public void afterScenario(io.cucumber.java.Scenario scenario) {
    if (scenario.isFailed()) {
        SparkReportManager.logFail("Test failed: " + scenario.getName());
        LoggerUtil.error("Test failed: " + scenario.getName());
    } else {
        SparkReportManager.logPass("Test passed: " + scenario.getName());
        LoggerUtil.info("Test passed: " + scenario.getName());
    }
}
```

**Purpose:**
- Logs the final status of each scenario
- Records pass/fail in both report and logs
- Provides clear status information for each test

**When it runs:**
- After each scenario (regardless of pass/fail)

**Automatic Failure Detection:**
- Uses `scenario.isFailed()` to automatically detect failures
- No need to manually check assertion results

---

### 6. flushReport() - Suite Completion

```java
@After(order = 0)
public void flushReport() {
    synchronized (LOCK) {
        if (scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT) {
            SparkReportManager.flushReport();
            LoggerUtil.info("SparkReport flushed after " + 
                           scenarioExecutionCount + " scenarios");
        }
    }
}
```

**Purpose:**
- Finalizes and generates the consolidated HTML report
- Only writes report when ALL scenarios have completed
- Ensures single report file containing all test results

**Key Features:**
- **Scenario Counting**: Checks counter before flushing
- **Single Report**: Only flushes once, after all scenarios
- **Complete Results**: Report contains all test data from entire suite
- **Thread-Safe**: Uses synchronized locks for concurrent safety

**When it runs:**
- Once at the very end (after all scenarios complete)
- Only when scenario counter reaches EXPECTED_SCENARIO_COUNT

**Why order=0:**
- Lowest priority (runs last), ensures all other cleanup completes first
- Allows all afterScenario hooks to finish before report generation

---

## Understanding Hook Order

Hooks with the **same type** (@Before or @After) execute in **order** priority:

```
@Before Execution:
  order = 0 → First (cleanup happens first)
  order = 1 → Second (scenario counting happens second)

@After Execution:
  order = 0 → Last (report flushing happens last)
  order = 1 → Second to last (status logging)
```

**Key Point:** @After hooks run in REVERSE order for proper cleanup sequencing.

### Hook Execution Flow

```
SUITE START
    ↓
initializeReport() [order=0]
  → cleanupOldReports() deletes old reports
  → Initialize SparkReport (once)
  → scenarioExecutionCount = 0
    ↓
FOR EACH SCENARIO:
  beforeScenario() [order=1]
    → scenarioExecutionCount++
    → Create test instance
      ↓
  [SCENARIO STEPS EXECUTE]
      ↓
  afterScenario() [order=1]
    → Log pass/fail status
    ↓
flushReport() [order=0]
  → Check if scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT
  → IF YES: Generate consolidated HTML report (once)
  → IF NO: Skip (not yet ready to flush)
    ↓
SUITE END
```

---

## Scenario Counting Mechanism

The framework uses a thread-safe counter to track scenario execution and know when to generate the final report:

```java
// Static fields in Hooks.java
private static volatile int scenarioExecutionCount = 0;
private static final int EXPECTED_SCENARIO_COUNT = 6;
private static final Object LOCK = new Object();
private static volatile boolean reportInitialized = false;

// In beforeScenario() - increment counter
@Before(order = 1)
public void beforeScenario(io.cucumber.java.Scenario scenario) {
    synchronized (LOCK) {
        scenarioExecutionCount++;  // Incremented for each scenario
    }
    // ... rest of method
}

// In flushReport() - check counter before flushing
@After(order = 0)
public void flushReport() {
    synchronized (LOCK) {
        if (scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT) {
            // All scenarios done, safe to flush report
            SparkReportManager.flushReport();
        }
    }
}
```

**Why this approach:**
- ✅ Reliable: Works regardless of scenario execution order
- ✅ Concurrent-Safe: Uses synchronized blocks for thread safety
- ✅ Configurable: Adjust `EXPECTED_SCENARIO_COUNT` for different test suites
- ✅ Observable: Counter logged for debugging

**Configuration:**
If you add or remove scenarios, update this constant in Hooks.java:
```java
private static final int EXPECTED_SCENARIO_COUNT = 6;  // Change to match scenario count
```

---

## Benefits of Using Hooks

| Aspect | Before | After |
|--------|--------|-------|
| **Eliminates Repetition** | No need to initialize in every step | No need to cleanup in every step |
| **Clear Separation** | Setup logic isolated from test logic | Cleanup logic separated from assertions |
| **Maintainability** | Changes to setup only in one place | Changes to cleanup only in one place |
| **Automatic Execution** | Guaranteed to run before scenarios | Guaranteed to run after scenarios |
| **Failure Handling** | Setup errors prevent scenario execution | Cleanup runs even if scenario fails |

---

## Step Definitions (No Setup/Teardown)

The [LibraryAPISteps.java](../src/test/java/com/api/automation/stepDefinitions/LibraryAPISteps.java) file now contains **only step implementations**:

```java
@Given("User wants to search for a book with title {string}")
public void userSearchesForBook(String bookTitle) {
    // Step implementation only
}

@When("User calls the search book API with title {string}")
public void userCallsSearchBookAPI(String bookTitle) {
    // Step implementation only
}

@Then("User gets a successful response with status code {int}")
public void userGetsSuccessfulResponse(int expectedStatusCode) {
    // Step implementation only
}
```

**Advantages:**
- Each file has a single responsibility
- Step definitions are cleaner and shorter
- Hooks handle all setup/teardown concerns
- Easier to maintain and debug

---

## Report Generation

### Single Consolidated Report

The framework generates **ONE comprehensive HTML report per test suite run**:

```
reports/APITestReport_YYYY_MM_DD_HH_MM_SS.html
```

**Features:**
- ✅ All scenarios in single file (not separate per-scenario)
- ✅ Complete test execution summary
- ✅ Individual scenario details
- ✅ Pass/Fail status for each scenario
- ✅ API response data and logs
- ✅ Response times and performance metrics
- ✅ Consolidated timestamp

**Benefits of Single Report:**
- Easier sharing with stakeholders
- Better overview of entire test suite
- Professional appearance
- Simplified report management

### Automatic Report Cleanup

Before each test run, the framework automatically:
1. Deletes all old `APITestReport_*.html` files
2. Preserves other report files (e.g., `cucumber-report.json`)
3. Logs each cleanup operation
4. Initializes fresh report for new run

**Example Console Output:**
```
Cleaned up old report: APITestReport_2026_01_23_08_04_06.html
SparkReport initialized for test suite
[6 scenarios execute]
SparkReport flushed after 6 scenarios
```

### View Report

```bash
# After running tests, open the latest report:
start reports/APITestReport_*.html

# Or on Linux/Mac:
open reports/APITestReport_*.html
```

---

## Adding New Hooks

To add additional hooks (e.g., for taking screenshots on failure):

```java
@After
public void takeScreenshotOnFailure(io.cucumber.java.Scenario scenario) {
    if (scenario.isFailed()) {
        // Take screenshot
        // Attach to report
    }
}
```

**Important:** Ensure meaningful order if multiple hooks of same type exist.

---

## Best Practices

1. **Order Matters** - Use explicit `order` parameter for clarity
2. **Single Responsibility** - Each hook should do one thing
3. **Exception Handling** - Handle exceptions in hooks gracefully
4. **Logging** - Always log hook execution for debugging
5. **No Hard-Coded Values** - Use configuration for paths and settings
6. **Documentation** - Add JavaDoc comments explaining each hook

---

## Reference

- **Cucumber Documentation:** https://cucumber.io/docs/cucumber/
- **Hooks:** https://cucumber.io/docs/cucumber/api/reference/
- **ExtentReports:** https://www.extentreports.com/
