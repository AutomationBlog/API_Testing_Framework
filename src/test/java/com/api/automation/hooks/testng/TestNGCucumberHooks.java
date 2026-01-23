package com.api.automation.hooks.testng;

import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import io.cucumber.java.Before;
import io.cucumber.java.After;

/**
 * Cucumber Hooks for TestNG Runner
 * Manages per-scenario setup and teardown for Cucumber-TestNG integration
 * Works with CucumberTestNGRunner for BDD-style testing with TestNG
 */
public class TestNGCucumberHooks {

    private static volatile boolean reportInitialized = false;
    private static volatile int scenarioExecutionCount = 0;
    private static final Object LOCK = new Object();
    private static final int EXPECTED_SCENARIO_COUNT = 6;

    /**
     * Initialize report before first scenario (TestNG-Cucumber)
     * Cleans up old reports and creates fresh report for suite
     * Uses synchronization to prevent multiple initializations
     */
    @Before(order = 0)
    public void initializeReportTestNGCucumber() {
        synchronized (LOCK) {
            if (!reportInitialized) {
                cleanupOldReports();
                SparkReportManager.initializeReport();
                LoggerUtil.info("[TestNG Cucumber Hooks] SparkReport initialized for test suite");
                reportInitialized = true;
                scenarioExecutionCount = 0;
            }
        }
    }

    /**
     * Create test instance before each scenario (TestNG-Cucumber)
     * 
     * @param scenario The Cucumber scenario being executed
     */
    @Before(order = 1)
    public void beforeScenarioTestNGCucumber(io.cucumber.java.Scenario scenario) {
        synchronized (LOCK) {
            scenarioExecutionCount++;
        }
        SparkReportManager.createTest(scenario.getName(), scenario.getId());
        LoggerUtil.info("[TestNG Cucumber Hooks] Test created: " + scenario.getName());
    }

    /**
     * Log test result after each scenario (TestNG-Cucumber)
     * 
     * @param scenario The Cucumber scenario that was executed
     */
    @After(order = 1)
    public void afterScenarioTestNGCucumber(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            SparkReportManager.logFail("Test failed: " + scenario.getName());
            LoggerUtil.error("[TestNG Cucumber Hooks] Test failed: " + scenario.getName());
        } else {
            SparkReportManager.logPass("Test passed: " + scenario.getName());
            LoggerUtil.info("[TestNG Cucumber Hooks] Test passed: " + scenario.getName());
        }
    }

    /**
     * Flush report after last scenario (TestNG-Cucumber)
     * Runs after each scenario but only flushes when all scenarios are complete
     */
    @After(order = 0)
    public void flushReportTestNGCucumber() {
        synchronized (LOCK) {
            if (scenarioExecutionCount >= EXPECTED_SCENARIO_COUNT) {
                SparkReportManager.flushReport();
                LoggerUtil.info("[TestNG Cucumber Hooks] SparkReport flushed - Report at: " + SparkReportManager.getReportPath());
            }
        }
    }

    /**
     * Clean up old reports before initialization
     */
    private static void cleanupOldReports() {
        java.io.File reportsDir = new java.io.File(System.getProperty("user.dir") + "/reports");
        if (reportsDir.exists() && reportsDir.isDirectory()) {
            java.io.File[] htmlFiles = reportsDir.listFiles((dir, name) -> 
                name.endsWith(".html") && name.startsWith("APITestReport_"));
            
            if (htmlFiles != null && htmlFiles.length > 0) {
                for (java.io.File file : htmlFiles) {
                    if (file.delete()) {
                        LoggerUtil.info("[TestNG Cucumber Hooks] Cleaned up old report: " + file.getName());
                    }
                }
            }
        }
    }
}
