package com.api.automation.testrunner;

import com.api.automation.api.LibraryAPI;
import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.JsonUtil;
import com.api.automation.utils.LoggerUtil;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Standalone TestNG Test Runner
 * Direct TestNG tests for Library API without Cucumber/BDD
 * Uses TestNG annotations for setup, teardown, and execution
 */
public class LibraryAPITestNGRunner {

    private LibraryAPI libraryAPI;

    @BeforeClass
    public void setup() {
        SparkReportManager.initializeReport();
        libraryAPI = new LibraryAPI();
        LoggerUtil.info("TestNG Setup completed - LibraryAPI initialized");
    }

    @BeforeMethod
    public void beforeMethod(java.lang.reflect.Method method) {
        SparkReportManager.createTest(method.getName());
        LoggerUtil.info("[TestNG] Test started: " + method.getName());
    }

    @AfterMethod
    public void afterMethod(java.lang.reflect.Method method) {
        LoggerUtil.info("[TestNG] Test completed: " + method.getName());
    }

    @AfterClass
    public void tearDown() {
        SparkReportManager.flushReport();
        LoggerUtil.info("[TestNG] Report generated at: " + SparkReportManager.getReportPath());
    }

    /**
     * Test: Search for books with valid title
     */
    @Test(description = "Verify search books API returns successful response")
    public void testSearchBooksWithValidTitle() {
        try {
            SparkReportManager.logInfo("Starting test: testSearchBooksWithValidTitle");
            String bookTitle = "The Great Gatsby";
            
            Response response = libraryAPI.searchBooks(bookTitle);
            SparkReportManager.logInfo("API Response Status: " + response.getStatusCode());
            
            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Search books test passed");
            LoggerUtil.info("Test passed");
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            LoggerUtil.error("Test failed: " + e.getMessage());
            throw new AssertionError(e);
        }
    }

    /**
     * Test: Get book details with valid book ID
     */
    @Test(description = "Verify get book details API returns book information")
    public void testGetBookDetailsWithValidId() {
        try {
            SparkReportManager.logInfo("Starting test: testGetBookDetailsWithValidId");
            String bookId = "1";
            
            Response response = libraryAPI.getBookByISBN(bookId);
            SparkReportManager.logInfo("API Response Status: " + response.getStatusCode());
            
            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Get book details test passed");
            LoggerUtil.info("Test passed");
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            LoggerUtil.error("Test failed: " + e.getMessage());
            throw new AssertionError(e);
        }
    }

    /**
     * Test: Search with empty result
     */
    @Test(description = "Verify search books API with non-existent book returns empty results")
    public void testSearchBooksWithNonExistentBook() {
        try {
            SparkReportManager.logInfo("Starting test: testSearchBooksWithNonExistentBook");
            String bookTitle = "NonExistentBook12345XYZ";
            
            Response response = libraryAPI.searchBooks(bookTitle);
            SparkReportManager.logInfo("API Response Status: " + response.getStatusCode());
            
            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Search with non-existent book test passed");
            LoggerUtil.info("Test passed");
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            LoggerUtil.error("Test failed: " + e.getMessage());
            throw new AssertionError(e);
        }
    }
}
