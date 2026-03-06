@Forms @PracticeForm @Regression @Smoke
Feature: Practice Form - Verify student registration form

  Background:
    Given user navigates to "https://demoqa.com/automation-practice-form"

  @TC017
  Scenario: Submit practice form with all mandatory fields
    # Data sourced from TestData.xlsx > PracticeForm sheet > Row 0 (testCase=mandatoryOnly)
    When user submits practice form from excel row 0
    Then success modal should be displayed
    And modal title should be "Thanks for submitting the form"

  @TC018
  Scenario: Submit practice form with all fields
    # Data sourced from TestData.xlsx > PracticeForm sheet > Row 1 (testCase=allFields)
    When user submits practice form from excel row 1
    Then success modal should be displayed
    And submitted "Student Name" should be "Alice Brown"
    And submitted "Student Email" should be "alice.brown@test.com"

  @TC019
  Scenario: Close the success modal after submission
    # Data sourced from TestData.xlsx > PracticeForm sheet > Row 2 (testCase=closeModal)
    When user submits practice form from excel row 2
    Then success modal should be displayed
    When user closes the modal
    Then modal should not be visible
