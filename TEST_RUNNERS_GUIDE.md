# API Testing Framework - Multiple Test Runners Guide

This guide explains how to use the different test runners available in the API Testing Framework.

## Directory Structure

```
src/test/java/com/api/automation/
├── testrunner/
│   ├── CucumberTestNGRunner.java      # Cucumber + TestNG BDD tests
│   ├── CucumberJUnitRunner.java       # Cucumber + JUnit BDD tests
│   ├── LibraryAPITestNGRunner.java    # Standalone TestNG tests
│   └── LibraryAPIJUnitRunner.java     # Standalone JUnit tests
├── hooks/
│   ├── testng/
│   │   └── TestNGHooks.java           # TestNG-specific lifecycle hooks
│   └── junit/
│       └── JUnitHooks.java            # JUnit-specific lifecycle hooks
└── stepDefinitions/
    ├── LibraryAPISteps.java           # Shared step definitions
    └── Hooks.java                      # Legacy hooks (deprecated)
```

## Test Runners Overview

### 1. **Cucumber + TestNG Runner** (Recommended for BDD)
**Class:** `CucumberTestNGRunner`  
**Framework:** Cucumber 7 + TestNG 7  
**Report:** `reports/cucumber-testng-report.html`  
**Hooks:** `com.api.automation.hooks.testng.TestNGHooks`

**Run Command:**
```bash
# Run all Cucumber tests with TestNG
mvn test -Dtest=CucumberTestNGRunner

# Run specific test suite
mvn test -Dtest=CucumberTestNGRunner testng.xml
```

### 2. **Cucumber + JUnit Runner** (Recommended for CI/CD)
**Class:** `CucumberJUnitRunner`  
**Framework:** Cucumber 7 + JUnit 4  
**Report:** `reports/cucumber-junit-report.html`  
**Hooks:** `com.api.automation.hooks.junit.JUnitHooks`

**Run Command:**
```bash
# Run all Cucumber tests with JUnit
mvn test -Dtest=CucumberJUnitRunner

# Run with specific tag
mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@smoke"
```

### 3. **Standalone TestNG Runner** (Direct unit testing)
**Class:** `LibraryAPITestNGRunner`  
**Framework:** TestNG 7 (No Cucumber/BDD)  
**Report:** Integrated with SparkReportManager  
**Lifecycle:** Uses `@BeforeClass`, `@BeforeMethod`, `@AfterMethod`, `@AfterClass`

**Run Command:**
```bash
# Run standalone TestNG tests
mvn test -Dtest=LibraryAPITestNGRunner

# Run specific test method
mvn test -Dtest=LibraryAPITestNGRunner#testSearchBooksWithValidTitle
```

### 4. **Standalone JUnit Runner** (Direct unit testing)
**Class:** `LibraryAPIJUnitRunner`  
**Framework:** JUnit 4 (No Cucumber/BDD)  
**Report:** Integrated with SparkReportManager  
**Lifecycle:** Uses `@BeforeClass`, `@Before`, `@After`, `@AfterClass`

**Run Command:**
```bash
# Run standalone JUnit tests
mvn test -Dtest=LibraryAPIJUnitRunner

# Run specific test method
mvn test -Dtest=LibraryAPIJUnitRunner#testSearchBooksWithValidTitle
```

## Running All Tests

### Option 1: Run All with TestNG Suite
```bash
mvn clean test -Dtest=CucumberTestNGRunner,LibraryAPITestNGRunner
```

### Option 2: Run All with JUnit Runner
```bash
mvn clean test -Dtest=CucumberJUnitRunner,LibraryAPIJUnitRunner
```

### Option 3: Run Complete Suite via Maven
```bash
# Runs all tests defined in testng.xml
mvn clean test
```

## Hook Management

### TestNG Hooks (`com.api.automation.hooks.testng.TestNGHooks`)
- Initialization and report creation specific to TestNG execution
- Automatic cleanup of old reports
- Synchronized singleton report management
- Suitable for parallel test execution with thread-safety

**Key Methods:**
- `initializeReportTestNG()` - Initialize SparkReport for TestNG suite
- `beforeScenarioTestNG()` - Setup before each scenario
- `afterScenarioTestNG()` - Teardown after each scenario
- `flushReportTestNG()` - Generate final report

### JUnit Hooks (`com.api.automation.hooks.junit.JUnitHooks`)
- Initialization and report creation specific to JUnit execution
- Independent report lifecycle from TestNG
- Designed for sequential test execution
- Lightweight and straightforward hook implementation

**Key Methods:**
- `initializeReportJUnit()` - Initialize SparkReport for JUnit suite
- `beforeScenarioJUnit()` - Setup before each scenario
- `afterScenarioJUnit()` - Teardown after each scenario
- `flushReportJUnit()` - Generate final report

### Legacy Hooks (`com.api.automation.stepDefinitions.Hooks`)
- Original hooks for backward compatibility
- Used by legacy test runners
- Recommended to migrate to framework-specific hooks

## Report Generation

All test runners generate reports in the `reports/` directory:

```
reports/
├── cucumber-testng-report.html       # TestNG Cucumber execution report
├── cucumber-testng-report.json       # TestNG Cucumber JSON report
├── cucumber-junit-report.html        # JUnit Cucumber execution report
├── cucumber-junit-report.json        # JUnit Cucumber JSON report
├── APITestReport_YYYY_MM_DD_HH_MM_SS.html  # SparkReport for standalone tests
└── ...
```

## Key Differences

| Aspect | TestNG | JUnit |
|--------|--------|-------|
| **Parallel Execution** | Supported | Limited support |
| **Annotations** | Custom (@Test, @BeforeClass, etc.) | Standard JUnit (@Test, @Before, etc.) |
| **Configuration** | testng.xml file | Maven annotations |
| **Best For** | Complex test suites | CI/CD pipelines |
| **Learning Curve** | Moderate | Gentle |
| **Community** | Large (Java) | Very Large (Java/JVM) |

## Best Practices

1. **Use TestNG for complex scenarios:**
   - Data-driven tests
   - Parallel execution
   - Custom reports
   - Test dependencies

2. **Use JUnit for simple scenarios:**
   - Continuous integration pipelines
   - Quick unit tests
   - Lightweight frameworks

3. **Keep hooks separate:**
   - Never mix TestNG and JUnit hooks
   - Use framework-specific hooks only
   - Update `EXPECTED_SCENARIO_COUNT` in hooks if adding new scenarios

4. **Report management:**
   - Check reports after each run
   - Clean old reports periodically
   - Archive important reports separately

## Troubleshooting

### Issue: Tests not running
**Solution:** Ensure the test class is in the correct package and follows naming conventions
```bash
mvn clean test -Dtest=<ClassName> -X  # Enable debug mode
```

### Issue: Report not generated
**Solution:** Verify SparkReportManager initialization in hooks
```java
SparkReportManager.initializeReport();  // Must be called
SparkReportManager.flushReport();        // Must be called
```

### Issue: Hooks not executing
**Solution:** Verify glue path in CucumberOptions:
```java
glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.testng"}
// or
glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.junit"}
```

### Issue: Mixed hook execution (TestNG + JUnit)
**Solution:** Ensure you're using only one framework-specific hook:
```java
// For TestNG - use only TestNG hooks path
glue = "com.api.automation.hooks.testng"

// For JUnit - use only JUnit hooks path  
glue = "com.api.automation.hooks.junit"
```

## Migration Guide

### Migrating from Legacy Hooks to Framework-Specific

**Before (Legacy):**
```java
@CucumberOptions(
    glue = "com.api.automation.stepDefinitions"
)
```

**After (TestNG):**
```java
@CucumberOptions(
    glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.testng"}
)
```

**After (JUnit):**
```java
@CucumberOptions(
    glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.junit"}
)
```

## Contact & Support

For issues or questions, refer to:
- Framework README.md
- Individual hook documentation
- Test runner class JavaDoc comments
