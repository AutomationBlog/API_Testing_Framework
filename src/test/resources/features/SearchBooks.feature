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

  Scenario: Get book details by ISBN
    Given User wants to get book details for ISBN "9780451524935"
    When User calls the get book by ISBN API with ISBN "9780451524935"
    Then User gets a successful response with status code 200
    And Response is valid JSON

  Scenario: Search for authors
    Given User wants to search for authors with name "J.K. Rowling"
    When User calls the search authors API with author name "J.K. Rowling"
    Then User gets a successful response with status code 200
    And Response is valid JSON

  Scenario: Search for classic literature
    Given User wants to search for a book with title "Moby Dick"
    When User calls the search book API with title "Moby Dick"
    Then User gets a successful response with status code 200
    And Response contains search results
    And Response body contains "docs" field
