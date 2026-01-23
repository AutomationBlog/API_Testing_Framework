package com.api.automation.stepDefinitions;

import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import java.io.File;

/**
 * Common Cucumber Hooks for JUnit and TestNG
 * Manages SparkReport initialization and cleanup
 * Ensures single consolidated report for entire test suite
 * Used by both JUnit and TestNG test runners
 */
public class Hooks {

    // Static synchronization to ensure only one report per suite run
    private static volatile boolean reportInitialized = false;
    private static volatile int scenarioExecutionCount = 0;
    private static final Object LOCK = new Object();

    // Expected number of scenarios - update this if you add more feature scenarios
    private static final int EXPECTED_SCENARIO_COUNT = 6;

    /**
     * Initialize report before first scenario only
     * Cleans up old reports and creates fresh report for suite
     * Uses synchronization to prevent multiple initializations
     */
    @Before(order = 0)
    public void initializeReport() {
        synchronized (LOCK) {
            if (!reportInitialized) {
                // Clean up old reports before initializing new one
                cleanupOldReports();

                SparkReportManager.initializeReport();
                LoggerUtil.info("SparkReport initialized for test suite");
                reportInitialized = true;
                scenarioExecutionCount = 0;
            }
        }
    }

    /**
     * Delete old HTML report files from reports directory
     * Preserves other files like cucumber-report.json
     */
    private static void cleanupOldReports() {
        File reportsDir = new File(System.getProperty("user.dir") + "/reports");
        if (reportsDir.exists() && reportsDir.isDirectory()) {
            File[] htmlFiles = reportsDir
                    .listFiles((dir, name) -> name.endsWith(".html") && name.startsWith("APITestReport_"));

            if (htmlFiles != null && htmlFiles.length > 0) {
                for (File file : htmlFiles) {
                    if (file.delete()) {
                        LoggerUtil.info("Cleaned up old report: " + file.getName());
                    }
                }
            }
        }
    }

    /**
     * Create test instance before each scenario
     * 
     * @param scenario The Cucumber scenario being executed
     */
    @Before(order = 1)
    public void beforeScenario(io.cucumber.java.Scenario scenario) {
        synchronized (LOCK) {
            scenarioExecutionCount++;
        }
        SparkReportManager.createTest(scenario.getName(), scenario.getId());
        LoggerUtil.info("Test created: " + scenario.getName());
    }

    /**
     * Log test result after each scenario
     * 
     * @param scenario The Cucumber scenario that was executed
     */
    @After(order = 1)
    public void afterScenario(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            SparkReportManager.logFail("Test failed: " + scenario.getName());
            LoggerUtil.error("Test failed: " + scenario.getName());
        } else {
            SparkReportManager.logPass("Test passed: " + scenario.getName());
            LoggerUtil.info("Test passed: " + scenario.getName());
        }
    }

    /**
     * Flush report after last scenario
     * Runs after each scenario but only actually flushes when all scenarios are
     * complete
     */
    @After(order = 0)
    public void flushReport() {
        synchronized (LOCK) {
            // Check if this is the last scenario by comparing count with expected count
            if (scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT && reportInitialized) {
                SparkReportManager.flushReport();
                LoggerUtil.info("SparkReport flushed after " + scenarioExecutionCount + " scenarios");
                reportInitialized = false;
                scenarioExecutionCount = 0;
            }
        }
    }

    /**
     * Explicit static method to reset report state (useful for testing)
     */
    public static void resetReportState() {
        synchronized (LOCK) {
            reportInitialized = false;
            scenarioExecutionCount = 0;
        }
    }
}
