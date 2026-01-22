# 🚀 API Testing Framework - Getting Started

Welcome to the **Maven-based API Automation Framework**! This guide will help you get started immediately.

## 📋 What You Have

A complete, production-ready API automation framework with:

✅ **11 Java Classes** - API clients, utilities, configuration, and reporting  
✅ **11 Test Methods** - Fully functional test cases with TestNG  
✅ **4 Data-Driven Tests** - Excel-based parameterized tests  
✅ **6 BDD Scenarios** - Cucumber feature files with step definitions  
✅ **Spark HTML Reports** - Beautiful automated test reports  
✅ **Utility Classes** - JSON and Excel file handling  
✅ **Complete Documentation** - README, guides, and references  

## 🎯 Quick Start (3 Steps)

### Step 1: Build the Project
```bash
cd d:\Automation\API_Testing_Framework
mvn clean install
```

### Step 2: Run Tests
```bash
mvn clean test
```

### Step 3: View Reports
Open the generated HTML report:
```
reports/APITestReport_[timestamp].html
```

That's it! Your tests are running! 🎉

## 📂 Project Contents

| File/Folder | Purpose |
|-------------|---------|
| `pom.xml` | Maven configuration with all dependencies |
| `testng.xml` | TestNG test suite configuration |
| `src/main/java/` | Production code - API client, utilities, config |
| `src/test/java/` | Test code - TestNG and Cucumber tests |
| `src/test/resources/` | Feature files and test data |
| `README.md` | Comprehensive documentation |
| `QUICKSTART.md` | Quick start guide |
| `PROJECT_SUMMARY.md` | Project overview |
| `PROJECT_STRUCTURE.md` | Detailed structure map |

## 🧪 What Tests Are Included?

### TestNG Tests (7 methods)
Located in: `src/test/java/com/api/automation/tests/LibraryAPITest.java`

1. Search books with valid title ✅
2. Search books with limit parameter ✅
3. Get book details by ISBN ✅
4. Search authors by name ✅
5. Verify response time limits ✅
6. Search books by author ✅
7. Handle invalid search queries ✅

### Data-Driven Tests (4 methods)
Located in: `src/test/java/com/api/automation/tests/LibraryAPIDataDrivenTest.java`

1. Search books from Excel data ✅
2. Search authors with parameters ✅
3. Get books by ISBN (parameterized) ✅
4. Excel-based test execution ✅

### Cucumber BDD Tests (6 scenarios)
Located in: `src/test/resources/features/`

**SearchBooks.feature**
- Search with valid title
- Search with limit parameter
- Search by author

**BookDetails.feature**
- Get book by ISBN
- Search authors
- Response time validation

## 📚 Core Classes

### API Classes
- **ApiClient.java** - REST client for GET/POST/PUT/DELETE
- **LibraryAPI.java** - Library API endpoints

### Utility Classes
- **JsonUtil.java** - JSON file operations (read, write, validate, parse)
- **ExcelUtil.java** - Excel file operations (read, write, analyze)
- **LoggerUtil.java** - Centralized logging
- **TestDataUtil.java** - Test data management

### Report & Config
- **SparkReportManager.java** - HTML report generation
- **ConfigLoader.java** - Configuration management

## 🛠️ Key Maven Commands

```bash
# Build the project
mvn clean install

# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=LibraryAPITest

# Run data-driven tests
mvn test -Dtest=LibraryAPIDataDrivenTest

# Run BDD tests
mvn test -Dtest=CucumberTestRunner

# Skip tests during build
mvn clean install -DskipTests

# Check dependencies
mvn dependency:tree
```

See `MAVEN_COMMANDS.md` for more commands.

## 📖 Documentation Guide

| Document | Read When |
|----------|-----------|
| `README.md` | Want comprehensive overview |
| `QUICKSTART.md` | Need to run first test |
| `PROJECT_SUMMARY.md` | Need project summary |
| `PROJECT_STRUCTURE.md` | Need detailed file structure |
| `MAVEN_COMMANDS.md` | Need Maven command reference |

## 🔧 Configuration

Edit `src/main/resources/config.properties` to customize:

```properties
base.url=https://openlibrary.org    # API URL
timeout=10                          # Request timeout
log.request=true                    # Log requests
log.response=true                   # Log responses
```

## 📊 Test Data

Sample test data included:

- **JSON**: `src/test/resources/testdata/book-data.json`
- **Excel**: `src/test/resources/testdata/books-test-data.xlsx` (8 sample books)

Data is automatically loaded by tests. Modify for your needs.

## 📈 Using Utility Classes

### JSON Operations
```java
// Read JSON file
JSONObject json = JsonUtil.readJsonFile("path/to/file.json");

// Validate JSON
boolean valid = JsonUtil.isValidJson(jsonString);

// Parse JSON string
JSONObject parsed = JsonUtil.parseJsonString(jsonString);
```

### Excel Operations
```java
// Read Excel file
List<Map<String, String>> data = ExcelUtil.readExcelFile("path/to/file.xlsx", "Sheet1");

// Get specific cell
String value = ExcelUtil.readCellValue("path/to/file.xlsx", "Sheet1", 0, 0);
```

### Spark Reports
```java
// Initialize and create test
SparkReportManager.initializeReport();
SparkReportManager.createTest("Test Name");

// Log results
SparkReportManager.logPass("Test passed");
SparkReportManager.logFail("Test failed");

// Flush report
SparkReportManager.flushReport();
```

## 🧬 Technology Stack

- **Language**: Java 11+
- **Build**: Maven 3.6+
- **API Testing**: Rest Assured 5.4.0
- **BDD**: Cucumber 7.18.0
- **Testing**: TestNG 7.10.2
- **Reports**: ExtentReports 5.1.1
- **Excel**: Apache POI 5.0.0
- **JSON**: GSON 2.10.1
- **Logging**: Log4j2 2.23.0

## ✨ Features at a Glance

```
✅ REST API testing with Rest Assured
✅ BDD scenarios with Cucumber
✅ TestNG test framework
✅ Data-driven testing with Excel
✅ Beautiful Spark HTML reports
✅ JSON & Excel utilities
✅ Configuration management
✅ Comprehensive logging
✅ Real API examples (Open Library)
✅ Full test suite ready to run
```

## 🎓 Example: Creating a New Test

### TestNG Test
```java
@Test(description = "Test description")
public void testNewFeature() {
    SparkReportManager.logInfo("Starting test");
    Response response = libraryAPI.searchBooks("Test");
    Assert.assertEquals(response.getStatusCode(), 200);
    SparkReportManager.logPass("Test passed");
}
```

### Cucumber Feature
```gherkin
Scenario: New test scenario
    When User calls the search book API with title "Test"
    Then User gets a successful response with status code 200
```

## 📁 Output Locations

After running tests:

```
reports/
├── APITestReport_2026_01_22_14_30_45.html  ← Open this in browser
└── cucumber-report.json

logs/
└── api-test.log                            ← Check for details
```

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| Maven not found | Install Maven 3.6+ |
| Java version error | Install Java 11+ |
| Network errors | Check internet connection |
| Test data not found | Verify file paths in config |
| Report not generated | Check `reports/` directory permissions |

## 🚀 Next Steps

1. **Run the tests** - `mvn clean test`
2. **View the report** - Open `reports/APITestReport_*.html`
3. **Read README.md** - For detailed documentation
4. **Modify for your API** - Update `LibraryAPI.java` with your endpoints
5. **Add new tests** - Follow the pattern in test classes
6. **Customize reports** - Modify `SparkReportManager.java`

## 📞 Support Resources

- **Rest Assured**: https://rest-assured.io/
- **Cucumber**: https://cucumber.io/
- **TestNG**: https://testng.org/
- **Maven**: https://maven.apache.org/
- **ExtentReports**: https://www.extentreports.com/

## ✅ Verification Checklist

- [ ] Java 11+ installed: `java -version`
- [ ] Maven installed: `mvn -version`
- [ ] Project builds: `mvn clean install`
- [ ] Tests run: `mvn clean test`
- [ ] Report generated: Check `reports/` folder
- [ ] Logs created: Check `logs/api-test.log`

## 🎯 Framework Ready!

Everything is configured and ready to use. No additional setup needed!

**Start testing in 3 commands:**
```bash
cd d:\Automation\API_Testing_Framework
mvn clean install
mvn clean test
```

**Questions?** Refer to:
- `README.md` - Comprehensive guide
- `QUICKSTART.md` - Step-by-step guide
- `PROJECT_SUMMARY.md` - Project overview

---

**Framework Version**: 1.0.0  
**Last Updated**: January 2026  
**Status**: ✅ Ready for Production Use

Happy Testing! 🎉
