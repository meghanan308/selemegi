@Elements @RadioButton @Regression @Smoke
Feature: Radio Button - Verify radio button selection behaviour

  Background:
    Given user navigates to "https://demoqa.com/radio-button"

  @TC007
  Scenario: Select Yes radio button
    When user selects "Yes" radio button
    Then selected radio text should be "Yes"

  @TC008
  Scenario: Select Impressive radio button
    When user selects "Impressive" radio button
    Then selected radio text should be "Impressive"

  @TC009
  Scenario: No radio button should be disabled
    Then "No" radio button should be disabled
