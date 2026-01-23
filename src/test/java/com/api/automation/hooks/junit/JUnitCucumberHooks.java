package com.api.automation.hooks.junit;

import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import io.cucumber.java.Before;
import io.cucumber.java.After;

/**
 * Cucumber Hooks for JUnit Runner
 * Manages per-scenario setup and teardown for Cucumber-JUnit integration
 * Works with CucumberJUnitRunner for BDD-style testing with JUnit
 */
public class JUnitCucumberHooks {

    private static volatile boolean reportInitialized = false;
    private static final Object LOCK = new Object();

    /**
     * Initialize report before first scenario (JUnit-Cucumber)
     * Uses synchronization to prevent multiple initializations
     */
    @Before(order = 0)
    public void initializeReportJUnitCucumber() {
        synchronized (LOCK) {
            if (!reportInitialized) {
                cleanupOldReports();
                SparkReportManager.initializeReport();
                LoggerUtil.info("[JUnit Cucumber Hooks] SparkReport initialized");
                reportInitialized = true;
            }
        }
    }

    /**
     * Create test instance before each scenario (JUnit-Cucumber)
     * 
     * @param scenario The Cucumber scenario being executed
     */
    @Before(order = 1)
    public void beforeScenarioJUnitCucumber(io.cucumber.java.Scenario scenario) {
        SparkReportManager.createTest(scenario.getName(), scenario.getId());
        LoggerUtil.info("[JUnit Cucumber Hooks] Test created: " + scenario.getName());
    }

    /**
     * Log test result after each scenario (JUnit-Cucumber)
     * 
     * @param scenario The Cucumber scenario that was executed
     */
    @After(order = 1)
    public void afterScenarioJUnitCucumber(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            SparkReportManager.logFail("Test failed: " + scenario.getName());
            LoggerUtil.error("[JUnit Cucumber Hooks] Test failed: " + scenario.getName());
        } else {
            SparkReportManager.logPass("Test passed: " + scenario.getName());
            LoggerUtil.info("[JUnit Cucumber Hooks] Test passed: " + scenario.getName());
        }
    }

    /**
     * Flush report after all scenarios (JUnit-Cucumber)
     */
    @After(order = 0)
    public void flushReportJUnitCucumber() {
        SparkReportManager.flushReport();
        LoggerUtil.info("[JUnit Cucumber Hooks] SparkReport flushed");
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
                        LoggerUtil.info("[JUnit Cucumber Hooks] Cleaned up old report: " + file.getName());
                    }
                }
            }
        }
    }
}
