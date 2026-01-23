package com.api.automation.hooks.testng;

import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;
import java.io.File;

/**
 * TestNG Hooks - Shared setup and teardown for TestNG test classes
 * Manages SparkReport initialization and cleanup
 * Can be extended by individual TestNG test classes
 */
public class TestNGHooks {

    private static volatile boolean reportInitialized = false;
    private static final Object LOCK = new Object();

    /**
     * Initialize report before all TestNG tests
     * Called once per test class
     */
    @BeforeClass
    public static void setupReport() {
        synchronized (LOCK) {
            if (!reportInitialized) {
                cleanupOldReports();
                SparkReportManager.initializeReport();
                LoggerUtil.info("[TestNG Hooks] SparkReport initialized for test suite");
                reportInitialized = true;
            }
        }
    }

    /**
     * Setup before each test method
     * Called before each individual test method
     */
    @BeforeMethod
    public void setUp() {
        LoggerUtil.info("[TestNG Hooks] Setting up test method");
    }

    /**
     * Teardown after each test method
     * Called after each individual test method
     */
    @AfterMethod
    public void tearDown() {
        LoggerUtil.info("[TestNG Hooks] Tearing down test method");
    }

    /**
     * Flush report after all TestNG tests
     * Called once after all test methods
     */
    @AfterClass
    public static void teardownReport() {
        synchronized (LOCK) {
            SparkReportManager.flushReport();
            LoggerUtil.info("[TestNG Hooks] SparkReport flushed - Report at: " + SparkReportManager.getReportPath());
            reportInitialized = false;
        }
    }

    /**
     * Clean up old reports before initialization
     * Preserves other files like cucumber-report.json
     */
    private static void cleanupOldReports() {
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
}
