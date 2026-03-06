@AlertsFramesWindows @Frames @Regression
Feature: Frames - Verify iframe interaction

  Background:
    Given user navigates to "https://demoqa.com/frames"

  @TC028
  Scenario: Read text from Frame 1
    Then text in Frame 1 should be "This is a sample page"

  @TC029
  Scenario: Read text from Frame 2
    Then text in Frame 2 should be "This is a sample page"
