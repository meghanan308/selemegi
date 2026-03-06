@Elements @WebTables @Regression
Feature: Web Tables - Verify CRUD operations on data grid

  Background:
    Given user navigates to "https://demoqa.com/webtables"

  @TC010
  Scenario: Add a new record to the web table
    # Data sourced from TestData.xlsx > WebTables sheet > Row 0 (action=add)
    When user adds web table record from excel row 0
    Then record with "tom@hardy.com" should be present in table

  @TC011
  Scenario: Search for existing record
    # Data sourced from TestData.xlsx > WebTables sheet > Row 1 (searchTerm=Cierra)
    When user searches web table from excel row 1
    Then table search results should contain "Cierra"

  @TC012
  Scenario: Delete a record from the table
    # Data sourced from TestData.xlsx > WebTables sheet > Row 3 (searchTerm=Alden)
    When user searches for "Alden"
    And user deletes the first record
    Then record with "Alden" should not be visible

  @TC013
  Scenario: Edit an existing record
    # Data sourced from TestData.xlsx > WebTables sheet > Row 3 (searchTerm=Cierra)
    When user searches web table from excel row 3
    And user edits the first record
    And user clears firstName and enters "UpdatedName"
    And user submits the form
    Then record with "UpdatedName" should be present in table
