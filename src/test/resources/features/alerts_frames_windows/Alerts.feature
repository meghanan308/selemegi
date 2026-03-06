@AlertsFramesWindows @Alerts @Regression @Smoke
Feature: Alerts - Verify alert, confirm and prompt dialogs

  Background:
    Given user navigates to "https://demoqa.com/alerts"

  @TC020
  Scenario: Click to see a simple alert
    When user clicks "Click me" alert button
    Then alert should be displayed with text "You clicked a button"
    And user accepts the alert

  @TC021
  Scenario: Click to see timer alert
    When user clicks timer alert button
    Then alert should appear after 5 seconds
    And user accepts the alert

  @TC022
  Scenario: Accept confirm box
    When user clicks confirm button
    And user accepts the confirm box
    Then confirm result should be "You selected Ok"

  @TC023
  Scenario: Dismiss confirm box
    When user clicks confirm button
    And user dismisses the confirm box
    Then confirm result should be "You selected Cancel"

  @TC024
  Scenario: Enter text in prompt box
    When user clicks prompt button
    And user types "Automation" in the prompt
    Then prompt result should contain "Automation"
