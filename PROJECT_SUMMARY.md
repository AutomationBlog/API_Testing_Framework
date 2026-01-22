# API Testing Framework - Project Summary

## Overview
A comprehensive Maven-based API automation framework built with Java, Rest Assured, Cucumber, TestNG, and Spark HTML reports for enterprise-grade API testing.

## Technologies & Tools
- **Language**: Java 11+
- **Build Tool**: Apache Maven
- **REST Client**: Rest Assured 5.4.0
- **BDD Framework**: Cucumber 7.18.0
- **Test Framework**: TestNG 7.10.2
- **Reports**: ExtentReports Spark 5.1.1
- **Excel Support**: Apache POI 5.0.0
- **JSON Processing**: Gson 2.10.1 + org.json
- **Logging**: Log4j2 2.23.0

## Project Structure

```
API_Testing_Framework/
├── src/
│   ├── main/
│   │   ├── java/com/api/automation/
│   │   │   ├── api/                    # API Client & Endpoints
│   │   │   │   ├── ApiClient.java
│   │   │   │   └── LibraryAPI.java
│   │   │   ├── config/                 # Configuration Management
│   │   │   │   └── ConfigLoader.java
│   │   │   ├── reports/                # Report Generation
│   │   │   │   └── SparkReportManager.java
│   │   │   └── utils/                  # Utility Classes
│   │   │       ├── JsonUtil.java
│   │   │       ├── ExcelUtil.java
│   │   │       ├── LoggerUtil.java
│   │   │       └── TestDataUtil.java
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.properties
│   └── test/
│       ├── java/com/api/automation/
│       │   ├── stepDefinitions/
│       │   │   └── LibraryAPISteps.java
│       │   └── tests/
│       │       ├── LibraryAPITest.java (7 test methods)
│       │       ├── LibraryAPIDataDrivenTest.java (4 test methods)
│       │       └── CucumberTestRunner.java
│       └── resources/
│           ├── features/
│           │   ├── SearchBooks.feature (3 scenarios)
│           │   └── BookDetails.feature (3 scenarios)
│           └── testdata/
│               ├── book-data.json
│               └── books-test-data.xlsx
├── pom.xml
├── testng.xml
├── README.md
├── QUICKSTART.md
└── .gitignore
```

## Key Features

### 1. **REST API Client**
- GET, POST, PUT, DELETE operations
- Query parameter support
- Request/Response logging
- Custom timeout handling

### 2. **Utility Classes**
- **JsonUtil**: Read/Write JSON, parsing, validation, comparison
- **ExcelUtil**: Read/Write Excel files, cell operations, sheet management
- **LoggerUtil**: Centralized logging using Log4j2
- **TestDataUtil**: Test data management

### 3. **Report Generation**
- Beautiful HTML Spark reports
- Real-time test execution logging
- Pass/Fail/Skip status tracking
- Response time metrics
- Request/Response details in reports
- Automatic timestamp-based report naming

### 4. **Test Frameworks**
- **TestNG Tests**: 7 standard test methods + 4 data-driven test methods
- **Cucumber BDD**: 6 feature scenarios with step definitions
- **Data-Driven Testing**: Excel-based parameterized tests

### 5. **Sample API**
- Uses Open Library API (free, no authentication required)
- Covers: Search books, search authors, get book by ISBN
- Demonstrates real-world API testing scenarios

### 6. **Configuration Management**
- Externalized properties
- Environment-specific settings
- Easy URL/timeout customization

## Test Coverage

### TestNG Tests (LibraryAPITest.java)
1. Search books with valid title
2. Search books with limit parameter
3. Get book details by ISBN
4. Search authors by name
5. Verify response time limits
6. Search books by author
7. Handle invalid search queries

### Data-Driven Tests (LibraryAPIDataDrivenTest.java)
1. Search books from Excel data
2. Search authors from data provider
3. Get books by ISBN from data provider
4. Multiple parameterized scenarios

### Cucumber BDD Tests
**SearchBooks.feature**
- Search books with valid title
- Search books with limit
- Search books by author

**BookDetails.feature**
- Get book by ISBN
- Search authors
- Verify response time

## Setup Instructions

### 1. Build Project
```bash
mvn clean install
```

### 2. Run All Tests
```bash
mvn clean test
```

### 3. Run Specific Test Type
```bash
mvn test -Dtest=LibraryAPITest                 # TestNG tests
mvn test -Dtest=LibraryAPIDataDrivenTest       # Data-driven tests
mvn test -Dtest=CucumberTestRunner             # BDD tests
```

### 4. View Reports
```
reports/APITestReport_[timestamp].html
```

## Utility Classes Usage

### JsonUtil Example
```java
JSONObject json = JsonUtil.readJsonFile("path/to/file.json");
String pretty = JsonUtil.prettyPrintJson(jsonString);
boolean valid = JsonUtil.isValidJson(jsonString);
```

### ExcelUtil Example
```java
List<Map<String, String>> data = ExcelUtil.readExcelFile("path/to/file.xlsx", "Sheet1");
String value = ExcelUtil.readCellValue("path/to/file.xlsx", "Sheet1", 0, 0);
```

### SparkReportManager Example
```java
SparkReportManager.initializeReport();
SparkReportManager.createTest("Test Name");
SparkReportManager.logPass("Test passed");
SparkReportManager.flushReport();
```

## Dependencies Included

| Library | Version | Purpose |
|---------|---------|---------|
| Rest Assured | 5.4.0 | API testing |
| Cucumber | 7.18.0 | BDD framework |
| TestNG | 7.10.2 | Test runner |
| ExtentReports | 5.1.1 | HTML reports |
| Apache POI | 5.0.0 | Excel support |
| GSON | 2.10.1 | JSON parsing |
| Log4j2 | 2.23.0 | Logging |
| AssertJ | 3.24.1 | Fluent assertions |

## Configuration Files

### config.properties
- Base URL: Open Library API
- Timeout settings
- Logging preferences
- Test data paths

### log4j2.properties
- Console logging
- File logging to logs/api-test.log
- Log format configuration

### testng.xml
- 3 test suites:
  1. LibraryAPITest (standard tests)
  2. Data-Driven Tests
  3. Cucumber BDD Tests

## Reports & Logs

### Reports Location
```
reports/APITestReport_YYYY_MM_DD_HH_MM_SS.html
```

### Logs Location
```
logs/api-test.log
```

### Report Includes
- Test execution summary
- Individual test logs
- Status metrics (Pass/Fail/Skip)
- Response times
- Request/Response details

## Best Practices Implemented

1. ✅ Separation of concerns (config, API, tests, utils)
2. ✅ Reusable utility classes
3. ✅ Centralized logging
4. ✅ Comprehensive HTML reports
5. ✅ Data-driven testing support
6. ✅ BDD with Cucumber
7. ✅ Parameterized tests
8. ✅ Externalized configuration
9. ✅ Test data management
10. ✅ Exception handling

## Documentation Provided

1. **README.md**: Comprehensive project documentation
2. **QUICKSTART.md**: Quick start guide for beginners
3. **Code Comments**: Detailed comments in all classes
4. **This Summary**: Project overview

## Extensibility

The framework is designed to be easily extended:

### Adding New Tests
```java
@Test(description = "Test description")
public void testNewFeature() {
    SparkReportManager.logInfo("Test message");
    // Test code
    SparkReportManager.logPass("Test passed");
}
```

### Adding New API Endpoints
```java
public Response newEndpoint(String param) {
    return apiClient.get("/endpoint/" + param);
}
```

### Adding Features
```gherkin
Feature: New Feature
  Scenario: Test scenario
    When User calls API
    Then User gets successful response
```

## Next Steps

1. Modify `LibraryAPI.java` for your API endpoints
2. Add new test classes following the pattern
3. Create feature files for BDD scenarios
4. Update test data in Excel files
5. Customize report branding
6. Integrate with CI/CD pipeline

## Testing Capabilities

- ✅ GET/POST/PUT/DELETE requests
- ✅ Query parameters & headers
- ✅ Response status validation
- ✅ Response body validation
- ✅ JSON parsing & comparison
- ✅ Excel data-driven testing
- ✅ BDD scenario testing
- ✅ Response time validation
- ✅ Comprehensive logging
- ✅ Beautiful HTML reports

## Support & Maintenance

- Framework version: 1.0.0
- Last updated: January 2026
- Compatible with: Java 11, Maven 3.6+

---

**Framework Ready for Use!** 🚀

You can now:
1. Run tests using Maven
2. Generate Spark HTML reports
3. Use utility classes for JSON/Excel operations
4. Write BDD scenarios with Cucumber
5. Execute data-driven tests

Refer to QUICKSTART.md for immediate usage instructions.
