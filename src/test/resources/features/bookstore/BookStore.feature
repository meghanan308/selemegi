@BookStore @Regression
Feature: Book Store Application - Verify book search, login and profile

  Background:
    Given user navigates to "https://demoqa.com/books"

  @TC038
  Scenario: Verify books are displayed on home page
    # Book list loaded from API - verified from TestData.xlsx > BookStore sheet > Row 0
    Then book list should not be empty

  @TC039
  Scenario: Search for a specific book
    # Data sourced from TestData.xlsx > BookStore sheet > Row 1 (searchTerm=Git Pocket Guide)
    When user searches for book from excel row 1
    Then book from excel row 1 should be in results

  @TC040
  Scenario: Navigate to login page
    When user clicks login button
    Then user should be on login page

  @TC041
  Scenario: Login with valid credentials
    Given user navigates to "https://demoqa.com/login"
    # Credentials from TestData.xlsx > BookStore sheet > Row 2
    When user logs in using bookstore excel row 2
    Then user should be logged in

  @TC042
  Scenario: Navigate to book detail page
    When user searches for book from excel row 1
    And user clicks on book "Git Pocket Guide"
    Then book detail page should be displayed
