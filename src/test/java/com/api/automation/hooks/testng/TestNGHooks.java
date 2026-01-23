package com.api.automation.hooks.testng;

import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import java.io.File;

/**
 * TestNG-specific Cucumber Hooks
 * Manages SparkReport initialization and cleanup for TestNG test runner
 * Ensures single consolidated report for entire TestNG test suite
 */
public class TestNGHooks {

    // Static synchronization to ensure only one report per suite run
    private static volatile boolean reportInitialized = false;
    private static volatile int scenarioExecutionCount = 0;
    private static final Object LOCK = new Object();
    
    // Expected number of scenarios - update this if you add more feature scenarios
    private static final int EXPECTED_SCENARIO_COUNT = 6;

    /**
     * Initialize report before first scenario only (TestNG)
     * Cleans up old reports and creates fresh report for suite
     * Uses synchronization to prevent multiple initializations
     */
    @Before(order = 0)
    public void initializeReportTestNG() {
        synchronized (LOCK) {
            if (!reportInitialized) {
                // Clean up old reports before initializing new one
                cleanupOldReportsTestNG();
                
                SparkReportManager.initializeReport();
                LoggerUtil.info("[TestNG Hooks] SparkReport initialized for test suite");
                reportInitialized = true;
                scenarioExecutionCount = 0;
            }
        }
    }

    /**
     * Delete old HTML report files from reports directory (TestNG)
     * Preserves other files like cucumber-report.json
     */
    private static void cleanupOldReportsTestNG() {
        File reportsDir = new File(System.getProperty("user.dir") + "/reports");
        if (reportsDir.exists() && reportsDir.isDirectory()) {
            File[] htmlFiles = reportsDir.listFiles((dir, name) -> 
                name.endsWith(".html") && name.startsWith("APITestReport_"));
            
            if (htmlFiles != null && htmlFiles.length > 0) {
                for (File file : htmlFiles) {
                    if (file.delete()) {
                        LoggerUtil.info("[TestNG Hooks] Cleaned up old report: " + file.getName());
                    }
                }
            }
        }
    }

    /**
     * Create test instance before each scenario (TestNG)
     * 
     * @param scenario The Cucumber scenario being executed
     */
    @Before(order = 1)
    public void beforeScenarioTestNG(io.cucumber.java.Scenario scenario) {
        synchronized (LOCK) {
            scenarioExecutionCount++;
        }
        SparkReportManager.createTest(scenario.getName(), scenario.getId());
        LoggerUtil.info("[TestNG Hooks] Test created: " + scenario.getName());
    }

    /**
     * Log test result after each scenario (TestNG)
     * 
     * @param scenario The Cucumber scenario that was executed
     */
    @After(order = 1)
    public void afterScenarioTestNG(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            SparkReportManager.logFail("Test failed: " + scenario.getName());
            LoggerUtil.error("[TestNG Hooks] Test failed: " + scenario.getName());
        } else {
            SparkReportManager.logPass("Test passed: " + scenario.getName());
            LoggerUtil.info("[TestNG Hooks] Test passed: " + scenario.getName());
        }
    }

    /**
     * Flush report after last scenario (TestNG)
     * Runs after each scenario but only actually flushes when all scenarios are complete
     */
    @After(order = 0)
    public void flushReportTestNG() {
        synchronized (LOCK) {
            // Check if this is the last scenario by comparing count with expected count
            if (scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT && reportInitialized) {
                SparkReportManager.flushReport();
                LoggerUtil.info("[TestNG Hooks] SparkReport flushed after " + scenarioExecutionCount + " scenarios");
                reportInitialized = false;
                scenarioExecutionCount = 0;
            }
        }
    }

    /**
     * Explicit static method to reset report state (useful for testing)
     */
    public static void resetReportStateTestNG() {
        synchronized (LOCK) {
            reportInitialized = false;
            scenarioExecutionCount = 0;
        }
    }
}
