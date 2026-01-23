package com.api.automation.testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Cucumber TestNG Runner for BDD tests
 * Executes feature files using TestNG framework
 * Uses common hooks from com.api.automation.stepDefinitions
 */
@CucumberOptions(features = "src/test/resources/features", glue = { "com.api.automation.stepDefinitions" }, plugin = {
        "pretty",
        "html:reports/cucumber-testng-report.html",
        "json:reports/cucumber-testng-report.json"
}, monochrome = true, tags = "", dryRun = false)
public class CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
