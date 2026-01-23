# API Testing Framework - Complete Guide

## Overview
This is a comprehensive API Testing Framework supporting 4 different testing scenarios using Open Library API. The framework is built with **Java 21**, **Maven**, and supports both **JUnit** and **TestNG** frameworks with **Cucumber BDD**.

---

## 4 Testing Scenarios

### **Scenario 1: API Testing using JUnit with JUnit Hooks**
- **Framework**: JUnit 4
- **Hooks**: JUnitCommonHooks
- **Runner**: Direct JUnit Test Class (`LibraryAPIJUnitTest`)
- **Reports**: SparkReport HTML
- **Best For**: Quick unit testing without BDD

**Key Files**:
- Hooks: `src/test/java/com/api/automation/hooks/junit/JUnitCommonHooks.java`
- Test Class: `src/test/java/com/api/automation/tests/LibraryAPIJUnitTest.java`

**Run Tests**:
```bash
mvn test -Dtest=LibraryAPIJUnitTest
```

---

### **Scenario 2: API Testing using TestNG**
- **Framework**: TestNG
- **Hooks**: TestNG Annotations (@BeforeClass, @BeforeMethod, @AfterMethod, @AfterClass)
- **Runner**: Direct TestNG Test Class (`LibraryAPITestNGTest`)
- **Reports**: SparkReport HTML
- **Best For**: More advanced testing with data providers and parallel execution

**Key Files**:
- Test Class: `src/test/java/com/api/automation/tests/LibraryAPITestNGTest.java`
- TestNG Config: `testng.xml`

**Run Tests**:
```bash
mvn test -Dtest=LibraryAPITestNGTest
```

Or use TestNG XML:
```bash
mvn test -Dsuites=testng.xml
```

---

### **Scenario 3: API Testing using JUnit with Cucumber**
- **Framework**: JUnit + Cucumber
- **Hooks**: JUnitCucumberHooks (Cucumber @Before/@After)
- **Runner**: CucumberJUnitRunner
- **Reports**: SparkReport HTML + Cucumber JSON
- **Best For**: BDD approach with readable feature files and JUnit execution

**Key Files**:
- Hooks: `src/test/java/com/api/automation/hooks/junit/JUnitCucumberHooks.java`
- Runner: `src/test/java/com/api/automation/testrunner/CucumberJUnitRunner.java`
- Feature Files: `src/test/resources/features/SearchBooks.feature`
- Step Definitions: `src/test/java/com/api/automation/stepDefinitions/LibraryAPISteps.java`

**Run Tests**:
```bash
mvn test -Dtest=CucumberJUnitRunner
```

---

### **Scenario 4: API Testing using TestNG with Cucumber**
- **Framework**: TestNG + Cucumber
- **Hooks**: TestNGCucumberHooks (Cucumber @Before/@After)
- **Runner**: CucumberTestNGRunner
- **Reports**: SparkReport HTML + Cucumber JSON
- **Best For**: BDD approach with powerful TestNG features like parallel execution

**Key Files**:
- Hooks: `src/test/java/com/api/automation/hooks/testng/TestNGCucumberHooks.java`
- Runner: `src/test/java/com/api/automation/testrunner/CucumberTestNGRunner.java`
- Feature Files: `src/test/resources/features/SearchBooks.feature`
- Step Definitions: `src/test/java/com/api/automation/stepDefinitions/LibraryAPISteps.java`

**Run Tests**:
```bash
mvn test -Dtest=CucumberTestNGRunner
```

---

## Project Structure

```
api-testing-framework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/api/automation/
│   │   │       ├── api/
│   │   │       │   ├── ApiClient.java          # REST API client
│   │   │       │   └── LibraryAPI.java         # Library API endpoints
│   │   │       ├── config/
│   │   │       │   └── ConfigLoader.java       # Configuration management
│   │   │       ├── reports/
│   │   │       │   └── SparkReportManager.java # HTML reporting
│   │   │       └── utils/
│   │   │           ├── JsonUtil.java           # JSON operations
│   │   │           ├── LoggerUtil.java         # Logging
│   │   │           ├── ExcelUtil.java          # Excel operations
│   │   │           └── TestDataUtil.java       # Test data handling
│   │   └── resources/
│   │       ├── config.properties               # Configuration
│   │       └── log4j2.properties               # Logging config
│   └── test/
│       ├── java/
│       │   └── com/api/automation/
│       │       ├── hooks/
│       │       │   ├── junit/
│       │       │   │   ├── JUnitCommonHooks.java      # Scenario 1 hooks
│       │       │   │   └── JUnitCucumberHooks.java    # Scenario 3 hooks
│       │       │   └── testng/
│       │       │       ├── TestNGHooks.java           # Original hooks
│       │       │       └── TestNGCucumberHooks.java   # Scenario 4 hooks
│       │       ├── stepDefinitions/
│       │       │   ├── Hooks.java                     # Common Cucumber hooks
│       │       │   └── LibraryAPISteps.java           # Step implementations
│       │       ├── testrunner/
│       │       │   ├── CucumberJUnitRunner.java       # Scenario 3 runner
│       │       │   └── CucumberTestNGRunner.java      # Scenario 4 runner
│       │       └── tests/
│       │           ├── LibraryAPIJUnitTest.java       # Scenario 1 tests
│       │           └── LibraryAPITestNGTest.java      # Scenario 2 tests
│       └── resources/
│           ├── features/
│           │   ├── SearchBooks.feature                # BDD scenarios
│           │   └── BookDetails.feature                # BDD scenarios
│           └── testdata/
│               └── book-data.json                      # Test data
├── reports/
│   ├── APITestReport_*.html                            # Test reports
│   ├── cucumber-junit-report.html                      # Cucumber reports
│   └── cucumber-*.json                                 # Cucumber JSON
├── pom.xml                                             # Maven configuration
├── testng.xml                                          # TestNG configuration
└── README.md                                           # This file
```

---

## Shared Components (Common Across All Scenarios)

### 1. **ApiClient.java** - REST API Client
Provides methods for HTTP requests:
- `get(String endpoint, Map<String, Object> queryParams)`
- `post(String endpoint, String body)`
- `put(String endpoint, String body)`
- `delete(String endpoint)`

### 2. **LibraryAPI.java** - Library API Wrapper
Exposes business methods:
- `searchBooks(String title)`
- `searchBooksWithLimit(String title, int limit)`
- `getBookByISBN(String isbn)`
- `getAuthorByOLID(String olid)`
- `searchAuthors(String authorName)`
- `getWorkEditions(String olid)`

### 3. **SparkReportManager.java** - Reporting
Generates ExtentReports HTML reports:
- `initializeReport()`
- `createTest(String testName)`
- `logInfo(String message)`
- `logPass(String message)`
- `logFail(String message)`
- `flushReport()`

### 4. **Utility Classes**
- **JsonUtil**: Parse and validate JSON responses
- **LoggerUtil**: Centralized logging with Log4j2
- **ExcelUtil**: Read/write Excel files
- **TestDataUtil**: Load test data from JSON

### 5. **Test Data** - book-data.json
Contains:
- Test book data
- Test author data
- Search queries
- Expected results
- Scenario configurations

---

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Scenario

**Scenario 1 - JUnit**:
```bash
mvn test -Dtest=LibraryAPIJUnitTest
```

**Scenario 2 - TestNG**:
```bash
mvn test -Dtest=LibraryAPITestNGTest
mvn test -Dsuites=testng.xml
```

**Scenario 3 - JUnit + Cucumber**:
```bash
mvn test -Dtest=CucumberJUnitRunner
```

**Scenario 4 - TestNG + Cucumber**:
```bash
mvn test -Dtest=CucumberTestNGRunner
```

### Run with Specific Tags (Cucumber Only)
```bash
mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@smoke"
mvn test -Dtest=CucumberTestNGRunner -Dcucumber.filter.tags="@regression"
```

---

## Test Reports

After running tests, reports are generated in the `reports/` directory:

1. **SparkReport HTML** - `APITestReport_*.html`
   - Detailed test execution report
   - Screenshots and logs
   - Test summary and statistics

2. **Cucumber JSON Reports**
   - `cucumber-junit-report.json`
   - `cucumber-testng-report.json`
   - Can be integrated with CI/CD pipelines

3. **Logs** - `logs/` directory
   - Application logs
   - API request/response logs
   - Test execution details

---

## Dependencies

- **Java 21**
- **Maven 3.6+**
- **Rest Assured 5.4.0** - REST API testing
- **Cucumber 7.18.0** - BDD framework
- **TestNG 7.10.2** - Testing framework
- **JUnit 4.13.2** - Testing framework
- **ExtentReports 5.1.1** - Reporting
- **Log4j 2.23.0** - Logging
- **Apache POI 5.0.0** - Excel operations
- **GSON 2.10.1** - JSON processing

---

## Configuration

### config.properties
```properties
# Base URL for API
baseUrl=https://openlibrary.org
```

### log4j2.properties
Configured for console and file logging with:
- INFO level for general logging
- DEBUG level for detailed logging
- File appenders for persistence

---

## API Endpoints Used

Base URL: `https://openlibrary.org`

1. **Search Books**
   - `GET /search.json?title={title}&limit={limit}`

2. **Get Book by ISBN**
   - `GET /isbn/{isbn}.json`

3. **Search Authors**
   - `GET /search/authors.json?q={authorName}`

4. **Get Author Details**
   - `GET /authors/{olid}.json`

5. **Get Work Details**
   - `GET /works/{olid}.json`

---

## Key Features

✅ **Multi-Framework Support**
- JUnit and TestNG
- Cucumber BDD

✅ **Comprehensive Reporting**
- SparkReport HTML
- Cucumber JSON
- File logging

✅ **Reusable Components**
- Shared API client
- Common utilities
- Centralized configuration

✅ **Test Data Management**
- JSON-based test data
- Easy to extend
- Centralized management

✅ **Best Practices**
- Page Object Model (for Cucumber)
- Step definitions for maintainability
- Comprehensive logging
- Error handling and assertions

---

## Troubleshooting

### Tests Not Found
```bash
mvn clean compile test-compile
```

### Report Not Generated
Check that reports directory is created:
```bash
mkdir -p reports
```

### API Timeout
Increase timeout in ApiClient:
```java
RestAssured.config = RestAssured.config().httpClient(
    HttpClientConfig.httpClientConfig()
        .setParam(CoreConnectionPNames.CONNECTION_TIMEOUT, 60000)
);
```

### Hooks Not Executed
Verify glue path in runner:
```java
@CucumberOptions(glue = {
    "com.api.automation.stepDefinitions",
    "com.api.automation.hooks.junit"  // or testng
})
```

---

## Extending the Framework

### Add New Test Scenario
1. Create feature file in `src/test/resources/features/`
2. Add step definitions in `LibraryAPISteps.java`
3. Update hooks if needed
4. Run with appropriate runner

### Add New API Endpoint
1. Add method in `LibraryAPI.java`
2. Create corresponding step definition
3. Update test data if needed

### Change Report Format
Edit `SparkReportManager.initializeReport()` to customize report styling and content.

---

## Summary

| Aspect | Scenario 1 | Scenario 2 | Scenario 3 | Scenario 4 |
|--------|-----------|-----------|-----------|-----------|
| Framework | JUnit | TestNG | JUnit | TestNG |
| Hooks | JUnit | TestNG | Cucumber | Cucumber |
| BDD | No | No | Yes | Yes |
| Runner | Test Class | Test Class | CucumberJUnitRunner | CucumberTestNGRunner |
| Reports | SparkReport | SparkReport | SparkReport + Cucumber | SparkReport + Cucumber |
| Parallel | No | Yes | No | Yes |

---

## Contact & Support

For issues or questions, check logs in `logs/` directory and review test reports in `reports/`.
