# 🎯 API Testing Framework - START HERE

Welcome! This is your entry point to the API Testing Framework.

## ⚡ Quick Start (2 minutes)

```bash
cd d:\Automation\API_Testing_Framework
mvn clean install
mvn clean test
```

Then open: `reports/APITestReport_[timestamp].html`

---

## 📚 Documentation Guide

### Choose Your Path:

**🏃 I want to start testing RIGHT NOW**
→ Read: [GETTING_STARTED.md](GETTING_STARTED.md) (5 min)

**📖 I want to understand the framework**
→ Read: [README.md](README.md) (20 min)

**🎬 I want a step-by-step setup**
→ Read: [QUICKSTART.md](QUICKSTART.md) (10 min)

**📊 I want to see what's included**
→ Read: [COMPLETE_CHECKLIST.md](COMPLETE_CHECKLIST.md) (5 min)

**🏗️ I want to understand the architecture**
→ Read: [VISUAL_OVERVIEW.md](VISUAL_OVERVIEW.md) (10 min)

**🛠️ I want Maven command reference**
→ Read: [MAVEN_COMMANDS.md](MAVEN_COMMANDS.md) (5 min)

**📋 I want the full project summary**
→ Read: [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) (15 min)

**📂 I want to see the file structure**
→ Read: [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) (10 min)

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
