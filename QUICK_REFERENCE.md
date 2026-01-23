# Test Runners - Quick Reference Card

## 🚀 One-Line Commands

```bash
# Cucumber + TestNG (Feature-based, TestNG framework)
mvn test -Dtest=CucumberTestNGRunner

# Cucumber + JUnit (Feature-based, JUnit framework)
mvn test -Dtest=CucumberJUnitRunner

# Direct TestNG (Unit tests, TestNG framework)
mvn test -Dtest=LibraryAPITestNGRunner

# Direct JUnit (Unit tests, JUnit framework)
mvn test -Dtest=LibraryAPIJUnitRunner

# All tests
mvn clean test

# Multiple runners
mvn test -Dtest=CucumberTestNGRunner,LibraryAPIJUnitRunner
```

---

## 📊 Runner Comparison Matrix

```
╔════════════════════════╦═════════════╦═════════════╦═════════════╦═════════════╗
║      Feature           ║  CTC TestNG ║  CTC JUnit  ║ Direct TNG  ║ Direct JUnit║
╠════════════════════════╬═════════════╬═════════════╬═════════════╬═════════════╣
║ BDD (Gherkin)          ║     ✅      ║     ✅      ║     ❌      ║     ❌      ║
║ Framework              ║   TestNG    ║    JUnit    ║   TestNG    ║    JUnit    ║
║ Hook Type              ║  TestNG     ║    JUnit    ║   Native    ║   Native    ║
║ Parallel Execution     ║     ✅      ║     ⚠️      ║     ✅      ║     ⚠️      ║
║ Feature-based          ║     ✅      ║     ✅      ║     ❌      ║     ❌      ║
║ Method-based           ║     ✅      ║     ✅      ║     ✅      ║     ✅      ║
║ Report Type            ║   HTML+JSON ║   HTML+JSON ║  Spark HTML ║  Spark HTML ║
║ CI/CD Friendly         ║     ✅      ║     ✅✅    ║     ✅      ║     ✅✅    ║
║ Learning Curve         ║     📊      ║     📈      ║     📊      ║     📈      ║
║ Complexity             ║     ⭐⭐⭐   ║     ⭐⭐    ║     ⭐⭐⭐   ║     ⭐⭐    ║
╚════════════════════════╩═════════════╩═════════════╩═════════════╩═════════════╝

Legend: ✅ = Yes | ⚠️ = Limited | ❌ = No | ⭐ = Difficulty Level
```

---

## 📁 File Locations

```
RUNNERS:
  ├─ CucumberTestNGRunner.java   → src/test/java/.../testrunner/
  ├─ CucumberJUnitRunner.java    → src/test/java/.../testrunner/
  ├─ LibraryAPITestNGRunner.java → src/test/java/.../testrunner/
  └─ LibraryAPIJUnitRunner.java  → src/test/java/.../testrunner/

HOOKS:
  ├─ TestNGHooks.java            → src/test/java/.../hooks/testng/
  └─ JUnitHooks.java             → src/test/java/.../hooks/junit/

CONFIGS:
  ├─ testng.xml                  → root/
  ├─ junit.xml                   → root/
  └─ pom.xml                     → root/

DOCUMENTATION:
  ├─ TEST_RUNNERS_GUIDE.md       → root/
  ├─ TEST_RUNNERS_ARCHITECTURE.md → root/
  ├─ QUICK_START.md              → root/
  ├─ IMPLEMENTATION_SUMMARY.md    → root/
  └─ QUICK_REFERENCE.md          → root/ (this file)
```

---

## 🔧 Which Runner to Choose?

```
Do you write Gherkin/BDD features?
  ├─ YES → Do you prefer TestNG features?
  │        ├─ YES → Use CucumberTestNGRunner ✅
  │        └─ NO  → Use CucumberJUnitRunner ✅
  │
  └─ NO → Do you prefer TestNG features?
           ├─ YES → Use LibraryAPITestNGRunner ✅
           └─ NO  → Use LibraryAPIJUnitRunner ✅
```

---

## 📋 Hook Selection Guide

```
TestNG Hooks (com.api.automation.hooks.testng):
  - Used by: CucumberTestNGRunner
  - Features: Thread-safe, Synchronized, Complex
  - Use when: Parallel execution needed

JUnit Hooks (com.api.automation.hooks.junit):
  - Used by: CucumberJUnitRunner
  - Features: Lightweight, Simple, Sequential
  - Use when: CI/CD pipeline, Quick setup
```

---

## 🎯 Common Tasks

### Run Smoke Tests Only
```bash
# With tags in feature files
mvn test -Dtest=CucumberTestNGRunner -Dcucumber.filter.tags="@smoke"
```

### Run Specific Test Method
```bash
mvn test -Dtest=LibraryAPITestNGRunner#testSearchBooksWithValidTitle
```

### Run with Parallel Execution (TestNG only)
```bash
# Edit testng.xml:
# <suite parallel="tests" thread-count="4">
mvn clean test
```

### Generate Report Only
```bash
mvn surefire-report:report
open target/site/surefire-report.html
```

### Skip Tests During Build
```bash
mvn clean install -DskipTests
```

### Verbose Mode
```bash
mvn test -Dtest=CucumberTestNGRunner -X
```

### Run with Custom Properties
```bash
mvn test -Dtest=CucumberJUnitRunner -Denvironment=staging
```

---

## 📊 Execution Flow

```
CucumberTestNGRunner Flow:
  1. Maven/TestNG loads runner
  2. CucumberOptions processes .feature files
  3. TestNG glue path → TestNGHooks.java
  4. initializeReportTestNG() executes
  5. Each scenario:
     - beforeScenarioTestNG() runs
     - Step definitions execute
     - afterScenarioTestNG() runs
  6. flushReportTestNG() generates final report

CucumberJUnitRunner Flow:
  1. Maven/JUnit loads runner
  2. CucumberOptions processes .feature files
  3. JUnit glue path → JUnitHooks.java
  4. initializeReportJUnit() executes
  5. Each scenario:
     - beforeScenarioJUnit() runs
     - Step definitions execute
     - afterScenarioJUnit() runs
  6. flushReportJUnit() generates final report

LibraryAPITestNGRunner Flow:
  1. Maven loads runner class
  2. @BeforeClass setup() executes
  3. For each @Test method:
     - @BeforeMethod executes
     - Test method executes
     - @AfterMethod executes
  4. @AfterClass tearDown() generates report

LibraryAPIJUnitRunner Flow:
  1. JUnit loads runner class
  2. @BeforeClass setUpClass() executes
  3. For each @Test method:
     - @Before setUp() executes
     - Test method executes
     - @After tearDown() executes
  4. @AfterClass tearDownClass() generates report
```

---

## 📊 Report Locations

```
After running tests, find reports here:

reports/
├── cucumber-testng-report.html         ← CucumberTestNGRunner
├── cucumber-testng-report.json         ← Data file
├── cucumber-junit-report.html          ← CucumberJUnitRunner
├── cucumber-junit-report.json          ← Data file
├── APITestReport_2026_01_23_*.html     ← Direct tests
└── logs/
    └── application.log                 ← Execution logs
```

---

## 🐛 Quick Troubleshooting

| Problem | Solution |
|---------|----------|
| Tests not found | Check spelling: `mvn test -Dtest=CucumberTestNGRunner` |
| No reports | Verify `reports/` folder exists and has write permissions |
| Wrong hooks | Verify glue path: `com.api.automation.hooks.testng` (not `.junit`) |
| Compilation error | Run `mvn clean compile` first |
| Duplicate execution | Don't use both `hooks.testng` and `hooks.junit` together |
| Slow execution | Use JUnit runner instead of TestNG for speed |
| Parallel issues | Use TestNG runner (JUnit has limited parallel support) |

---

## 🎯 Hook Glue Paths (IMPORTANT!)

```java
// CORRECT - TestNG
@CucumberOptions(
    glue = {
        "com.api.automation.stepDefinitions",
        "com.api.automation.hooks.testng"  ✅
    }
)

// CORRECT - JUnit
@CucumberOptions(
    glue = {
        "com.api.automation.stepDefinitions",
        "com.api.automation.hooks.junit"   ✅
    }
)

// WRONG - Don't mix frameworks!
@CucumberOptions(
    glue = {
        "com.api.automation.stepDefinitions",
        "com.api.automation.hooks.*"       ❌
    }
)

// WRONG - Missed hooks
@CucumberOptions(
    glue = "com.api.automation.stepDefinitions"  ❌
)
```

---

## 🔄 Configuration Files

### testng.xml Structure
```xml
<suite name="...">
  <test name="TestNG Standalone API Tests">
    <classes>
      <class name="com.api.automation.testrunner.LibraryAPITestNGRunner"/>
    </classes>
  </test>
  
  <test name="Cucumber BDD Tests - TestNG Runner">
    <classes>
      <class name="com.api.automation.testrunner.CucumberTestNGRunner"/>
    </classes>
  </test>
</suite>
```

### junit.xml Structure
```xml
<suite name="...">
  <test name="JUnit Standalone API Tests">
    <classes>
      <class name="com.api.automation.testrunner.LibraryAPIJUnitRunner"/>
    </classes>
  </test>
  
  <test name="Cucumber BDD Tests - JUnit Runner">
    <classes>
      <class name="com.api.automation.testrunner.CucumberJUnitRunner"/>
    </classes>
  </test>
</suite>
```

---

## 💡 Pro Tips

1. **For CI/CD pipelines**: Use JUnit runners
2. **For complex scenarios**: Use TestNG runners
3. **For quick tests**: Use Direct/Standalone runners
4. **For BDD documentation**: Use Cucumber runners
5. **For parallel execution**: Use TestNG runners only

---

## 📚 Documentation Quick Links

| Document | Purpose |
|----------|---------|
| `QUICK_START.md` | 5-minute setup guide |
| `TEST_RUNNERS_GUIDE.md` | Detailed usage instructions |
| `TEST_RUNNERS_ARCHITECTURE.md` | Technical architecture |
| `IMPLEMENTATION_SUMMARY.md` | What was implemented |
| `QUICK_REFERENCE.md` | This file - quick lookup |

---

## ✅ Pre-Run Checklist

- [ ] All dependencies installed: `mvn clean install`
- [ ] Correct runner selected
- [ ] API endpoint accessible
- [ ] `reports/` folder exists
- [ ] No port conflicts
- [ ] Log permissions set correctly

---

## 🚀 Get Started Now!

```bash
# Clone/navigate to project
cd d:\Automation\API_Testing_Framework

# Install dependencies
mvn clean install

# Run your first test
mvn test -Dtest=CucumberTestNGRunner

# Open report
start reports\cucumber-testng-report.html
```

---

**Quick Reference v1.0 | Created: January 23, 2026**
