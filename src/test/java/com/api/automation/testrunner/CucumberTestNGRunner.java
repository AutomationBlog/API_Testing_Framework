package com.api.automation.testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Cucumber TestNG Runner
 * Scenario 4: API testing using TestNG - Cucumber - Cucumber hooks - TestNG runner
 * 
 * Executes feature files using TestNG framework with Cucumber integration
 * Uses TestNGCucumberHooks for setup/teardown
 * Generates Spark HTML and Cucumber JSON reports
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.api.automation.stepDefinitions",
        "com.api.automation.hooks.testng"
    },
    plugin = {
        "pretty",
        "html:reports/cucumber-testng-report.html",
        "json:reports/cucumber-testng-report.json"
    },
    monochrome = true,
    tags = "",
    dryRun = false
)
public class CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    /**
     * DataProvider for parallel execution capability
     * Can be configured for parallel test execution
     * 
     * @return scenarios
     */
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    /**
     * Run this test using:
     * mvn test -Dtest=CucumberTestNGRunner
     * 
     * Or with specific tags:
     * mvn test -Dtest=CucumberTestNGRunner -Dcucumber.filter.tags="@smoke"
     * 
     * Or with TestNG:
     * mvn test -Dsuites=testng.xml
     */
}
