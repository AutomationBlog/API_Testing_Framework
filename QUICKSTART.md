# Quick Start Guide

## Getting Started with API Testing Framework

### Prerequisites
- Java 11+ installed
- Maven 3.6+ installed
- Internet connection (for downloading dependencies)

### Step 1: Build the Project
```bash
cd API_Testing_Framework
mvn clean install
```

### Step 2: Configure Base URL (Optional)
Edit `src/main/resources/config.properties`:
```properties
base.url=https://openlibrary.org    # Default API is Open Library
```

### Step 3: Run Tests

#### Run all tests:
```bash
mvn clean test
```

#### Run only TestNG tests:
```bash
mvn test -Dtest=LibraryAPITest
```

#### Run only Data-Driven tests:
```bash
mvn test -Dtest=LibraryAPIDataDrivenTest
```

#### Run only Cucumber tests:
```bash
mvn test -Dtest=CucumberTestRunner
```

#### Run using TestNG configuration:
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Step 4: View Test Reports
After test execution, open the HTML report:
```
reports/APITestReport_[timestamp].html
```

## Project Overview

### Main Components

1. **API Client** (`ApiClient.java`)
   - GET, POST, PUT, DELETE operations
   - Request/Response logging
   - Timeout handling

2. **Library API** (`LibraryAPI.java`)
   - Real API endpoints from Open Library
   - Search books, authors, get book details

3. **Test Classes**
   - `LibraryAPITest.java` - Standard TestNG tests
   - `LibraryAPIDataDrivenTest.java` - Parameterized tests
   - `CucumberTestRunner.java` - BDD tests

4. **Utilities**
   - `JsonUtil.java` - JSON operations
   - `ExcelUtil.java` - Excel operations
   - `LoggerUtil.java` - Logging

5. **Reports**
   - `SparkReportManager.java` - ExtentReports integration

## Sample Test Execution

### TestNG Test Example
```java
Response response = libraryAPI.searchBooks("The Great Gatsby");
Assert.assertEquals(response.getStatusCode(), 200);
SparkReportManager.logPass("Test passed");
```

### Cucumber Feature Example
```gherkin
Scenario: Search for books
    When User calls the search book API with title "The Great Gatsby"
    Then User gets a successful response with status code 200
    And Response contains search results
```

### Data-Driven Test Example
```java
@Test(dataProvider = "bookSearchData")
public void testSearchBooksWithExcelData(String title, String author, ...) {
    Response response = libraryAPI.searchBooks(title);
    Assert.assertEquals(response.getStatusCode(), 200);
}
```

## Common Commands

| Command | Purpose |
|---------|---------|
| `mvn clean install` | Download dependencies and compile |
| `mvn clean test` | Run all tests |
| `mvn test -Dtest=ClassNameTest` | Run specific test class |
| `mvn test -Dtest=TestClass#testMethod` | Run specific test method |
| `mvn clean package` | Build JAR file |

## Troubleshooting

### Issue: Tests fail with network errors
**Solution**: Check internet connection and base URL in config.properties

### Issue: Report not generated
**Solution**: Ensure `reports/` directory exists and has write permissions

### Issue: Dependencies not found
**Solution**: Run `mvn clean install` again

### Issue: Java version mismatch
**Solution**: Ensure Java 11+ is installed: `java -version`

## Next Steps

1. **Modify API Endpoints**: Update `LibraryAPI.java` with your API endpoints
2. **Add More Tests**: Create new test classes extending existing patterns
3. **Create Feature Files**: Add BDD scenarios in `src/test/resources/features/`
4. **Update Test Data**: Modify Excel files in `src/test/resources/testdata/`
5. **Customize Reports**: Modify `SparkReportManager.java` for custom branding

## File Locations

| File | Purpose | Location |
|------|---------|----------|
| Configuration | API settings | `src/main/resources/config.properties` |
| Logging | Log4j2 settings | `src/main/resources/log4j2.properties` |
| TestNG Config | Test runner config | `testng.xml` |
| Features | BDD scenarios | `src/test/resources/features/*.feature` |
| Test Data | JSON/Excel data | `src/test/resources/testdata/` |
| Logs | Execution logs | `logs/api-test.log` |
| Reports | HTML reports | `reports/APITestReport_*.html` |

## API Testing Checklist

- [ ] Verify API is accessible (test base URL)
- [ ] Check response status codes
- [ ] Validate response structure
- [ ] Verify response time
- [ ] Test with valid inputs
- [ ] Test with invalid inputs
- [ ] Test edge cases
- [ ] Generate reports
- [ ] Review logs for issues
- [ ] Document findings

## Tips & Best Practices

1. **Use descriptive test names**: Makes reports easier to understand
2. **Log relevant information**: Helps in debugging failures
3. **Use data providers**: Reduces code duplication
4. **Validate response schema**: Not just status codes
5. **Test error scenarios**: 4xx and 5xx responses
6. **Keep tests independent**: No test should depend on another
7. **Use meaningful assertions**: Clear failure messages
8. **Document test cases**: Add descriptions to tests

## Support Resources

- **Rest Assured Documentation**: https://rest-assured.io/
- **TestNG Documentation**: https://testng.org/
- **Cucumber Documentation**: https://cucumber.io/
- **ExtentReports**: https://www.extentreports.com/

---

For more information, refer to [README.md](README.md)
