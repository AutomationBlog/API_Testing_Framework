# API Testing Framework - Execution Guide

## 🚀 Quick Start

### Prerequisites
- Java 21 installed
- Maven 3.6+ installed
- Internet connection (for API calls)

### Verify Installation
```bash
java -version
mvn -version
```

---

## 📋 Running Tests

### Option 1: Run Specific Scenario

#### **Scenario 1: JUnit with JUnit Hooks** 
```bash
mvn clean test -Dtest=LibraryAPIJUnitTest
```
✅ **Test Output**: 5 tests executed  
✅ **Report**: `reports/APITestReport_*.html`

#### **Scenario 2: TestNG**
```bash
mvn clean test -Dtest=LibraryAPITestNGTest
# OR using XML config
mvn clean test -Dsuites=testng.xml
```
✅ **Test Output**: 6 tests executed  
✅ **Report**: `reports/APITestReport_*.html`

#### **Scenario 3: JUnit + Cucumber**
```bash
mvn clean test -Dtest=CucumberJUnitRunner
```
✅ **Test Output**: 6 scenarios executed  
✅ **Reports**:
- `reports/APITestReport_*.html`
- `reports/cucumber-junit-report.html`
- `reports/cucumber-junit-report.json`

#### **Scenario 4: TestNG + Cucumber**
```bash
mvn clean test -Dtest=CucumberTestNGRunner
```
✅ **Test Output**: 6 scenarios executed  
✅ **Reports**:
- `reports/APITestReport_*.html`
- `reports/cucumber-testng-report.html`
- `reports/cucumber-testng-report.json`

### Option 2: Run All Tests
```bash
mvn clean test
```
- Executes all 4 scenarios (23 total tests/scenarios)
- Generates all reports

### Option 3: Run with Specific Tags (Cucumber only)
```bash
mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@smoke"
mvn test -Dtest=CucumberTestNGRunner -Dcucumber.filter.tags="@regression"
```

---

## 📊 Test Results

### Success Indicators

✅ **Build**: `BUILD SUCCESS`
```bash
[INFO] BUILD SUCCESS
[INFO] Total time: X.XXs
[INFO] Finished at: 2026-01-23T...
```

✅ **Tests Passed**
```
Scenario 1 (JUnit):        5/5 PASSED ✅
Scenario 2 (TestNG):       6/6 PASSED ✅
Scenario 3 (JUnit+Cucumber): 6/6 PASSED ✅
Scenario 4 (TestNG+Cucumber): 6/6 PASSED ✅
```

### Common Output Messages

#### JUnit Test Output:
```
Running com.api.automation.tests.LibraryAPIJUnitTest
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0

[INFO] BUILD SUCCESS
```

#### TestNG Test Output:
```
Running com.api.automation.tests.LibraryAPITestNGTest
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0

[INFO] BUILD SUCCESS
```

#### Cucumber Test Output:
```
6 Scenarios (6 passed)
15 Steps (15 passed)

[INFO] BUILD SUCCESS
```

---

## 📁 Report Locations

After running tests, find reports here:

### SparkReport HTML (All Scenarios)
```
reports/APITestReport_YYYY_MM_DD_HH_MM_SS.html
```
- Opens in any web browser
- Shows test execution summary
- Displays logs and details per test

### Cucumber Reports (Scenarios 3 & 4 only)
```
reports/cucumber-junit-report.html         (Scenario 3)
reports/cucumber-testng-report.html        (Scenario 4)
reports/cucumber-junit-report.json         (Scenario 3)
reports/cucumber-testng-report.json        (Scenario 4)
```

### Application Logs
```
logs/app-YYYY-MM-DD.log
```
- Detailed execution logs
- API request/response details
- Step-by-step execution trace

---

## 🔍 Test Details

### Scenario 1 Tests (JUnit)

1. **testSearchBooksWithValidTitle**
   - Calls: `searchBooks("The Great Gatsby")`
   - Expects: Status 200, valid JSON, docs field present
   - Validates: Response structure and content

2. **testSearchBooksWithLimit**
   - Calls: `searchBooksWithLimit("Harry Potter", 5)`
   - Expects: Status 200, limit respected
   - Validates: Limit parameter enforcement

3. **testAPIResponseTime**
   - Calls: `searchBooks("1984")`
   - Expects: Status 200, response time < 5000ms
   - Validates: Performance requirements

4. **testResponseBodyStructure**
   - Calls: `searchBooks("Dune")`
   - Expects: All required fields present
   - Validates: Response schema

5. **testSearchWithInvalidTitle**
   - Calls: `searchBooks("validbook")`
   - Expects: Status 200, valid JSON
   - Validates: API resilience

### Scenario 2 Tests (TestNG)

Same 5 tests as Scenario 1, plus:

6. **testGetBookByISBN**
   - Calls: `getBookByISBN("9780451524935")`
   - Expects: Status 200, valid JSON
   - Validates: ISBN lookup functionality

### Scenarios 3 & 4 (Cucumber)

1. **Search books with valid title**
   - Given/When/Then steps
   - Validates search functionality

2. **Search books with limit parameter**
   - Tests limit parameter
   - Validates response time

3. **Search books by author**
   - Tests author-based search
   - Validates response structure

4. **Get book details by ISBN**
   - Tests ISBN lookup
   - Validates response format

5. **Search for authors**
   - Tests author search
   - Validates results

6. **Search for classic literature**
   - Tests general search
   - Validates comprehensive results

---

## 🛠️ Troubleshooting

### Issue: Tests Not Found
```bash
mvn clean compile test-compile
# Then retry test command
```

### Issue: Build Fails
```bash
mvn clean
mvn compile
# Check error messages and fix issues
```

### Issue: No Report Generated
```bash
# Create reports directory if missing
mkdir -p reports
# Retry tests
mvn test
```

### Issue: API Timeout
- Check internet connection
- Verify API is accessible: https://openlibrary.org
- Increase timeout in ApiClient if needed

### Issue: Hook Not Executed
- Verify glue path in runner matches package structure
- Ensure hooks are in correct package
- Check log files for details

### Issue: Port Already in Use
- Kill process using the port
- Or use different port if configurable

---

## 📝 Test Execution Flow

### Scenario 1 (JUnit) Flow:
```
[Start Test Class]
  ↓
[@BeforeClass] JUnitCommonHooks.setupReport()
  ↓
[@Before] JUnitCommonHooks.setUp()
  ↓
[Test Method 1] Execution
  ↓
[@After] JUnitCommonHooks.tearDown()
  ↓
... (repeat for each test)
  ↓
[@AfterClass] JUnitCommonHooks.teardownReport()
  ↓
[Generate Report]
  ↓
[End Test Class]
```

### Scenario 3 (JUnit+Cucumber) Flow:
```
[Start CucumberJUnitRunner]
  ↓
[Load Feature File]
  ↓
[@Before order=0] JUnitCucumberHooks.initializeReportJUnitCucumber()
  ↓
[For Each Scenario:]
  ├─ [@Before order=1] JUnitCucumberHooks.beforeScenarioJUnitCucumber()
  ├─ [Execute Feature Steps]
  ├─ [@After order=1] JUnitCucumberHooks.afterScenarioJUnitCucumber()
  └─ [@After order=0] JUnitCucumberHooks.flushReportJUnitCucumber()
  ↓
[Generate All Reports]
  ↓
[End Test Execution]
```

---

## ✅ Verification Checklist

After running tests, verify:

- [ ] Build completed successfully (BUILD SUCCESS)
- [ ] All tests passed (0 failures, 0 errors)
- [ ] Report file generated in `reports/` directory
- [ ] Report file opens in web browser
- [ ] Test results visible in report
- [ ] Logs generated in `logs/` directory
- [ ] Logs contain execution details

---

## 🎓 Learning Resources

### Understand Each Component:

1. **ApiClient.java**
   - How REST calls are made
   - Request/response handling
   - Error handling

2. **LibraryAPI.java**
   - Business logic methods
   - Endpoint mapping
   - Parameter handling

3. **Step Definitions**
   - BDD step implementations
   - Assertion patterns
   - Error reporting

4. **Hooks**
   - Setup/teardown logic
   - Report initialization
   - Resource cleanup

5. **Feature Files**
   - BDD scenario format
   - Given/When/Then structure
   - Test data in scenarios

---

## 📞 Support & Debugging

### Enable Debug Logging:
Edit `log4j2.properties`:
```properties
rootLogger.level = DEBUG
```

### Check API Connectivity:
```bash
# Test if API is accessible
curl https://openlibrary.org/search.json?title=test
```

### Validate JSON:
Use online JSON validator or JsonUtil in code:
```java
if (JsonUtil.isValidJson(responseBody)) {
    // Valid JSON
}
```

### Review Detailed Logs:
```bash
# View test logs
cat logs/app-*.log | grep -i error

# View specific test execution
grep "testSearchBooksWithValidTitle" logs/app-*.log
```

---

## 🔐 Configuration

### Change Base URL:
Edit `src/main/resources/config.properties`:
```properties
baseUrl=https://openlibrary.org
```

### Change Logging Level:
Edit `src/main/resources/log4j2.properties`:
```properties
rootLogger.level = INFO  # or DEBUG, ERROR, WARN
```

### Change Report Style:
Modify `SparkReportManager.java`:
```java
sparkReporter.config().setTheme(Theme.DARK);  // or LIGHT
sparkReporter.config().setDocumentTitle("Custom Title");
```

---

## 📈 Performance Tips

### For Faster Test Execution:
1. Run only needed scenario
2. Use `-Dtest=SpecificTestClass`
3. Disable detailed logging if not needed
4. Use parallel execution in TestNG

### For Better Reports:
1. Add more detailed logging
2. Include screenshots (if applicable)
3. Add test data details to reports
4. Include performance metrics

---

## 🎯 Next Steps

1. ✅ **Run your first test**
   ```bash
   mvn clean test -Dtest=LibraryAPIJUnitTest
   ```

2. ✅ **Open the report**
   - Find `APITestReport_*.html` in reports folder
   - Open in browser

3. ✅ **Review the logs**
   - Check `logs/app-*.log` for details

4. ✅ **Explore each scenario**
   - Run all 4 scenarios
   - Compare outputs

5. ✅ **Extend the framework**
   - Add new test cases
   - Add new API endpoints
   - Customize reports

---

## 📚 Documentation Index

- **API_TESTING_FRAMEWORK_GUIDE.md** - Complete documentation
- **FRAMEWORK_QUICK_REFERENCE.md** - Quick commands and reference
- **IMPLEMENTATION_SUMMARY.md** - What was implemented and how
- **This file** - Execution guide and quick start

---

**Last Updated**: January 23, 2026  
**Framework Version**: 1.0.0  
**Status**: ✅ Production Ready
