package com.api.automation.tests;

import com.api.automation.api.LibraryAPI;
import com.api.automation.reports.SparkReportManager;
import com.api.automation.utils.ExcelUtil;
import com.api.automation.utils.LoggerUtil;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * Data-Driven TestNG tests for Library API
 * Tests are parameterized using Excel test data
 */
public class LibraryAPIDataDrivenTest {

    private LibraryAPI libraryAPI;
    private String bookTitle;
    private String author;
    private int expectedMinBooks;

    @BeforeClass
    public void setup() {
        SparkReportManager.initializeReport();
        libraryAPI = new LibraryAPI();
        LoggerUtil.info("Data-Driven Test Setup completed");
    }

    @BeforeMethod
    public void beforeMethod(java.lang.reflect.Method method) {
        LoggerUtil.info("Starting data-driven test: " + method.getName());
    }

    @AfterMethod
    public void afterMethod() {
        LoggerUtil.info("Data-driven test completed");
    }

    @AfterClass
    public void tearDown() {
        SparkReportManager.flushReport();
        LoggerUtil.info("Report generated at: " + SparkReportManager.getReportPath());
    }

    /**
     * Data provider for book search tests using Excel data
     */
    @DataProvider(name = "bookSearchData")
    public Object[][] getBookSearchData() {
        List<Map<String, String>> testData = ExcelUtil.readExcelFile(
                "src/test/resources/testdata/books-test-data.xlsx", "Sheet1");

        Object[][] data = new Object[testData.size()][];
        for (int i = 0; i < testData.size(); i++) {
            Map<String, String> row = testData.get(i);
            data[i] = new Object[]{
                    row.get("BookTitle"),
                    row.get("Author"),
                    row.get("ISBN"),
                    row.get("PublicationYear"),
                    row.get("Pages")
            };
        }
        return data;
    }

    /**
     * Data-Driven Test: Search books using Excel data
     */
    @Test(dataProvider = "bookSearchData", description = "Parameterized test to search books from Excel data")
    public void testSearchBooksWithExcelData(String title, String author, String isbn, String year, String pages) {
        try {
            String testName = String.format("Search Books - Title: %s, Author: %s", title, author);
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Test Data - Title: " + title + ", Author: " + author + 
                                     ", ISBN: " + isbn + ", Year: " + year + ", Pages: " + pages);

            Response response = libraryAPI.searchBooks(title);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Status code verified: 200");

            String responseBody = response.getBody().asString();
            Assert.assertTrue(responseBody.contains("docs"), "Response does not contain search results");
            SparkReportManager.logPass("Search results found for book: " + title);

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Data provider for author search tests
     */
    @DataProvider(name = "authorSearchData")
    public Object[][] getAuthorSearchData() {
        return new Object[][]{
                {"J.K. Rowling", "Harry Potter series author"},
                {"George Orwell", "1984 author"},
                {"Harper Lee", "To Kill a Mockingbird author"},
                {"F. Scott Fitzgerald", "The Great Gatsby author"}
        };
    }

    /**
     * Data-Driven Test: Search authors
     */
    @Test(dataProvider = "authorSearchData", description = "Parameterized test to search authors")
    public void testSearchAuthorsWithDataProvider(String authorName, String description) {
        try {
            String testName = String.format("Search Author - %s (%s)", authorName, description);
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Searching for author: " + authorName + " - " + description);

            Response response = libraryAPI.searchAuthors(authorName);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Author search successful for: " + authorName);

            String responseBody = response.getBody().asString();
            Assert.assertTrue(responseBody.contains("docs"), "Response does not contain author results");
            SparkReportManager.logPass("Author results found: " + authorName);

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }

    /**
     * Data provider for ISBN lookup tests
     */
    @DataProvider(name = "isbnData")
    public Object[][] getISBNData() {
        return new Object[][]{
                {"9780451524935", "The Great Gatsby"},
                {"9780451524934", "1984"},
                {"9780439708180", "Harry Potter"},
                {"9780141040355", "Pride and Prejudice"}
        };
    }

    /**
     * Data-Driven Test: Get book by ISBN
     */
    @Test(dataProvider = "isbnData", description = "Parameterized test to get books by ISBN")
    public void testGetBookByISBNWithDataProvider(String isbn, String expectedTitle) {
        try {
            String testName = String.format("Get Book by ISBN: %s (%s)", isbn, expectedTitle);
            SparkReportManager.createTest(testName);
            SparkReportManager.logInfo("Getting book details for ISBN: " + isbn);

            Response response = libraryAPI.getBookByISBN(isbn);

            Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
            SparkReportManager.logPass("Book retrieved for ISBN: " + isbn);

            String responseBody = response.getBody().asString();
            Assert.assertFalse(responseBody.isEmpty(), "Response body is empty");
            SparkReportManager.logPass("Response contains book details for: " + expectedTitle);

        } catch (AssertionError e) {
            SparkReportManager.logFail("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            SparkReportManager.logFail("Test failed with exception", e);
            throw e;
        }
    }
}
