@Widgets @DatePicker @Regression
Feature: Date Picker - Verify date and date-time selection

  Background:
    Given user navigates to "https://demoqa.com/date-picker"

  @TC032
  Scenario: Select a date using date picker
    When user selects date "12/25/2024"
    Then selected date should be "12/25/2024"

  @TC033
  Scenario: Select date and time
    When user selects date and time "January 1, 2025 12:00 AM"
    Then selected date-time should contain "January"
