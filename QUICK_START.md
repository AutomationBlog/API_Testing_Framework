# Quick Start Guide - Test Runners

## 5-Minute Setup

### Prerequisites
- Maven 3.6+
- Java 11+
- API endpoint accessible

### Installation
```bash
cd d:\Automation\API_Testing_Framework
mvn clean install
```

## Running Tests

### 1. **Fastest Start** - Run All Tests
```bash
mvn clean test
```
✅ Runs everything: Legacy + New runners  
📊 Reports: `reports/` folder  
⏱️ Time: 2-5 minutes

---

### 2. **Cucumber + TestNG** (Best for BDD)
```bash
mvn test -Dtest=CucumberTestNGRunner
```
🎯 Feature-based testing  
📊 Report: `reports/cucumber-testng-report.html`  
⚙️ Configuration: Framework-specific hooks  
⏱️ Time: 1-2 minutes

---

### 3. **Cucumber + JUnit** (Best for CI/CD)
```bash
mvn test -Dtest=CucumberJUnitRunner
```
🎯 Feature-based testing  
📊 Report: `reports/cucumber-junit-report.html`  
⚙️ Configuration: Framework-specific hooks  
⏱️ Time: 1-2 minutes

---

### 4. **Direct TestNG Tests** (No BDD)
```bash
mvn test -Dtest=LibraryAPITestNGRunner
```
🎯 Direct API testing  
📊 Report: `reports/APITestReport_*.html`  
⚙️ Configuration: Native TestNG (@BeforeClass, @Test, etc.)  
⏱️ Time: 30-60 seconds

---

### 5. **Direct JUnit Tests** (No BDD)
```bash
mvn test -Dtest=LibraryAPIJUnitRunner
```
🎯 Direct API testing  
📊 Report: `reports/APITestReport_*.html`  
⚙️ Configuration: Native JUnit (@Test, @Before, etc.)  
⏱️ Time: 30-60 seconds

---

## Advanced Execution

### Run Specific Test Method
```bash
# TestNG
mvn test -Dtest=LibraryAPITestNGRunner#testSearchBooksWithValidTitle

# JUnit
mvn test -Dtest=LibraryAPIJUnitRunner#testSearchBooksWithValidTitle
```

### Run Multiple Runners
```bash
# All BDD tests
mvn test -Dtest=CucumberTestNGRunner,CucumberJUnitRunner

# All direct tests
mvn test -Dtest=LibraryAPITestNGRunner,LibraryAPIJUnitRunner

# Custom combination
mvn test -Dtest=CucumberTestNGRunner,LibraryAPIJUnitRunner
```

### Run with Tag Filtering (Cucumber only)
```bash
# Run @smoke tagged scenarios
mvn test -Dtest=CucumberTestNGRunner -Dcucumber.filter.tags="@smoke"

# Run @regression scenarios (JUnit)
mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@regression"
```

### Run in Parallel (TestNG only)
Edit `testng.xml`:
```xml
<suite name="..." parallel="tests" thread-count="4">
```
Then run:
```bash
mvn clean test
```

### Verbose Output
```bash
mvn test -Dtest=CucumberTestNGRunner -X
```

---

## View Reports

### After Test Execution
```bash
# Open reports folder
explorer reports\

# Open specific report
start reports\cucumber-testng-report.html
start reports\APITestReport_*.html
```

### Report Files Generated
```
reports/
├── cucumber-testng-report.html       ← Feature-based (TestNG)
├── cucumber-testng-report.json
├── cucumber-junit-report.html        ← Feature-based (JUnit)
├── cucumber-junit-report.json
├── APITestReport_2026_01_23_*.html   ← Spark Report (Direct)
└── ...
```

---

## Choosing Your Runner

### Use **Cucumber + TestNG** if:
- ✅ You write BDD/Gherkin features
- ✅ You need parallel test execution
- ✅ You want complex test orchestration
- ✅ Your team understands TestNG

### Use **Cucumber + JUnit** if:
- ✅ You write BDD/Gherkin features
- ✅ You're in a CI/CD pipeline (GitHub, GitLab, Azure)
- ✅ You prefer JUnit's simplicity
- ✅ Your team knows JUnit better

### Use **Direct TestNG** if:
- ✅ You don't need BDD/Gherkin
- ✅ You want pure unit testing
- ✅ You need parallel execution
- ✅ You prefer method-based organization

### Use **Direct JUnit** if:
- ✅ You don't need BDD/Gherkin
- ✅ You want pure unit testing
- ✅ You're in a CI/CD pipeline
- ✅ You prefer JUnit's simplicity

---

## Troubleshooting

### ❌ Tests not running
```bash
# Check syntax
mvn clean compile

# Verify class exists
mvn test -Dtest=CucumberTestNGRunner -X

# Check for typos in test class name
```

### ❌ No reports generated
```bash
# Verify SparkReportManager initialization
# Check reports/ folder has write permissions
# Review logs for errors:
tail -f logs/application.log
```

### ❌ Reports directory empty
```bash
# Ensure at least one test passed
# Check if reports/ folder exists (created automatically)
# Verify file system permissions
```

### ❌ "No glue code found" error
```bash
# Verify glue path in CucumberOptions
# TestNG: glue = "com.api.automation.hooks.testng"
# JUnit: glue = "com.api.automation.hooks.junit"
```

### ❌ Multiple hook execution
```bash
# DO NOT use both glue paths
# WRONG: glue = "com.api.automation.hooks.*"
# CORRECT: glue = "com.api.automation.hooks.testng" (for TestNG)
```

---

## Common Commands

```bash
# Clean and test everything
mvn clean test

# Skip all tests during build
mvn clean install -DskipTests

# Run with detailed output
mvn -X test -Dtest=CucumberTestNGRunner

# Generate test report only
mvn surefire-report:report

# Run from CI/CD pipeline
mvn -B clean test

# Run with custom properties
mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@critical"
```

---

## File Structure

```
API_Testing_Framework/
├── src/test/java/com/api/automation/
│   ├── testrunner/                 ← All test runners here
│   │   ├── CucumberTestNGRunner.java
│   │   ├── CucumberJUnitRunner.java
│   │   ├── LibraryAPITestNGRunner.java
│   │   └── LibraryAPIJUnitRunner.java
│   │
│   └── hooks/                       ← Framework-specific hooks
│       ├── testng/TestNGHooks.java
│       └── junit/JUnitHooks.java
│
├── testng.xml                       ← TestNG configuration
├── junit.xml                        ← JUnit configuration
├── pom.xml                          ← Maven dependencies
├── TEST_RUNNERS_GUIDE.md            ← Detailed guide
├── TEST_RUNNERS_ARCHITECTURE.md     ← Architecture info
└── QUICK_START.md                   ← This file
```

---

## Key Points

🔑 **All runners are in `testrunner/` folder**  
🔑 **Each has separate hooks** (no conflicts)  
🔑 **Choose based on your needs**  
🔑 **Reports go to `reports/` folder**  
🔑 **Maven handles execution**  

---

## Next Steps

1. ✅ Run a test: `mvn test -Dtest=CucumberTestNGRunner`
2. ✅ Check report: `open reports/cucumber-testng-report.html`
3. ✅ Add more tests to any runner
4. ✅ Integrate into your CI/CD pipeline

---

## Support

- 📖 See `TEST_RUNNERS_GUIDE.md` for detailed documentation
- 🏗️ See `TEST_RUNNERS_ARCHITECTURE.md` for technical details
- 📝 See individual `.java` files for code comments
- 🐛 Check logs in `logs/` folder for troubleshooting

---

**Ready to test?**
```bash
mvn clean test -Dtest=CucumberTestNGRunner
```
