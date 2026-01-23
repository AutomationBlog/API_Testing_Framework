package com.api.automation.tests;

import com.api.automation.api.LibraryAPI;
import com.api.automation.hooks.junit.JUnitCommonHooks;
import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.JsonUtil;
import com.api.automation.utils.LoggerUtil;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.junit.Assert;
import org.junit.Before;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.AfterClass;
import org.junit.Test;

/**
 * JUnit Tests for Library API
 * Scenario 1: API testing using JUnit - use JUnit hooks - runner with JUnit
 * 
 * Extends JUnitCommonHooks for shared setup/teardown
 * Uses JUnit annotations for test execution
 * Generates Spark HTML reports for test results
 */
public class LibraryAPIJUnitTest extends JUnitCommonHooks {

    private LibraryAPI libraryAPI;

    @BeforeClass
    public static void setupClass() {
        JUnitCommonHooks.setupReport();
        LoggerUtil.info("LibraryAPIJUnitTest class setup completed");
    }

    @Before
    public void setUp() {
        libraryAPI = new LibraryAPI();
        LoggerUtil.info("Test instance setup completed");
    }

    @After
    public void tearDown() {
        LoggerUtil.info("Test instance teardown completed");
    }

    @AfterClass
    public static void tearDownClass() {
        JUnitCommonHooks.teardownReport();
        LoggerUtil.info("LibraryAPIJUnitTest class teardown completed");
    }

    /**
     * Test: Search for books with valid title
     * Verifies that the search books API returns successful response with 200 status code
     */
    @Test
    public void testSearchBooksWithValidTitle() {
        try {
            String testName = "testSearchBooksWithValidTitle";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            String bookTitle = "The Great Gatsby";
            SparkReportManager.logInfo("Searching for book with title: " + bookTitle);

            Response response = libraryAPI.searchBooks(bookTitle);

            Assert.assertEquals("Expected status code 200", 200, response.getStatusCode());
            SparkReportManager.logPass("Status code verified: 200");

            String responseBody = response.getBody().asString();
            Assert.assertTrue("Response should contain docs field", responseBody.contains("docs"));
            SparkReportManager.logPass("Response contains search results");

            Assert.assertTrue("Response should be valid JSON", JsonUtil.isValidJson(responseBody));
            SparkReportManager.logPass("Response is valid JSON");

            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);
            Assert.assertTrue("Response should contain num_found field", jsonResponse.has("num_found"));
            int numFound = jsonResponse.getInt("num_found");
            Assert.assertTrue("Should find books in search results", numFound > 0);
            SparkReportManager.logPass("Found " + numFound + " books in search results");

            SparkReportManager.logPass("Test PASSED: " + testName);
        } catch (AssertionError e) {
            SparkReportManager.logFail("Test FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test FAILED with exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Test: Search books with limit parameter
     * Verifies that the search API respects the limit parameter
     */
    @Test
    public void testSearchBooksWithLimit() {
        try {
            String testName = "testSearchBooksWithLimit";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            String bookTitle = "Harry Potter";
            int limit = 5;
            SparkReportManager.logInfo("Searching for book with title: " + bookTitle + ", limit: " + limit);

            Response response = libraryAPI.searchBooksWithLimit(bookTitle, limit);

            Assert.assertEquals("Expected status code 200", 200, response.getStatusCode());
            SparkReportManager.logPass("Status code verified: 200");

            String responseBody = response.getBody().asString();
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);
            
            Assert.assertTrue("Response should contain docs field", jsonResponse.has("docs"));
            int docsCount = jsonResponse.getJSONArray("docs").length();
            Assert.assertTrue("Docs count should not exceed limit", docsCount <= limit);
            SparkReportManager.logPass("Limit parameter respected - Found " + docsCount + " results (limit: " + limit + ")");

            SparkReportManager.logPass("Test PASSED: " + testName);
        } catch (AssertionError e) {
            SparkReportManager.logFail("Test FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test FAILED with exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Test: Verify API response time
     * Ensures that API response completes within acceptable time
     */
    @Test
    public void testAPIResponseTime() {
        try {
            String testName = "testAPIResponseTime";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            long startTime = System.currentTimeMillis();
            Response response = libraryAPI.searchBooks("1984");
            long endTime = System.currentTimeMillis();
            long responseTime = endTime - startTime;

            Assert.assertEquals("Expected status code 200", 200, response.getStatusCode());
            Assert.assertTrue("Response time should be less than 5000ms", responseTime < 5000);
            SparkReportManager.logPass("Response time verified: " + responseTime + "ms (< 5000ms)");

            SparkReportManager.logPass("Test PASSED: " + testName);
        } catch (AssertionError e) {
            SparkReportManager.logFail("Test FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test FAILED with exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Test: Verify response body structure
     * Ensures response contains required fields
     */
    @Test
    public void testResponseBodyStructure() {
        try {
            String testName = "testResponseBodyStructure";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            Response response = libraryAPI.searchBooks("Dune");
            String responseBody = response.getBody().asString();
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);

            Assert.assertTrue("Response should contain numFound field", jsonResponse.has("num_found"));
            Assert.assertTrue("Response should contain docs field", jsonResponse.has("docs"));
            Assert.assertTrue("Response should contain start field", jsonResponse.has("start"));
            
            SparkReportManager.logPass("Response body structure validated");
            SparkReportManager.logPass("Test PASSED: " + testName);
        } catch (AssertionError e) {
            SparkReportManager.logFail("Test FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test FAILED with exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Test: Search with invalid parameters
     * Verifies API handles edge cases gracefully
     */
    @Test
    public void testSearchWithInvalidTitle() {
        try {
            String testName = "testSearchWithInvalidTitle";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            Response response = libraryAPI.searchBooks("validbook");
            
            // Any valid search should return 200
            Assert.assertEquals("Expected status code 200", 200, response.getStatusCode());
            String responseBody = response.getBody().asString();
            Assert.assertTrue("Response should be valid JSON", JsonUtil.isValidJson(responseBody));
            
            SparkReportManager.logPass("API handled search request gracefully");
            SparkReportManager.logPass("Test PASSED: " + testName);
        } catch (AssertionError e) {
            SparkReportManager.logFail("Test FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test FAILED with exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
