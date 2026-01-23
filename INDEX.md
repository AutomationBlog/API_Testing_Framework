# 🚀 API Testing Framework

A comprehensive, production-ready API automation framework built with Java, Maven, Rest Assured, Cucumber, TestNG, and ExtentReports.

## 📚 Documentation

- **[README.md](README.md)** - Complete framework documentation
- **[HOOKS_GUIDE.md](HOOKS_GUIDE.md)** - Cucumber hooks and test lifecycle details

## ⚡ Quick Start

```bash
# 1. Build the project
mvn clean install

# 2. Run all tests
mvn clean test

# 3. View the report
reports/APITestReport_YYYY_MM_DD_HH_MM_SS.html
```

---

## 📂 Project Structure

```
src/
├── main/java/com/api/automation/
│   ├── api/              # REST API clients
│   ├── config/           # Configuration management
│   ├── reports/          # Report generation
│   └── utils/            # Utility classes
└── test/
    ├── java/com/api/automation/
    │   ├── stepDefinitions/
    │   │   ├── Hooks.java              # ⭐ Test setup/teardown
    │   │   └── LibraryAPISteps.java    # Step implementations
    │   └── tests/
    │       ├── LibraryAPITest.java
    │       ├── LibraryAPIDataDrivenTest.java
    │       └── CucumberTestRunner.java
    └── resources/
        ├── features/      # BDD scenarios
        └── testdata/      # Test data files
```

---

## ✨ Key Features

- ✅ **BDD Testing** with Cucumber & Gherkin
- ✅ **REST API Testing** with Rest Assured
- ✅ **HTML Reports** with ExtentReports Spark
- ✅ **Cucumber Hooks** for automatic setup/teardown
- ✅ **TestNG** for unit & data-driven tests
- ✅ **Comprehensive Logging** with Log4j2
- ✅ **Externalized Configuration**
- ✅ **Utility Classes** for JSON, Excel, and Logging

---

## 🎯 What You Have

A complete, production-ready API testing framework with:

✅ **11 Java Classes** - API client, utilities, configuration, reporting  
✅ **11 Test Methods** - Ready-to-run TestNG tests  
✅ **4 Data-Driven Tests** - Excel-based parameterized tests  
✅ **6 BDD Scenarios** - Cucumber feature files  
✅ **Spark HTML Reports** - Beautiful test reports  
✅ **Utility Classes** - JSON and Excel handling  
✅ **8 Documentation Files** - Everything explained  

---

## 🚀 Three Ways to Use This

### Option 1: Run Tests Immediately
```bash
mvn clean test
```
Tests run against Open Library API. See results in `reports/`.

### Option 2: Learn the Framework
1. Read [README.md](README.md)
2. Explore the code in `src/`
3. Understand patterns in test classes

### Option 3: Adapt for Your API
1. Update `src/main/java/com/api/automation/api/LibraryAPI.java`
2. Add your API endpoints
3. Write tests following the patterns
4. Generate reports

---

## 📂 Key Directories

```
src/main/java/        → Production code (API, config, utils)
src/test/java/        → Test code (TestNG, Cucumber)
src/test/resources/   → Features, test data
```

---

## 📖 Files Overview

| File | Purpose | Read Time |
|------|---------|-----------|
| [GETTING_STARTED.md](GETTING_STARTED.md) | Quick reference | 5 min |
| [README.md](README.md) | Complete guide | 20 min |
| [QUICKSTART.md](QUICKSTART.md) | Setup guide | 10 min |
| [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | Overview | 15 min |
| [MAVEN_COMMANDS.md](MAVEN_COMMANDS.md) | Maven reference | 5 min |
| [COMPLETE_CHECKLIST.md](COMPLETE_CHECKLIST.md) | What's included | 5 min |
| [VISUAL_OVERVIEW.md](VISUAL_OVERVIEW.md) | Architecture | 10 min |
| [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) | File structure | 10 min |
| [DELIVERY_SUMMARY.md](DELIVERY_SUMMARY.md) | Delivery details | 5 min |

---

## ✅ Basic Commands

```bash
# Build the project
mvn clean install

# Run ALL tests
mvn clean test

# Run specific test class
mvn test -Dtest=LibraryAPITest

# Run data-driven tests
mvn test -Dtest=LibraryAPIDataDrivenTest

# Run BDD tests
mvn test -Dtest=CucumberTestRunner

# Check dependencies
mvn dependency:tree
```

---

## 🎓 Learning Path

**Beginner** → [GETTING_STARTED.md](GETTING_STARTED.md)  
**Intermediate** → [README.md](README.md)  
**Advanced** → [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md)  
**Reference** → [MAVEN_COMMANDS.md](MAVEN_COMMANDS.md)  

---

## 💡 Quick Tips

1. **First Time?** Read [GETTING_STARTED.md](GETTING_STARTED.md) first
2. **Want to run tests?** Use: `mvn clean test`
3. **Need help?** Check [README.md](README.md) troubleshooting section
4. **New to Maven?** See [MAVEN_COMMANDS.md](MAVEN_COMMANDS.md)

---

## 🎉 You're All Set!

Everything is configured and ready to use. No additional setup needed.

**Next Step**: Choose a documentation file above and get started!

---

**Framework Version**: 1.0.0  
**Status**: ✅ Production Ready  
**Created**: January 2026  

**Let's test! 🚀**
