Feature: Library API - Get Book Details
  As a user
  I want to retrieve book details using different API endpoints
  So that I can get comprehensive information about books

  Scenario: Get book details by ISBN
    When User calls the get book by ISBN API with ISBN "9780451524935"
    Then User gets a successful response with status code 200
    And Response is valid JSON

  Scenario: Search for authors
    When User calls the search authors API with author name "J.K. Rowling"
    Then User gets a successful response with status code 200
    And Response body contains "docs" field
    And Response is valid JSON

  Scenario: Verify response time is acceptable
    When User calls the search book API with title "Sherlock Holmes"
    Then User gets a successful response with status code 200
    And Response time is less than 5000 milliseconds
