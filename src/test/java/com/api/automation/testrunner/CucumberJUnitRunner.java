package com.api.automation.testrunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Cucumber JUnit Runner for BDD tests
 * Executes feature files using JUnit framework
 * Uses common hooks from com.api.automation.stepDefinitions
 */
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features", glue = { "com.api.automation.stepDefinitions" }, plugin = {
                "pretty",
                "html:reports/cucumber-junit-report.html",
                "json:reports/cucumber-junit-report.json"
}, monochrome = true, tags = "", dryRun = false)
public class CucumberJUnitRunner {
        // JUnit trigger class - uses common hooks and step definitions
}
