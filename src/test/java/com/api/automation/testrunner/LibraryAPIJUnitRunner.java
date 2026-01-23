package com.api.automation.testrunner;

import com.api.automation.api.LibraryAPI;
import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.LoggerUtil;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Standalone JUnit Test Runner
 * Direct JUnit tests for Library API without Cucumber/BDD
 * Uses JUnit annotations for setup, teardown, and execution
 */
public class LibraryAPIJUnitRunner {

    private static LibraryAPI libraryAPI;

    @BeforeClass
    public static void setUpClass() {
        SparkReportManager.initializeReport();
        libraryAPI = new LibraryAPI();
        LoggerUtil.info("JUnit Setup completed - LibraryAPI initialized");
    }

    @Before
    public void setUp() {
        // This will be called before each test method
        LoggerUtil.info("[JUnit] Test setup");
    }

    @After
    public void tearDown() {
        // This will be called after each test method
        LoggerUtil.info("[JUnit] Test teardown");
    }

    @AfterClass
    public static void tearDownClass() {
        SparkReportManager.flushReport();
        LoggerUtil.info("[JUnit] Report generated at: " + SparkReportManager.getReportPath());
    }

    /**
     * Test: Search for books with valid title
     */
    @Test
    public void testSearchBooksWithValidTitle() {
        try {
            SparkReportManager.createTest("testSearchBooksWithValidTitle");
            SparkReportManager.logInfo("Starting JUnit test: testSearchBooksWithValidTitle");
            String bookTitle = "The Great Gatsby";
            
            Response response = libraryAPI.searchBooks(bookTitle);
            SparkReportManager.logInfo("API Response Status: " + response.getStatusCode());
            
            assertEquals("Expected status code 200", 200, response.getStatusCode());
            SparkReportManager.logPass("Search books test passed");
            LoggerUtil.info("Test passed");
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            LoggerUtil.error("Test failed: " + e.getMessage());
            fail("Test failed with exception: " + e.getMessage());
        }
    }

    /**
     * Test: Get book details with valid book ID
     */
    @Test
    public void testGetBookDetailsWithValidId() {
        try {
            SparkReportManager.createTest("testGetBookDetailsWithValidId");
            SparkReportManager.logInfo("Starting JUnit test: testGetBookDetailsWithValidId");
            String bookId = "1";
            
            Response response = libraryAPI.getBookByISBN(bookId);
            SparkReportManager.logInfo("API Response Status: " + response.getStatusCode());
            
            assertEquals("Expected status code 200", 200, response.getStatusCode());
            SparkReportManager.logPass("Get book details test passed");
            LoggerUtil.info("Test passed");
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            LoggerUtil.error("Test failed: " + e.getMessage());
            fail("Test failed with exception: " + e.getMessage());
        }
    }

    /**
     * Test: Search with empty result
     */
    @Test
    public void testSearchBooksWithNonExistentBook() {
        try {
            SparkReportManager.createTest("testSearchBooksWithNonExistentBook");
            SparkReportManager.logInfo("Starting JUnit test: testSearchBooksWithNonExistentBook");
            String bookTitle = "NonExistentBook12345XYZ";
            
            Response response = libraryAPI.searchBooks(bookTitle);
            SparkReportManager.logInfo("API Response Status: " + response.getStatusCode());
            
            assertEquals("Expected status code 200", 200, response.getStatusCode());
            SparkReportManager.logPass("Search with non-existent book test passed");
            LoggerUtil.info("Test passed");
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            LoggerUtil.error("Test failed: " + e.getMessage());
            fail("Test failed with exception: " + e.getMessage());
        }
    }
}
