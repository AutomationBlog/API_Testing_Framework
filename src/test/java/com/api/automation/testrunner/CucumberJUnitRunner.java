package com.api.automation.testrunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Cucumber JUnit Runner
 * Scenario 3: API testing using JUnit - Cucumber - use Cucumber hooks - JUnit runner
 * 
 * Executes feature files using JUnit framework with Cucumber integration
 * Uses JUnitCucumberHooks for setup/teardown
 * Generates Spark HTML and Cucumber JSON reports
 */
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.api.automation.stepDefinitions",
        "com.api.automation.hooks.junit"
    },
    plugin = {
        "pretty",
        "html:reports/cucumber-junit-report.html",
        "json:reports/cucumber-junit-report.json"
    },
    monochrome = true,
    tags = "",
    dryRun = false
)
public class CucumberJUnitRunner {
    /**
     * No implementation needed - Cucumber annotations handle test execution
     * 
     * Run this test using:
     * mvn test -Dtest=CucumberJUnitRunner
     * 
     * Or with specific tags:
     * mvn test -Dtest=CucumberJUnitRunner -Dcucumber.filter.tags="@smoke"
     */
}
