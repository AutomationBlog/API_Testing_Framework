# API Testing Framework - 4 Complete Scenarios

A comprehensive Maven-based API automation framework supporting **4 distinct testing scenarios** using Java 21, Rest Assured, Cucumber, JUnit, TestNG, and ExtentReports for advanced API testing with BDD support.

## 🎯 4 Testing Scenarios

### Scenario 1: API Testing using JUnit with JUnit Hooks
```bash
mvn test -Dtest=LibraryAPIJUnitTest
```
- **Framework**: JUnit 4
- **Hooks**: JUnitCommonHooks
- **Tests**: 5 test methods
- **Reports**: SparkReport HTML
- **Best For**: Quick unit testing

### Scenario 2: API Testing using TestNG
```bash
mvn test -Dtest=LibraryAPITestNGTest
```
- **Framework**: TestNG
- **Hooks**: TestNG Annotations
- **Tests**: 6 test methods
- **Reports**: SparkReport HTML
- **Best For**: Advanced testing with data providers

### Scenario 3: API Testing using JUnit with Cucumber
```bash
mvn test -Dtest=CucumberJUnitRunner
```
- **Framework**: JUnit + Cucumber
- **Hooks**: Cucumber JUnit Hooks
- **Scenarios**: 6 BDD scenarios
- **Reports**: SparkReport + Cucumber JSON
- **Best For**: BDD with JUnit execution

### Scenario 4: API Testing using TestNG with Cucumber
```bash
mvn test -Dtest=CucumberTestNGRunner
```
- **Framework**: TestNG + Cucumber
- **Hooks**: Cucumber TestNG Hooks
- **Scenarios**: 6 BDD scenarios
- **Reports**: SparkReport + Cucumber JSON
- **Best For**: BDD with TestNG execution

## Features

✅ **Multiple Testing Frameworks**
- JUnit 4.13.2
- TestNG 7.10.2
- Cucumber 7.18.0

✅ **Comprehensive Reporting**
- ExtentReports with Spark HTML
- Cucumber JSON and HTML reports
- Log4j2 file logging

✅ **Reusable Components**
- Single ApiClient across all scenarios
- Single LibraryAPI wrapper
- Single SparkReportManager
- Shared utilities and test data

✅ **Best Practices**
- Proper error handling
- Detailed logging at each step
- Clear separation of concerns
- DRY principle implementation

## Project Structure

```
API_Testing_Framework/
├── src/
│   ├── main/
│   │   ├── java/com/api/automation/
│   │   │   ├── api/
│   │   │   │   ├── ApiClient.java          # REST API client (Shared)
│   │   │   │   └── LibraryAPI.java         # Library API (Shared)
│   │   │   ├── config/
│   │   │   │   └── ConfigLoader.java       # Configuration (Shared)
│   │   │   ├── reports/
│   │   │   │   └── SparkReportManager.java # Reporting (Shared)
│   │   │   └── utils/
│   │   │       ├── JsonUtil.java           # JSON utilities (Shared)
│   │   │       ├── ExcelUtil.java          # Excel utilities (Shared)
│   │   │       ├── LoggerUtil.java         # Logging (Shared)
│   │   │       └── TestDataUtil.java       # Test data (Shared)
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.properties
│   └── test/
│       ├── java/com/api/automation/
│       │   ├── hooks/
│       │   │   ├── junit/
│       │   │   │   ├── JUnitCommonHooks.java      # Scenario 1
│       │   │   │   └── JUnitCucumberHooks.java    # Scenario 3
│       │   │   └── testng/
│       │   │       ├── TestNGHooks.java
│       │   │       └── TestNGCucumberHooks.java   # Scenario 4
│       │   ├── stepDefinitions/
│       │   │   ├── Hooks.java
│       │   │   └── LibraryAPISteps.java           # Shared steps
│       │   ├── testrunner/
│       │   │   ├── CucumberJUnitRunner.java       # Scenario 3
│       │   │   └── CucumberTestNGRunner.java      # Scenario 4
│       │   └── tests/
│       │       ├── LibraryAPIJUnitTest.java       # Scenario 1
│       │       └── LibraryAPITestNGTest.java      # Scenario 2
│       └── resources/
│           ├── features/
│           │   ├── SearchBooks.feature            # 6 scenarios
│           │   └── BookDetails.feature
│           └── testdata/
│               └── book-data.json                  # Shared test data
├── reports/
│   ├── APITestReport_*.html
│   ├── cucumber-*.json
│   └── cucumber-*.html
├── logs/
│   └── app.log
├── pom.xml
├── testng.xml
├── API_TESTING_FRAMEWORK_GUIDE.md
├── FRAMEWORK_QUICK_REFERENCE.md
├── IMPLEMENTATION_SUMMARY.md
└── README.md
│           │   └── BookDetails.feature
│           └── testdata/
│               ├── book-data.json              # Test data
│               └── books-test-data.xlsx        # Excel test data
├── pom.xml                                     # Maven configuration
├── testng.xml                                  # TestNG configuration
├── HOOKS_GUIDE.md                              # Cucumber hooks documentation
└── README.md                                   # This file
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Git (optional)

## Installation

1. Clone or extract the project:
```bash
cd API_Testing_Framework
```

2. Install dependencies:
```bash
mvn clean install
```

## Configuration

Edit `src/main/resources/config.properties` to configure:

```properties
base.url=https://openlibrary.org        # API base URL
environment=dev                          # Environment (dev/test/prod)
timeout=10                               # Request timeout in seconds
log.request=true                         # Log requests
log.response=true                        # Log responses
```

## Cucumber Hooks

The framework uses **Cucumber Hooks** for intelligent setup, teardown, and report generation. See [HOOKS_GUIDE.md](HOOKS_GUIDE.md) for detailed documentation.

**Key Features:**
- **Automatic Report Cleanup**: Old reports deleted before each test run
- **Single Consolidated Report**: All 6 scenarios in one comprehensive HTML report
- **Scenario Counting**: Thread-safe counter tracks execution for accurate report timing
- **Smart Report Generation**: Report only flushed when all scenarios complete

**Hook Execution:**
- `@Before(order=0)` → Cleanup old reports + Initialize report (once per suite)
- `@Before(order=1)` → Setup each scenario + increment counter
- `@After(order=1)` → Log scenario results
- `@After(order=0)` → Check counter + Generate report (once per suite)

**Report Output:**
```
reports/APITestReport_YYYY_MM_DD_HH_MM_SS.html
```
Single HTML file containing all test results and execution details.

## Running Tests

### Run all tests using TestNG:
```bash
mvn clean test
```

### Run specific test class:
```bash
mvn test -Dtest=LibraryAPITest
```

### Run specific test method:
```bash
mvn test -Dtest=LibraryAPITest#testSearchBooksWithValidTitle
```

### Run Cucumber BDD tests:
```bash
mvn test -Dtest=CucumberTestRunner
```

### Run using TestNG XML configuration:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Test Cases

### TestNG Tests (LibraryAPITest.java)

1. **testSearchBooksWithValidTitle**: Search for books with valid title
2. **testSearchBooksWithLimit**: Verify limit parameter works correctly
3. **testGetBookByISBN**: Retrieve book details by ISBN
4. **testSearchAuthorsByName**: Search authors by name
5. **testResponseTimeWithinLimits**: Verify response time limits
6. **testSearchBooksByAuthor**: Search books by author
7. **testInvalidSearchQuery**: Handle invalid search queries

### Cucumber BDD Tests

#### SearchBooks.feature
- Search for books with valid title
- Search for books with limit parameter
- Search for books by author

#### BookDetails.feature
- Get book details by ISBN
- Search for authors
- Verify response time is acceptable

## Utility Classes

### JsonUtil
Utility class for JSON operations:
```java
// Read JSON file
JSONObject jsonObj = JsonUtil.readJsonFile("path/to/file.json");

// Write JSON file
JsonUtil.writeJsonFile("path/to/file.json", jsonObject);

// Parse JSON string
JSONObject parsed = JsonUtil.parseJsonString(jsonString);

// Pretty print JSON
String prettyJson = JsonUtil.prettyPrintJson(jsonString);

// Validate JSON
boolean isValid = JsonUtil.isValidJson(jsonString);

// Compare JSON objects
boolean equal = JsonUtil.compareJsonObjects(json1, json2);
```

### ExcelUtil
Utility class for Excel operations:
```java
// Read Excel file
List<Map<String, String>> data = ExcelUtil.readExcelFile("path/to/file.xlsx", "Sheet1");

// Read specific cell
String value = ExcelUtil.readCellValue("path/to/file.xlsx", "Sheet1", 0, 0);

// Write Excel file
ExcelUtil.writeExcelFile("path/to/file.xlsx", "Sheet1", data);

// Get sheet names
List<String> sheets = ExcelUtil.getSheetNames("path/to/file.xlsx");

// Get row count
int rows = ExcelUtil.getRowCount("path/to/file.xlsx", "Sheet1");
```

### SparkReportManager
Report generation:
```java
// Initialize report
SparkReportManager.initializeReport();

// Create test
SparkReportManager.createTest("Test Name");

// Log information
SparkReportManager.logInfo("Information message");
SparkReportManager.logPass("Test passed");
SparkReportManager.logFail("Test failed");
SparkReportManager.logWarning("Warning message");

// Flush report
SparkReportManager.flushReport();
```

## API Client Usage

```java
LibraryAPI libraryAPI = new LibraryAPI();

// Search books
Response response = libraryAPI.searchBooks("The Great Gatsby");

// Get book by ISBN
Response response = libraryAPI.getBookByISBN("9780451524935");

// Search authors
Response response = libraryAPI.searchAuthors("J.K. Rowling");

// Assertions
Assert.assertEquals(response.getStatusCode(), 200);
String body = response.getBody().asString();
```

## Reports

After test execution, HTML report is generated at:
```
reports/APITestReport_[timestamp].html
```

The report includes:
- Test execution summary
- Detailed test logs
- Pass/Fail/Skip statistics
- Response times
- Request/Response details

## Test Data

### JSON Test Data
Located at: `src/test/resources/testdata/book-data.json`

### Excel Test Data
Located at: `src/test/resources/testdata/books-test-data.xlsx`
- Contains sample book information
- Used for parameterized tests

## Logging

Logs are generated at runtime:
- Console output (real-time)
- File output: `logs/api-test.log`

Configure logging in: `src/main/resources/log4j2.properties`

## Dependencies

- **io.rest-assured:rest-assured** (5.4.0) - REST API testing
- **io.cucumber:cucumber-java** (7.18.0) - BDD framework
- **io.cucumber:cucumber-testng** (7.18.0) - Cucumber TestNG integration
- **org.testng:testng** (7.10.2) - Test framework
- **org.apache.poi:poi** (5.0.0) - Excel support
- **com.aventstack:extentreports** (5.1.1) - Report generation
- **org.apache.logging.log4j:log4j-core** (2.23.0) - Logging
- **com.google.code.gson:gson** (2.10.1) - JSON parsing

## Creating New Tests

### TestNG Test Example
```java
@Test(description = "Test description")
public void testName() {
    SparkReportManager.logInfo("Starting test");
    Response response = libraryAPI.searchBooks("Test");
    Assert.assertEquals(response.getStatusCode(), 200);
    SparkReportManager.logPass("Test passed");
}
```

### Cucumber Feature Example
```gherkin
Scenario: Test scenario
    Given User wants to search for a book with title "Book Title"
    When User calls the search book API with title "Book Title"
    Then User gets a successful response with status code 200
    And Response contains search results
```

## Troubleshooting

1. **Port conflicts**: Change base URL in config.properties
2. **Timeout issues**: Increase timeout value in config.properties
3. **Dependencies not found**: Run `mvn clean install`
4. **Report not generated**: Check if reports directory has write permissions

## Best Practices

### Hook Management
1. Always use explicit `order` parameter for hook execution clarity
2. Keep each hook focused on a single responsibility
3. Use thread-safe synchronization for shared state
4. Log all hook execution steps for debugging

### Report Generation
1. Monitor `scenarioExecutionCount` for debugging test flow
2. Update `EXPECTED_SCENARIO_COUNT` in Hooks.java when adding scenarios
3. Automatic cleanup removes old reports - no manual cleanup needed
4. Single consolidated report makes sharing with stakeholders easier

### Scenario Counting
1. Counter incremented in `@Before(order=1)` - one per scenario
2. Counter checked in `@After(order=0)` - report only flushed when ready
3. Synchronized blocks ensure accurate counting in concurrent execution
4. Formula: Report flushes when `scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT`

### General Test Development
1. Always use SparkReportManager for logging test execution
2. Use configuration file for environment-specific values
3. Use utility classes for JSON/Excel operations
4. Keep step definitions independent and reusable
5. Use meaningful test names and descriptions
6. Log relevant information for debugging
7. Use assertions from TestNG/AssertJ
8. Run tests locally before committing changes

## Scenario Counting Configuration

If you add or remove scenarios from your feature files:

1. Update `EXPECTED_SCENARIO_COUNT` in [src/test/java/com/api/automation/stepDefinitions/Hooks.java](src/test/java/com/api/automation/stepDefinitions/Hooks.java):
```java
private static final int EXPECTED_SCENARIO_COUNT = 6;  // Change this value
```

2. Example: If you have 10 total scenarios, set to 10:
```java
private static final int EXPECTED_SCENARIO_COUNT = 10;
```

3. Failure to update this can result in:
   - Report not being generated (if set too high)
   - Incomplete reports (if set too low)

## Support

For issues or feature requests, please create an issue or contact the development team.

## License

This project is licensed under the MIT License.

---

**Framework Version**: 1.0.1  
**Last Updated**: January 2026  
**Latest Features**: Automatic report cleanup, single consolidated reporting, scenario counting mechanism
