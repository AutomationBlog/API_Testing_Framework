Feature: Library API - Search Books
  As a user
  I want to search for books using the Library API
  So that I can find books by title

  Scenario: Search for books with valid title
    Given User wants to search for a book with title "The Great Gatsby"
    When User calls the search book API with title "The Great Gatsby"
    Then User gets a successful response with status code 200
    And Response contains search results
    And Response is valid JSON

  Scenario: Search for books with limit parameter
    Given User wants to search for a book with title "Harry Potter"
    When User calls the search books API with title "Harry Potter" and limit 5
    Then User gets a successful response with status code 200
    And Response contains search results
    And Response time is less than 5000 milliseconds

  Scenario: Search for books by author
    Given User wants to search for books by author "George Orwell"
    When User calls the search books API with title "1984" and limit 10
    Then User gets a successful response with status code 200
    And Response body contains "docs" field
