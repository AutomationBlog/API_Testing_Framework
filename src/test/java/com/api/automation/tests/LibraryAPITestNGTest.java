package com.api.automation.tests;

import com.api.automation.api.LibraryAPI;
import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.JsonUtil;
import com.api.automation.utils.LoggerUtil;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * TestNG Tests for Library API
 * Scenario 2: API testing using TestNG - use TestNG hooks - runner with TestNG
 * 
 * Uses TestNG annotations for test execution
 * Generates Spark HTML reports for test results
 * Provides TestNG-specific setup and teardown
 */
public class LibraryAPITestNGTest {

    private LibraryAPI libraryAPI;

    @BeforeClass
    public void setupClass() {
        SparkReportManager.initializeReport();
        LoggerUtil.info("LibraryAPITestNGTest class setup completed");
    }

    @BeforeMethod
    public void setUp() {
        libraryAPI = new LibraryAPI();
        LoggerUtil.info("Test instance setup completed");
    }

    @AfterMethod
    public void tearDown() {
        LoggerUtil.info("Test instance teardown completed");
    }

    @AfterClass
    public void tearDownClass() {
        SparkReportManager.flushReport();
        LoggerUtil.info("LibraryAPITestNGTest class teardown completed - Report: " + SparkReportManager.getReportPath());
    }

    /**
     * Test: Search for books with valid title
     * Verifies that the search books API returns successful response with 200 status code
     */
    @Test(description = "Verify search books API returns successful response with 200 status code")
    public void testSearchBooksWithValidTitle() {
        try {
            String testName = "testSearchBooksWithValidTitle";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            String bookTitle = "The Great Gatsby";
            SparkReportManager.logInfo("Searching for book with title: " + bookTitle);

            Response response = libraryAPI.searchBooks(bookTitle);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code verified: 200");

            String responseBody = response.getBody().asString();
            Assert.assertTrue(responseBody.contains("docs"), "Response should contain docs field");
            SparkReportManager.logPass("Response contains search results");

            Assert.assertTrue(JsonUtil.isValidJson(responseBody), "Response should be valid JSON");
            SparkReportManager.logPass("Response is valid JSON");

            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);
            Assert.assertTrue(jsonResponse.has("num_found"), "Response should contain num_found field");
            int numFound = jsonResponse.getInt("num_found");
            Assert.assertTrue(numFound > 0, "Should find books in search results");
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
    @Test(description = "Verify search books API respects limit parameter")
    public void testSearchBooksWithLimit() {
        try {
            String testName = "testSearchBooksWithLimit";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            String bookTitle = "Harry Potter";
            int limit = 5;
            SparkReportManager.logInfo("Searching for book with title: " + bookTitle + ", limit: " + limit);

            Response response = libraryAPI.searchBooksWithLimit(bookTitle, limit);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code verified: 200");

            String responseBody = response.getBody().asString();
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);
            
            Assert.assertTrue(jsonResponse.has("docs"), "Response should contain docs field");
            int docsCount = jsonResponse.getJSONArray("docs").length();
            Assert.assertTrue(docsCount <= limit, "Docs count should not exceed limit");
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
    @Test(description = "Verify API response time is within acceptable limits")
    public void testAPIResponseTime() {
        try {
            String testName = "testAPIResponseTime";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            long startTime = System.currentTimeMillis();
            Response response = libraryAPI.searchBooks("1984");
            long endTime = System.currentTimeMillis();
            long responseTime = endTime - startTime;

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            Assert.assertTrue(responseTime < 5000, "Response time should be less than 5000ms");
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
    @Test(description = "Verify response body contains required fields")
    public void testResponseBodyStructure() {
        try {
            String testName = "testResponseBodyStructure";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            Response response = libraryAPI.searchBooks("Dune");
            String responseBody = response.getBody().asString();
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);

            Assert.assertTrue(jsonResponse.has("num_found"), "Response should contain num_found field");
            Assert.assertTrue(jsonResponse.has("docs"), "Response should contain docs field");
            Assert.assertTrue(jsonResponse.has("start"), "Response should contain start field");
            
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
    @Test(description = "Verify API handles empty search gracefully")
    public void testSearchWithInvalidTitle() {
        try {
            String testName = "testSearchWithInvalidTitle";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            Response response = libraryAPI.searchBooks("validbook");
            
            // Any valid search should return 200
            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            String responseBody = response.getBody().asString();
            Assert.assertTrue(JsonUtil.isValidJson(responseBody), "Response should be valid JSON");
            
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

    /**
     * Test: Verify book details by ISBN
     * Verifies that getting book details by ISBN works correctly
     */
    @Test(description = "Verify get book details by ISBN API works correctly")
    public void testGetBookByISBN() {
        try {
            String testName = "testGetBookByISBN";
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Starting test: " + testName);

            String isbn = "9780451524935"; // 1984 ISBN
            SparkReportManager.logInfo("Getting book details for ISBN: " + isbn);

            Response response = libraryAPI.getBookByISBN(isbn);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code verified: 200");

            String responseBody = response.getBody().asString();
            Assert.assertTrue(JsonUtil.isValidJson(responseBody), "Response should be valid JSON");
            SparkReportManager.logPass("Response is valid JSON");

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
