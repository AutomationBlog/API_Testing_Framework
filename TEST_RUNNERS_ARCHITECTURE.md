# Test Runner Architecture & Implementation Summary

## Overview

The API Testing Framework now supports **4 different test runners** organized in a single `testrunner` folder with **separate hooks for each framework**. This architecture provides flexibility, maintainability, and prevents script/reporting conflicts.

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│           API Testing Framework - Test Runners              │
└─────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────────────┐
│                         Test Execution Layer                         │
├──────────────────────────────────────────────────────────────────────┤
│                                                                      │
│  ┌─────────────────────┐         ┌─────────────────────────────┐   │
│  │  BDD Tests (Cucumber)         │  Direct Unit Tests         │   │
│  ├─────────────────────┤         ├─────────────────────────────┤   │
│  │ • Feature Files     │         │ • No Feature Files          │   │
│  │ • Step Definitions  │         │ • Direct API Testing        │   │
│  │ • Scenario-based    │         │ • Method-based Execution    │   │
│  └──┬────────────────┬─┘         └──┬──────────────────────┬──┘   │
│     │                │               │                      │       │
│  ┌──▼─────────────┐  │         ┌────▼──┐          ┌─────────▼──┐  │
│  │ TestNG Runner  │  │         │TestNG │          │  JUnit     │  │
│  │CucumberTestNG  │  │         │Runner │          │  Runner    │  │
│  │    Runner      │  │         │ Lib.. │          │  Lib..API  │  │
│  │                │  │         │API    │          │  JUnit     │  │
│  │Package:        │  │         │TestNG │          │  Runner    │  │
│  │testrunner      │  │         │       │          │            │  │
│  └──────┬─────────┘  │         └───┬───┘          └─────┬──────┘  │
│         │            │             │                    │          │
│  ┌──────▼─────────┐  │         ┌───▼─────┐          ┌──▼──────┐  │
│  │  JUnit Runner  │  │         │ JUnit   │          │  JUnit  │  │
│  │Cucumber        │  │         │ Runner  │          │ Lib..   │  │
│  │  JUnit Runner  │  │         │ Lib..   │          │ API     │  │
│  │                │  │         │ API     │          │ JUnit   │  │
│  │Package:        │  │         │ JUnit   │          │ Runner  │  │
│  │testrunner      │  │         │         │          │         │  │
│  └──────┬─────────┘  │         └───┬─────┘          └────┬────┘  │
│         │            │             │                     │        │
└─────────┼────────────┼─────────────┼─────────────────────┼────────┘
          │            │             │                     │
          │            │             │                     │
┌─────────▼────────────▼──────────────▼──────────────────────▼─────┐
│                      Hooks Layer (Lifecycle)                     │
├────────────────────────────────────────────────────────────────────┤
│                                                                   │
│  ┌──────────────────────────┐      ┌──────────────────────────┐ │
│  │    TestNG Hooks          │      │    JUnit Hooks           │ │
│  │  hooks/testng/           │      │  hooks/junit/            │ │
│  │  TestNGHooks.java        │      │  JUnitHooks.java         │ │
│  │                          │      │                          │ │
│  │ • initializeReportTestNG │      │ • initializeReportJUnit  │ │
│  │ • beforeScenarioTestNG   │      │ • beforeScenarioJUnit    │ │
│  │ • afterScenarioTestNG    │      │ • afterScenarioJUnit     │ │
│  │ • flushReportTestNG      │      │ • flushReportJUnit       │ │
│  │ • Thread-safe sync       │      │ • Lightweight impl       │ │
│  └──────────────────────────┘      └──────────────────────────┘ │
│                                                                   │
└───────────────────────────────────────────────────────────────────┘
          │                                         │
          │                                         │
┌─────────▼──────────────────────────────────────────▼───────────┐
│         Shared Components (Step Definitions, APIs)              │
├───────────────────────────────────────────────────────────────────┤
│                                                                  │
│  • LibraryAPISteps.java (Shared step definitions)               │
│  • LibraryAPI.java (API client)                                 │
│  • SparkReportManager (Report generation)                       │
│                                                                  │
└───────────────────────────────────────────────────────────────────┘
          │
          │
┌─────────▼────────────────────────────────────────────────────┐
│           Reports & Outputs                                  │
├───────────────────────────────────────────────────────────────┤
│                                                              │
│ • reports/cucumber-testng-report.html                       │
│ • reports/cucumber-junit-report.html                        │
│ • reports/APITestReport_TIMESTAMP.html (Spark Report)       │
│ • reports/*.json (JSON reports for CI/CD integration)       │
│                                                              │
└───────────────────────────────────────────────────────────────┘
```

## Folder Structure

```
src/test/java/com/api/automation/
│
├── testrunner/                          ← All runners consolidated here
│   ├── CucumberTestNGRunner.java        ← Cucumber + TestNG BDD
│   ├── CucumberJUnitRunner.java         ← Cucumber + JUnit BDD
│   ├── LibraryAPITestNGRunner.java      ← Direct TestNG tests
│   └── LibraryAPIJUnitRunner.java       ← Direct JUnit tests
│
├── hooks/                                ← Framework-specific hooks
│   ├── testng/
│   │   └── TestNGHooks.java             ← TestNG-only lifecycle
│   │
│   └── junit/
│       └── JUnitHooks.java              ← JUnit-only lifecycle
│
├── stepDefinitions/                     ← Shared Cucumber steps
│   ├── LibraryAPISteps.java             ← Step implementations
│   └── Hooks.java                       ← Legacy (deprecated)
│
└── tests/                                ← Legacy (for backward compat)
    ├── LibraryAPITest.java              ← Deprecated
    ├── LibraryAPIDataDrivenTest.java    ← Deprecated
    └── CucumberTestRunner.java          ← Deprecated
```

## Implementation Details

### 1. Cucumber + TestNG Runner
**File:** `testrunner/CucumberTestNGRunner.java`
- Extends `AbstractTestNGCucumberTests`
- Glue path: `com.api.automation.hooks.testng` (TestNG-specific)
- Report: `cucumber-testng-report.html`
- Ideal for: Parallel execution, complex test scenarios

### 2. Cucumber + JUnit Runner
**File:** `testrunner/CucumberJUnitRunner.java`
- Annotated with `@RunWith(Cucumber.class)`
- Glue path: `com.api.automation.hooks.junit` (JUnit-specific)
- Report: `cucumber-junit-report.html`
- Ideal for: CI/CD pipelines, lightweight setup

### 3. Standalone TestNG Runner
**File:** `testrunner/LibraryAPITestNGRunner.java`
- TestNG annotations (@Test, @BeforeClass, @AfterClass, @BeforeMethod, @AfterMethod)
- No Cucumber/BDD - direct API testing
- Methods: testSearchBooksWithValidTitle, testGetBookDetailsWithValidId, testSearchBooksWithNonExistentBook
- Integrates with SparkReportManager

### 4. Standalone JUnit Runner
**File:** `testrunner/LibraryAPIJUnitRunner.java`
- JUnit 4 annotations (@Test, @BeforeClass, @Before, @After, @AfterClass)
- No Cucumber/BDD - direct API testing
- Same test methods as TestNG version
- Integrates with SparkReportManager

## Hook Isolation Strategy

### Problem Solved
- **Script Isolation**: Each framework has its own hooks to prevent cross-framework conflicts
- **Report Integrity**: Separate report generators prevent data corruption
- **Execution Safety**: Framework-specific lifecycle ensures correct test flow

### Hook Packages
```
hooks/
├── testng/TestNGHooks.java
│   └── Used by: CucumberTestNGRunner, CucumberOptions glue path
│
└── junit/JUnitHooks.java
    └── Used by: CucumberJUnitRunner, CucumberOptions glue path
```

### Key Hook Methods

**TestNG Hooks:**
```java
@Before(order = 0)
public void initializeReportTestNG() { /* TestNG-specific init */ }

@After(order = 0)
public void flushReportTestNG() { /* TestNG-specific cleanup */ }
```

**JUnit Hooks:**
```java
@Before(order = 0)
public void initializeReportJUnit() { /* JUnit-specific init */ }

@After(order = 0)
public void flushReportJUnit() { /* JUnit-specific cleanup */ }
```

## Execution Flow

### TestNG Execution Flow
```
1. TestNG container initializes
2. CucumberTestNGRunner loads features
3. TestNG-specific hooks (TestNGHooks.java) execute
4. Step definitions run against LibraryAPI
5. Reports generated in cucumber-testng-report.*
```

### JUnit Execution Flow
```
1. JUnit runner initializes
2. CucumberJUnitRunner loads features
3. JUnit-specific hooks (JUnitHooks.java) execute
4. Step definitions run against LibraryAPI
5. Reports generated in cucumber-junit-report.*
```

### Standalone TestNG Flow
```
1. TestNG reads test methods
2. LibraryAPITestNGRunner executes
3. SparkReportManager initializes (no hooks needed)
4. Tests run with direct API calls
5. Report generated as APITestReport_*.html
```

### Standalone JUnit Flow
```
1. JUnit framework discovers test methods
2. LibraryAPIJUnitRunner executes
3. SparkReportManager initializes (no hooks needed)
4. Tests run with direct API calls
5. Report generated as APITestReport_*.html
```

## Running Tests

### Option 1: Specific Runner
```bash
# Cucumber + TestNG
mvn test -Dtest=CucumberTestNGRunner

# Cucumber + JUnit
mvn test -Dtest=CucumberJUnitRunner

# Standalone TestNG
mvn test -Dtest=LibraryAPITestNGRunner

# Standalone JUnit
mvn test -Dtest=LibraryAPIJUnitRunner
```

### Option 2: Multiple Runners
```bash
# All BDD tests
mvn test -Dtest=CucumberTestNGRunner,CucumberJUnitRunner

# All Direct tests
mvn test -Dtest=LibraryAPITestNGRunner,LibraryAPIJUnitRunner

# Everything
mvn clean test
```

### Option 3: Via XML Configuration
```bash
# TestNG suite
mvn test -Dtest=CucumberTestNGRunner testng.xml

# JUnit suite (Maven automatically picks up)
mvn test -Dtest=CucumberJUnitRunner
```

## Key Features

✅ **Isolation**: Each runner has its own hooks - no conflicts  
✅ **Maintainability**: Clear separation of concerns  
✅ **Flexibility**: Choose the best framework for your needs  
✅ **Reporting**: Dedicated report files per runner  
✅ **Thread-Safety**: TestNG hooks use synchronized blocks  
✅ **Backward Compatibility**: Legacy tests still supported  
✅ **Documentation**: Comprehensive guides included  

## Comparison Table

| Feature | Cucumber + TestNG | Cucumber + JUnit | Direct TestNG | Direct JUnit |
|---------|-------------------|------------------|---------------|--------------|
| **BDD Support** | ✅ Yes | ✅ Yes | ❌ No | ❌ No |
| **Parallel Exec** | ✅ Yes | ⚠️ Limited | ✅ Yes | ⚠️ Limited |
| **Test Framework** | TestNG | JUnit 4 | TestNG | JUnit 4 |
| **Configuration** | testng.xml | Maven | testng.xml | Maven |
| **Hooks** | TestNGHooks | JUnitHooks | Native TestNG | Native JUnit |
| **Report Type** | HTML + JSON | HTML + JSON | SparkReport | SparkReport |
| **CI/CD Ready** | ✅ Yes | ✅ Best | ✅ Yes | ✅ Yes |
| **Learning Curve** | Moderate | Gentle | Moderate | Gentle |

## Migration Path

If migrating from legacy runners:

1. **Update glue path** in CucumberOptions:
   ```java
   // Old
   glue = "com.api.automation.stepDefinitions"
   
   // New (TestNG)
   glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.testng"}
   
   // New (JUnit)
   glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.junit"}
   ```

2. **Move test runner** to testrunner folder:
   ```
   tests/ → (legacy, kept for compatibility)
   testrunner/ → (new, recommended)
   ```

3. **Use framework-specific hooks** only

## Support & Maintenance

- All runners use the same `LibraryAPISteps.java` step definitions
- All runners use the same `LibraryAPI.java` client
- Report generation is framework-specific to avoid conflicts
- Hooks are never mixed between TestNG and JUnit

## Next Steps

1. Run your preferred test runner
2. Check reports in `reports/` folder
3. Review logs for detailed execution flow
4. Extend with more test methods as needed

For detailed usage instructions, see `TEST_RUNNERS_GUIDE.md`.
