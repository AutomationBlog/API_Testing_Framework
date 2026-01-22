# Maven Commands Reference

## Build Commands

### Clean and Install
```bash
mvn clean install
```
Downloads dependencies and compiles the project.

### Compile Only
```bash
mvn compile
```
Compiles source code only.

### Skip Tests During Build
```bash
mvn clean install -DskipTests
```

## Test Execution Commands

### Run All Tests
```bash
mvn clean test
```
Executes all tests using TestNG configuration.

### Run Specific Test Class
```bash
mvn test -Dtest=LibraryAPITest
mvn test -Dtest=LibraryAPIDataDrivenTest
mvn test -Dtest=CucumberTestRunner
```

### Run Specific Test Method
```bash
mvn test -Dtest=LibraryAPITest#testSearchBooksWithValidTitle
```

### Run Multiple Specific Tests
```bash
mvn test -Dtest=LibraryAPITest,LibraryAPIDataDrivenTest
```

### Run Tests Using TestNG XML Suite
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run Tests with Custom Configuration
```bash
mvn test -Dtest=LibraryAPITest -DargLine="-Xmx1024m"
```

## Logging Commands

### Run Tests with Detailed Output
```bash
mvn test -X
```
Shows debug-level logging.

### Quiet Mode (Less Output)
```bash
mvn test -q
```

## Package Commands

### Create JAR File
```bash
mvn package
```

### Create JAR with Dependencies
```bash
mvn assembly:assembly
```

### Skip Tests in Package
```bash
mvn package -DskipTests
```

## Clean Commands

### Remove Target Directory
```bash
mvn clean
```

### Clean and Build from Scratch
```bash
mvn clean install
```

## Dependency Commands

### Download Dependencies
```bash
mvn dependency:resolve
```

### Check Dependency Tree
```bash
mvn dependency:tree
```

### Check for Dependency Conflicts
```bash
mvn dependency:analyze
```

### Update Snapshots
```bash
mvn clean install -U
```

## Help Commands

### List Available Plugins
```bash
mvn help:describe
```

### Get POM Information
```bash
mvn help:describe -Dplugin=org.apache.maven.plugins:maven-surefire-plugin
```

## Properties & Profiles

### Set Custom Property
```bash
mvn test -Dbase.url=https://api.example.com
```

### List Available Profiles
```bash
mvn help:all-profiles
```

## Useful Combinations

### Clean, Build, and Run Tests
```bash
mvn clean install test
```

### Build Without Tests, Then Run Specific Tests
```bash
mvn clean install -DskipTests && mvn test -Dtest=LibraryAPITest
```

### Run Tests with Maven Wrapper (if available)
```bash
./mvnw clean test
```
(Windows: `mvnw.cmd clean test`)

### Parallel Test Execution
```bash
mvn test -DparallelTestClasses=true -DthreadCount=4
```

### Generate Site Documentation
```bash
mvn site
```

### Run with Specific Java Version
```bash
mvn -jdk /path/to/java/home test
```

## Environment Variables

### Set Java Memory
```bash
export MAVEN_OPTS="-Xmx2048m -Xms1024m"
mvn clean test
```

### Set JAVA_HOME
```bash
export JAVA_HOME=/path/to/java
mvn clean test
```

## Troubleshooting Commands

### Force Update of Snapshots
```bash
mvn clean install -U
```

### Offline Mode (Use Local Cache Only)
```bash
mvn -o install
```

### Check Java Version
```bash
mvn -version
```

### Validate POM Syntax
```bash
mvn validate
```

### Display Effective POM
```bash
mvn help:effective-pom
```

## Report Generation

### Generate Test Reports
```bash
mvn clean test
```
Reports are generated in `reports/` directory.

### View Surefire Reports
```bash
mvn surefire-report:report
```

## CI/CD Integration

### For Jenkins/GitHub Actions
```bash
mvn clean test -B -DskipTests=false
```

### For Docker
```bash
mvn clean install -DskipTests
```

## Advanced Options

### Skip Failing Tests and Continue
```bash
mvn test -Dmaven.test.failure.ignore=true
```

### Verify No Breaking Changes
```bash
mvn verify
```

### Run Specific Cucumber Tags
```bash
mvn test -Dtest=CucumberTestRunner -Dcucumber.options="--tags @smoke"
```

## Quick Reference Table

| Command | Purpose |
|---------|---------|
| `mvn clean install` | Build with tests |
| `mvn clean test` | Run all tests |
| `mvn test -Dtest=ClassName` | Run specific test |
| `mvn clean package -DskipTests` | Build without tests |
| `mvn dependency:tree` | Check dependencies |
| `mvn -version` | Check Maven version |
| `mvn validate` | Validate POM |
| `mvn help:active-profiles` | Check active profiles |

---

For more information, visit: https://maven.apache.org/
