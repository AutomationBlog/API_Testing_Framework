package com.api.automation.testrunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Cucumber JUnit Runner for BDD tests
 * Executes feature files using JUnit framework
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.api.automation.stepDefinitions", "com.api.automation.hooks.junit"},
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
    // This class remains empty, it's used only as a test runner with JUnit annotations
}
