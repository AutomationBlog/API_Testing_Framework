# API Testing Framework - Quick Reference

## 4 Test Scenarios Summary

### **Scenario 1: JUnit Only**
```bash
mvn test -Dtest=LibraryAPIJUnitTest
```
- **File**: `LibraryAPIJUnitTest.java`
- **Hooks**: `JUnitCommonHooks.java`
- **Features**: Direct unit testing, SparkReport
- **Tests**: 5 test methods

### **Scenario 2: TestNG Only**
```bash
mvn test -Dtest=LibraryAPITestNGTest
# or
mvn test -Dsuites=testng.xml
```
- **File**: `LibraryAPITestNGTest.java`
- **Hooks**: TestNG @BeforeClass/@AfterClass
- **Features**: Advanced testing, data providers, parallel execution
- **Tests**: 6 test methods

### **Scenario 3: JUnit + Cucumber**
```bash
mvn test -Dtest=CucumberJUnitRunner
```
- **Runner**: `CucumberJUnitRunner.java`
- **Hooks**: `JUnitCucumberHooks.java`
- **Features**: BDD, feature files, JUnit execution
- **Scenarios**: 6 in SearchBooks.feature

### **Scenario 4: TestNG + Cucumber**
```bash
mvn test -Dtest=CucumberTestNGRunner
```
- **Runner**: `CucumberTestNGRunner.java`
- **Hooks**: `TestNGCucumberHooks.java`
- **Features**: BDD, feature files, TestNG execution
- **Scenarios**: 6 in SearchBooks.feature

---

## Common Commands

### Build Project
```bash
mvn clean compile
```

### Run All Tests
```bash
mvn clean test
```

### Run Single Scenario
```bash
# Scenario 1
mvn test -Dtest=LibraryAPIJUnitTest

# Scenario 2
mvn test -Dtest=LibraryAPITestNGTest

# Scenario 3
mvn test -Dtest=CucumberJUnitRunner

# Scenario 4
mvn test -Dtest=CucumberTestNGRunner
```

### Run with Tags (Cucumber)
```bash
mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@smoke"
mvn test -Dtest=CucumberTestNGRunner -Dcucumber.filter.tags="@regression"
```

### View Reports
After test execution, reports are in `reports/` directory:
- `APITestReport_*.html` - Spark HTML report
- `cucumber-junit-report.html` - Cucumber HTML
- `cucumber-*.json` - Cucumber JSON

---

## File Structure Quick Map

```
JUnit Tests (Scenario 1)
└── src/test/java/com/api/automation/
    ├── hooks/junit/
    │   └── JUnitCommonHooks.java
    └── tests/
        └── LibraryAPIJUnitTest.java

TestNG Tests (Scenario 2)
└── src/test/java/com/api/automation/
    └── tests/
        └── LibraryAPITestNGTest.java

Cucumber JUnit (Scenario 3)
└── src/test/java/com/api/automation/
    ├── hooks/junit/
    │   └── JUnitCucumberHooks.java
    ├── testrunner/
    │   └── CucumberJUnitRunner.java
    └── stepDefinitions/
        └── LibraryAPISteps.java

Cucumber TestNG (Scenario 4)
└── src/test/java/com/api/automation/
    ├── hooks/testng/
    │   └── TestNGCucumberHooks.java
    ├── testrunner/
    │   └── CucumberTestNGRunner.java
    └── stepDefinitions/
        └── LibraryAPISteps.java

Shared Components (All Scenarios)
└── src/
    ├── main/java/com/api/automation/
    │   ├── api/
    │   │   ├── ApiClient.java
    │   │   └── LibraryAPI.java
    │   ├── config/
    │   │   └── ConfigLoader.java
    │   ├── reports/
    │   │   └── SparkReportManager.java
    │   └── utils/
    │       ├── JsonUtil.java
    │       ├── LoggerUtil.java
    │       ├── ExcelUtil.java
    │       └── TestDataUtil.java
    └── test/resources/
        ├── features/
        │   └── SearchBooks.feature
        └── testdata/
            └── book-data.json
```

---

## Key Classes at a Glance

### ApiClient
```java
Response get(String endpoint)
Response get(String endpoint, Map<String, Object> queryParams)
Response post(String endpoint, String body)
Response put(String endpoint, String body)
Response delete(String endpoint)
```

### LibraryAPI
```java
searchBooks(String title)
searchBooksWithLimit(String title, int limit)
getBookByISBN(String isbn)
getAuthorByOLID(String olid)
searchAuthors(String authorName)
getWorkEditions(String olid)
searchBooksByAuthor(String author)
```

### SparkReportManager
```java
initializeReport()                    // Call once at start
createTest(String testName)          // Create test for each test method
logInfo(String message)              // Log information
logPass(String message)              // Log pass
logFail(String message)              // Log failure
flushReport()                        // Call once at end
```

### Utilities
```java
JsonUtil.isValidJson(String json)
JsonUtil.parseJsonString(String json)

LoggerUtil.info(String message)
LoggerUtil.error(String message)
LoggerUtil.debug(String message)

TestDataUtil.loadTestData(String filePath)
ExcelUtil.readCell(String filePath, String sheetName, int row, int col)
```

---

## Test Data File (book-data.json)

Contains:
- `testBooks[]` - Sample book objects
- `testAuthors[]` - Sample author objects
- `searchQueries[]` - Search test cases
- `testScenarios{}` - Scenario descriptions

Access in code:
```java
JSONArray books = testData.getJSONArray("testBooks");
JSONObject scenario1 = testData.getJSONObject("testScenarios").getJSONObject("scenario1");
```

---

## Feature File (SearchBooks.feature)

6 BDD scenarios:
1. Search books with valid title
2. Search books with limit parameter
3. Search books by author
4. Get book details by ISBN
5. Search for authors
6. Search for classic literature

Run with:
```bash
mvn test -Dtest=CucumberJUnitRunner
mvn test -Dtest=CucumberTestNGRunner
```

---

## Configuration Files

### config.properties
```properties
baseUrl=https://openlibrary.org
```

### log4j2.properties
Configured with:
- Console appender (INFO level)
- File appender (DEBUG level)
- Rolling file appender for logs/

### pom.xml
Key dependencies:
- Rest Assured 5.4.0
- Cucumber 7.18.0
- TestNG 7.10.2
- JUnit 4.13.2
- ExtentReports 5.1.1
- Log4j2 2.23.0
- Apache POI 5.0.0
- GSON 2.10.1

---

## Execution Flow

### Scenario 1 (JUnit) Flow:
```
1. JUnitCommonHooks.setupReport() [@BeforeClass]
2. LibraryAPIJUnitTest.setUp() [@Before]
3. Test method execution
4. LibraryAPIJUnitTest.tearDown() [@After]
5. SparkReportManager logs added during test
6. JUnitCommonHooks.teardownReport() [@AfterClass]
7. Report generated in reports/
```

### Scenario 2 (TestNG) Flow:
```
1. LibraryAPITestNGTest.setupClass() [@BeforeClass]
2. LibraryAPITestNGTest.setUp() [@BeforeMethod]
3. Test method execution
4. LibraryAPITestNGTest.tearDown() [@AfterMethod]
5. SparkReportManager logs added during test
6. LibraryAPITestNGTest.tearDownClass() [@AfterClass]
7. Report generated in reports/
```

### Scenario 3 (JUnit+Cucumber) Flow:
```
1. CucumberJUnitRunner initialization
2. JUnitCucumberHooks.initializeReportJUnitCucumber() [@Before order=0]
3. JUnitCucumberHooks.beforeScenarioJUnitCucumber() [@Before order=1]
4. Feature file scenario execution
5. Step definitions called
6. JUnitCucumberHooks.afterScenarioJUnitCucumber() [@After order=1]
7. JUnitCucumberHooks.flushReportJUnitCucumber() [@After order=0]
8. Reports generated
```

### Scenario 4 (TestNG+Cucumber) Flow:
```
1. CucumberTestNGRunner initialization
2. TestNGCucumberHooks.initializeReportTestNGCucumber() [@Before order=0]
3. TestNGCucumberHooks.beforeScenarioTestNGCucumber() [@Before order=1]
4. Feature file scenario execution
5. Step definitions called
6. TestNGCucumberHooks.afterScenarioTestNGCucumber() [@After order=1]
7. TestNGCucumberHooks.flushReportTestNGCucumber() [@After order=0]
8. Reports generated
```

---

## Common Issues & Fixes

| Issue | Solution |
|-------|----------|
| Tests not found | Run `mvn clean compile test-compile` |
| Report not generated | Ensure `reports/` directory exists or is created |
| API timeout | Check internet connection, API availability |
| Hook not executed | Verify glue path in runner matches package |
| JSON parse error | Use `JsonUtil.isValidJson()` to validate first |
| Assertion failures | Check log file in `logs/` directory |

---

## Best Practices

1. **Always use SparkReportManager** for logging in tests
2. **Use LoggerUtil** for logging in main code
3. **Centralize test data** in JSON files
4. **Reuse ApiClient** for API calls
5. **Use meaningful test names** for better reporting
6. **Log at each step** for troubleshooting
7. **Handle exceptions** properly with try-catch
8. **Validate responses** before assertions
9. **Use feature files** for BDD scenarios
10. **Check reports** for detailed execution details

---

## Adding New Tests

### To add JUnit test (Scenario 1):
```java
@Test
public void testNewFeature() {
    SparkReportManager.createTest("testNewFeature");
    Response response = libraryAPI.searchBooks("query");
    Assert.assertEquals(200, response.getStatusCode());
    SparkReportManager.logPass("Test passed");
}
```

### To add Cucumber scenario (Scenario 3/4):
```gherkin
Scenario: New test case
  Given User wants to search for a book with title "query"
  When User calls the search book API with title "query"
  Then User gets a successful response with status code 200
```

Then add step definitions in `LibraryAPISteps.java`

---

## Need Help?

1. **Check API Documentation**: https://openlibrary.org/developers
2. **Review Test Reports**: Open `reports/APITestReport_*.html`
3. **Check Logs**: Review `logs/` directory for detailed logs
4. **Review Feature Files**: `src/test/resources/features/`
5. **Review Step Definitions**: `LibraryAPISteps.java`
6. **Review Hooks**: Check appropriate hooks file for your scenario
