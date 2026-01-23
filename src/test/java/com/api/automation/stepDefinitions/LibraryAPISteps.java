package com.api.automation.stepDefinitions;

import com.api.automation.api.LibraryAPI;
import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.JsonUtil;
import com.api.automation.utils.LoggerUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;

/**
 * Cucumber step definitions for Library API tests
 * 
 * Note: Setup and teardown are handled by Hooks.java
 * This class focuses solely on step implementations
 * Supports all 4 test scenarios:
 * 1. JUnit with JUnit hooks
 * 2. TestNG with TestNG hooks
 * 3. JUnit with Cucumber hooks
 * 4. TestNG with Cucumber hooks
 */
public class LibraryAPISteps {

    private LibraryAPI libraryAPI = new LibraryAPI();
    private Response response;
    private JSONObject responseBody;

    @Given("User wants to search for a book with title {string}")
    public void userSearchesForBook(String bookTitle) {
        SparkReportManager.logInfo("Searching for book with title: " + bookTitle);
        LoggerUtil.info("Searching for book: " + bookTitle);
    }

    @Given("User wants to search for books by author {string}")
    public void userSearchesForBooksByAuthor(String author) {
        SparkReportManager.logInfo("Searching for book with author: " + author);
        LoggerUtil.info("Searching for book: " + author);
    }

    @Given("User wants to get book details for ISBN {string}")
    public void userWantsToGetBookDetails(String isbn) {
        SparkReportManager.logInfo("Getting book details for ISBN: " + isbn);
        LoggerUtil.info("Getting book details for ISBN: " + isbn);
    }

    @Given("User wants to search for authors with name {string}")
    public void userWantsToSearchForAuthors(String authorName) {
        SparkReportManager.logInfo("Searching for authors with name: " + authorName);
        LoggerUtil.info("Searching for authors: " + authorName);
    }

    @When("User calls the search book API with title {string}")
    public void userCallsSearchBookAPI(String bookTitle) {
        try {
            response = libraryAPI.searchBooks(bookTitle);
            SparkReportManager.logInfo("API call made - Status Code: " + response.getStatusCode());
            LoggerUtil.info("Search Books API called with title: " + bookTitle);
        } catch (Exception e) {
            SparkReportManager.logFail("Failed to call search books API", e);
            throw new RuntimeException("Failed to call API: " + e.getMessage(), e);
        }
    }

    @Then("User gets a successful response with status code {int}")
    public void userGetsSuccessfulResponse(int expectedStatusCode) {
        try {
            int actualStatusCode = response.getStatusCode();
            Assert.assertEquals(actualStatusCode, expectedStatusCode,
                    "Status code mismatch. Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
            SparkReportManager.logPass("Status code verified: " + actualStatusCode);
            LoggerUtil.info("Status code verified successfully");
        } catch (AssertionError e) {
            SparkReportManager.logFail("Status code verification failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("Response contains search results")
    public void responseContainsSearchResults() {
        try {
            String responseBodyStr = response.getBody().asString();
            Assert.assertTrue(responseBodyStr.contains("\"docs\""), "Response does not contain search results");
            responseBody = JsonUtil.parseJsonString(responseBodyStr);
            SparkReportManager.logPass("Response contains search results");
            LoggerUtil.info("Search results found in response");
        } catch (AssertionError e) {
            SparkReportManager.logFail("Response validation failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("Response body contains {string} field")
    public void responseBodyContainsField(String fieldName) {
        try {
            String responseBodyStr = response.getBody().asString();
            Assert.assertTrue(responseBodyStr.contains(fieldName),
                    "Response does not contain field: " + fieldName);
            SparkReportManager.logPass("Field '" + fieldName + "' found in response");
            LoggerUtil.info("Field validation successful: " + fieldName);
        } catch (AssertionError e) {
            SparkReportManager.logFail("Field validation failed: " + e.getMessage());
            throw e;
        }
    }

    @When("User calls the search books API with title {string} and limit {int}")
    public void userCallsSearchBooksAPIWithLimit(String bookTitle, int limit) {
        try {
            response = libraryAPI.searchBooksWithLimit(bookTitle, limit);
            SparkReportManager.logInfo("API call made with limit - Status Code: " + response.getStatusCode());
            LoggerUtil.info("Search Books API called with title: " + bookTitle + ", limit: " + limit);
        } catch (Exception e) {
            SparkReportManager.logFail("Failed to call search books API", e);
            throw new RuntimeException("Failed to call API: " + e.getMessage(), e);
        }
    }

    @When("User calls the get book by ISBN API with ISBN {string}")
    public void userCallsGetBookByISBN(String isbn) {
        try {
            response = libraryAPI.getBookByISBN(isbn);
            SparkReportManager.logInfo("Get Book by ISBN API call made - Status Code: " + response.getStatusCode());
            LoggerUtil.info("Get Book by ISBN API called with ISBN: " + isbn);
        } catch (Exception e) {
            SparkReportManager.logFail("Failed to call get book by ISBN API", e);
            throw new RuntimeException("Failed to call API: " + e.getMessage(), e);
        }
    }

    @When("User calls the search authors API with author name {string}")
    public void userCallsSearchAuthorsAPI(String authorName) {
        try {
            response = libraryAPI.searchAuthors(authorName);
            SparkReportManager.logInfo("Search Authors API call made - Status Code: " + response.getStatusCode());
            LoggerUtil.info("Search Authors API called with name: " + authorName);
        } catch (Exception e) {
            SparkReportManager.logFail("Failed to call search authors API", e);
            throw new RuntimeException("Failed to call API: " + e.getMessage(), e);
        }
    }

    @Then("Response is valid JSON")
    public void responseIsValidJSON() {
        try {
            String responseBodyStr = response.getBody().asString();
            boolean isValidJson = JsonUtil.isValidJson(responseBodyStr);
            Assert.assertTrue(isValidJson, "Response is not valid JSON");
            SparkReportManager.logPass("Response is valid JSON");
            LoggerUtil.info("JSON validation successful");
        } catch (AssertionError e) {
            SparkReportManager.logFail("JSON validation failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("Response time is less than {int} milliseconds")
    public void responseTimeIsLessThan(int maxTime) {
        try {
            long responseTime = response.getTime();
            Assert.assertTrue(responseTime < maxTime,
                    "Response time exceeded. Expected less than " + maxTime + "ms, Actual: " + responseTime + "ms");
            SparkReportManager.logPass("Response time is within limits: " + responseTime + "ms");
            LoggerUtil.info("Response time verification successful");
        } catch (AssertionError e) {
            SparkReportManager.logFail("Response time verification failed: " + e.getMessage());
            throw e;
        }
    }
}
