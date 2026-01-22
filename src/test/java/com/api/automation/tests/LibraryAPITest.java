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
 * TestNG tests for Library API
 */
public class LibraryAPITest {

    private LibraryAPI libraryAPI;

    @BeforeClass
    public void setup() {
        SparkReportManager.initializeReport();
        libraryAPI = new LibraryAPI();
        LoggerUtil.info("Setup completed - LibraryAPI initialized");
    }

    @BeforeMethod
    public void beforeMethod(java.lang.reflect.Method method) {
        SparkReportManager.createTest(method.getName());
        LoggerUtil.info("Test started: " + method.getName());
    }

    @AfterMethod
    public void afterMethod(java.lang.reflect.Method method) {
        LoggerUtil.info("Test completed: " + method.getName());
    }

    @AfterClass
    public void tearDown() {
        SparkReportManager.flushReport();
        LoggerUtil.info("Report generated at: " + SparkReportManager.getReportPath());
    }

    /**
     * Test: Search for books with valid title
     */
    @Test(description = "Verify search books API returns successful response")
    public void testSearchBooksWithValidTitle() {
        try {
            SparkReportManager.logInfo("Starting test: testSearchBooksWithValidTitle");
            String bookTitle = "The Great Gatsby";

            SparkReportManager.logInfo("Calling search books API with title: " + bookTitle);
            Response response = libraryAPI.searchBooks(bookTitle);

            SparkReportManager.logInfo("Verifying response status code");
            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code is 200");

            SparkReportManager.logInfo("Verifying response body contains search results");
            String responseBody = response.getBody().asString();
            Assert.assertTrue(responseBody.contains("docs"), "Response does not contain docs field");
            SparkReportManager.logPass("Search results found in response");

            SparkReportManager.logInfo("Verifying response is valid JSON");
            Assert.assertTrue(JsonUtil.isValidJson(responseBody), "Response is not valid JSON");
            SparkReportManager.logPass("Response is valid JSON");

            SparkReportManager.logInfo("Verifying response contains num_found field");
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);
            Assert.assertTrue(jsonResponse.has("num_found"), "Response does not contain num_found field");
            int numFound = jsonResponse.getInt("num_found");
            Assert.assertTrue(numFound > 0, "No books found in search results");
            SparkReportManager.logPass("Books found in search results: " + numFound);

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Test: Search books with limit parameter
     */
    @Test(description = "Verify search books API respects limit parameter")
    public void testSearchBooksWithLimit() {
        try {
            SparkReportManager.logInfo("Starting test: testSearchBooksWithLimit");
            String bookTitle = "Harry Potter";
            int limit = 5;

            SparkReportManager.logInfo("Calling search books API with title: " + bookTitle + ", limit: " + limit);
            Response response = libraryAPI.searchBooksWithLimit(bookTitle, limit);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code is 200");

            String responseBody = response.getBody().asString();
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);

            SparkReportManager.logInfo("Verifying response respects limit parameter");
            int docsCount = jsonResponse.getJSONArray("docs").length();
            Assert.assertTrue(docsCount <= limit, "Response returned more items than requested limit");
            SparkReportManager.logPass("Limit parameter is respected. Items returned: " + docsCount);

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Test: Get book by ISBN
     */
    @Test(description = "Verify get book by ISBN API returns book details")
    public void testGetBookByISBN() {
        try {
            SparkReportManager.logInfo("Starting test: testGetBookByISBN");
            String isbn = "9780451524935"; // The Great Gatsby ISBN

            SparkReportManager.logInfo("Calling get book by ISBN API with ISBN: " + isbn);
            Response response = libraryAPI.getBookByISBN(isbn);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code is 200");

            String responseBody = response.getBody().asString();
            Assert.assertFalse(responseBody.isEmpty(), "Response body is empty");
            SparkReportManager.logPass("Response body is not empty");

            SparkReportManager.logInfo("Verifying response is valid JSON");
            Assert.assertTrue(JsonUtil.isValidJson(responseBody), "Response is not valid JSON");
            SparkReportManager.logPass("Response is valid JSON");

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Test: Search authors by name
     */
    @Test(description = "Verify search authors API returns author results")
    public void testSearchAuthorsByName() {
        try {
            SparkReportManager.logInfo("Starting test: testSearchAuthorsByName");
            String authorName = "J.K. Rowling";

            SparkReportManager.logInfo("Calling search authors API with name: " + authorName);
            Response response = libraryAPI.searchAuthors(authorName);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code is 200");

            String responseBody = response.getBody().asString();
            SparkReportManager.logInfo("Verifying response contains docs field");
            Assert.assertTrue(responseBody.contains("docs"), "Response does not contain docs field");
            SparkReportManager.logPass("Response contains author results");

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Test: Response time verification
     */
    @Test(description = "Verify API response time is within acceptable limits")
    public void testResponseTimeWithinLimits() {
        try {
            SparkReportManager.logInfo("Starting test: testResponseTimeWithinLimits");
            String bookTitle = "Sherlock Holmes";

            SparkReportManager.logInfo("Calling search books API");
            Response response = libraryAPI.searchBooks(bookTitle);
            long responseTime = response.getTime();

            SparkReportManager.logInfo("Response time: " + responseTime + "ms");
            Assert.assertTrue(responseTime < 5000, "Response time exceeded 5 seconds");
            SparkReportManager.logPass("Response time is within acceptable limits: " + responseTime + "ms");

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Test: Search books by author
     */
    @Test(description = "Verify search books by author API works correctly")
    public void testSearchBooksByAuthor() {
        try {
            SparkReportManager.logInfo("Starting test: testSearchBooksByAuthor");
            String author = "George Orwell";

            SparkReportManager.logInfo("Calling search books by author API with author: " + author);
            Response response = libraryAPI.searchBooksByAuthor(author);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code is 200");

            String responseBody = response.getBody().asString();
            JSONObject jsonResponse = JsonUtil.parseJsonString(responseBody);

            SparkReportManager.logInfo("Verifying search results contain books");
            Assert.assertTrue(jsonResponse.has("docs"), "Response does not contain docs field");
            int numFound = jsonResponse.getInt("num_found");
            Assert.assertTrue(numFound > 0, "No books found for the author");
            SparkReportManager.logPass("Books found by author: " + numFound);

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Test: Invalid search query
     */
    @Test(description = "Verify API handles invalid search queries")
    public void testInvalidSearchQuery() {
        try {
            SparkReportManager.logInfo("Starting test: testInvalidSearchQuery");
            String invalidTitle = ""; // Empty title

            SparkReportManager.logInfo("Calling search books API with empty title");
            Response response = libraryAPI.searchBooks(invalidTitle);

            // Even with empty title, API returns 200
            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("API handles invalid query gracefully");

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }
}
