# Complete Project Structure

```
d:\Automation\API_Testing_Framework/
│
├── pom.xml                                    # Maven configuration with dependencies
├── testng.xml                                 # TestNG test suite configuration
├── .gitignore                                 # Git ignore patterns
│
├── README.md                                  # Comprehensive project documentation
├── QUICKSTART.md                              # Quick start guide
├── PROJECT_SUMMARY.md                         # Project overview and summary
├── MAVEN_COMMANDS.md                          # Maven command reference
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── api/
│   │   │           └── automation/
│   │   │               ├── api/
│   │   │               │   ├── ApiClient.java
│   │   │               │   │   └── Methods: GET, POST, PUT, DELETE, getWithTimeout
│   │   │               │   └── LibraryAPI.java
│   │   │               │       └── Endpoints: searchBooks, getBookByISBN, getAuthorByOLID, etc.
│   │   │               │
│   │   │               ├── config/
│   │   │               │   └── ConfigLoader.java
│   │   │               │       └── Methods: getBaseUrl, getEnvironment, getTimeout, getProperty
│   │   │               │
│   │   │               ├── reports/
│   │   │               │   └── SparkReportManager.java
│   │   │               │       └── Methods: initializeReport, createTest, logPass, logFail, flushReport
│   │   │               │
│   │   │               └── utils/
│   │   │                   ├── JsonUtil.java
│   │   │                   │   └── Methods: readJsonFile, writeJsonFile, parseJsonString, prettyPrintJson,
│   │   │                   │              isValidJson, getJsonValue, mergeJsonObjects, compareJsonObjects
│   │   │                   │
│   │   │                   ├── ExcelUtil.java
│   │   │                   │   └── Methods: readExcelFile, readCellValue, writeExcelFile, getSheetNames,
│   │   │                   │              getRowCount, getCellValueAsString, getHeaderStyle
│   │   │                   │
│   │   │                   ├── LoggerUtil.java
│   │   │                   │   └── Methods: info, debug, warn, error, fatal
│   │   │                   │
│   │   │                   └── TestDataUtil.java
│   │   │                       └── Methods: loadTestDataFromJson, loadTestDataFromExcel,
│   │   │                                  getTestDataPath, testDataFileExists
│   │   │
│   │   └── resources/
│   │       ├── config.properties
│   │       │   └── Configuration: base.url, environment, timeout, logging settings
│   │       │
│   │       └── log4j2.properties
│   │           └── Logging: console appender, file appender (logs/api-test.log)
│   │
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── api/
│       │           └── automation/
│       │               ├── stepDefinitions/
│       │               │   └── LibraryAPISteps.java
│       │               │       └── Steps: 11 Cucumber step definitions
│       │               │           - Search books, get book by ISBN, search authors
│       │               │           - Verify response status, JSON format, response time
│       │               │
│       │               └── tests/
│       │                   ├── LibraryAPITest.java
│       │                   │   └── 7 TestNG Test Methods:
│       │                   │       1. testSearchBooksWithValidTitle
│       │                   │       2. testSearchBooksWithLimit
│       │                   │       3. testGetBookByISBN
│       │                   │       4. testSearchAuthorsByName
│       │                   │       5. testResponseTimeWithinLimits
│       │                   │       6. testSearchBooksByAuthor
│       │                   │       7. testInvalidSearchQuery
│       │                   │
│       │                   ├── LibraryAPIDataDrivenTest.java
│       │                   │   └── 4 Data-Driven Test Methods:
│       │                   │       1. testSearchBooksWithExcelData (parameterized)
│       │                   │       2. testSearchAuthorsWithDataProvider (parameterized)
│       │                   │       3. testGetBookByISBNWithDataProvider (parameterized)
│       │                   │       4. Multiple data providers for Excel-based testing
│       │                   │
│       │                   └── CucumberTestRunner.java
│       │                       └── Cucumber TestNG runner with plugin configuration
│       │
│       └── resources/
│           ├── features/
│           │   ├── SearchBooks.feature
│           │   │   └── 3 Scenarios:
│           │   │       1. Search books with valid title
│           │   │       2. Search books with limit parameter
│           │   │       3. Search books by author
│           │   │
│           │   └── BookDetails.feature
│           │       └── 3 Scenarios:
│           │           1. Get book details by ISBN
│           │           2. Search for authors
│           │           3. Verify response time is acceptable
│           │
│           └── testdata/
│               ├── book-data.json
│               │   └── Sample JSON data for The Great Gatsby
│               │
│               └── books-test-data.xlsx
│                   └── Excel file with 8 sample books and authors
│
├── reports/                                   # (Generated after test execution)
│   └── APITestReport_[YYYY_MM_DD_HH_MM_SS].html
│
└── logs/                                      # (Generated during test execution)
    └── api-test.log
```

## Summary Statistics

### Code Files
- **Java Classes**: 11
  - API classes: 2 (ApiClient, LibraryAPI)
  - Config classes: 1 (ConfigLoader)
  - Report classes: 1 (SparkReportManager)
  - Utility classes: 4 (JsonUtil, ExcelUtil, LoggerUtil, TestDataUtil)
  - Step definitions: 1 (LibraryAPISteps)
  - Test classes: 3 (LibraryAPITest, LibraryAPIDataDrivenTest, CucumberTestRunner)

- **Feature Files**: 2
  - SearchBooks.feature (3 scenarios)
  - BookDetails.feature (3 scenarios)

- **Configuration Files**: 4
  - pom.xml (Maven POM)
  - testng.xml (TestNG suite)
  - config.properties (API configuration)
  - log4j2.properties (Logging configuration)

### Documentation Files
- README.md (Comprehensive documentation)
- QUICKSTART.md (Quick start guide)
- PROJECT_SUMMARY.md (Project overview)
- MAVEN_COMMANDS.md (Maven reference)

### Test Data Files
- book-data.json (JSON sample data)
- books-test-data.xlsx (Excel sample data with 8 books)

### Test Methods
- **TestNG Tests**: 7 test methods
- **Data-Driven Tests**: 4 test methods with multiple parameters
- **Cucumber Scenarios**: 6 scenarios
- **Total Test Coverage**: 17+ test scenarios

## Key Features Implemented

✅ REST API client with GET/POST/PUT/DELETE  
✅ JSON file handling and validation  
✅ Excel file reading and writing  
✅ Cucumber BDD framework integration  
✅ TestNG test framework  
✅ Spark HTML report generation  
✅ Log4j2 logging  
✅ Configuration management  
✅ Data-driven testing  
✅ Test data management  
✅ Real-world API examples  
✅ Comprehensive documentation  
✅ Sample test data (JSON + Excel)  

## Technologies Included

- Java 11+
- Maven 3.6+
- Rest Assured 5.4.0
- Cucumber 7.18.0
- TestNG 7.10.2
- ExtentReports 5.1.1
- Apache POI 5.0.0
- GSON 2.10.1
- Log4j2 2.23.0
- AssertJ 3.24.1

## Ready to Use!

The framework is fully configured and ready to run tests. No additional setup required!

**Next Steps:**
1. Run: `mvn clean install`
2. Execute: `mvn clean test`
3. View reports in: `reports/` directory
```

---

Refer to QUICKSTART.md for immediate usage instructions.
