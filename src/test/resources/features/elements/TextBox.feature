@Elements @TextBox @Regression @Smoke
Feature: Text Box - Verify form submission and output display

  Background:
    Given user navigates to "https://demoqa.com/text-box"

  @TC001
  Scenario: Successfully submit text box form with all fields
    # Data sourced from TestData.xlsx > TextBox sheet > Row 0
    When user submits text box form from excel row 0
    Then output section should be displayed
    And output name should be "Name:John Doe"
    And output email should be "Email:john.doe@test.com"

  @TC002
  Scenario: Submit text box form with only mandatory fields
    # Data sourced from TestData.xlsx > TextBox sheet > Row 1
    When user submits text box form from excel row 1
    Then output section should be displayed
    And output name should be "Name:Jane Smith"

  @TC003
  Scenario Outline: Submit form with multiple test data sets
    # Data sourced from TestData.xlsx > TextBox sheet > Rows 2,3,4
    When user submits text box form from excel row <rowIndex>
    Then output section should be displayed

    Examples:
      | rowIndex |
      | 2        |
      | 3        |
      | 4        |
