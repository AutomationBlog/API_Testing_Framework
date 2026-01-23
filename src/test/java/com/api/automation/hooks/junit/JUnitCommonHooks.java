package com.api.automation.hooks.junit;

import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import org.junit.BeforeClass;
import org.junit.AfterClass;

/**
 * JUnit Common Hooks - Shared across all JUnit test scenarios
 * Manages SparkReport initialization and cleanup for JUnit test runner
 * Can be extended by individual test classes
 */
public class JUnitCommonHooks {

    private static volatile boolean reportInitialized = false;
    private static final Object LOCK = new Object();

    /**
     * Initialize report before all JUnit tests
     * Called once per test class
     */
    @BeforeClass
    public static void setupReport() {
        synchronized (LOCK) {
            if (!reportInitialized) {
                SparkReportManager.initializeReport();
                LoggerUtil.info("[JUnit Common Hooks] SparkReport initialized for test suite");
                reportInitialized = true;
            }
        }
    }

    /**
     * Flush report after all JUnit tests
     * Called once per test class
     */
    @AfterClass
    public static void teardownReport() {
        synchronized (LOCK) {
            SparkReportManager.flushReport();
            LoggerUtil.info("[JUnit Common Hooks] SparkReport flushed - Report at: " + SparkReportManager.getReportPath());
        }
    }

    /**
     * Clean up old reports before initialization
     * Preserves other files like cucumber-report.json
     */
    protected static void cleanupOldReports() {
        java.io.File reportsDir = new java.io.File(System.getProperty("user.dir") + "/reports");
        if (reportsDir.exists() && reportsDir.isDirectory()) {
            java.io.File[] htmlFiles = reportsDir.listFiles((dir, name) -> 
                name.endsWith(".html") && name.startsWith("APITestReport_"));
            
            if (htmlFiles != null && htmlFiles.length > 0) {
                for (java.io.File file : htmlFiles) {
                    if (file.delete()) {
                        LoggerUtil.info("[JUnit Common Hooks] Cleaned up old report: " + file.getName());
                    }
                }
            }
        }
    }
}
