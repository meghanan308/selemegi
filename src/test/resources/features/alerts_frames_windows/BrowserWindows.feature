@AlertsFramesWindows @BrowserWindows @Regression
Feature: Browser Windows - Verify new tab and window handling

  Background:
    Given user navigates to "https://demoqa.com/browser-windows"

  @TC025
  Scenario: Open new tab and verify content
    When user clicks New Tab button
    Then a new tab should open
    And new tab heading should be "This is a sample page"

  @TC026
  Scenario: Open new browser window
    When user clicks New Window button
    Then total window count should be "2"

  @TC027
  Scenario: Open new window message
    When user clicks New Window Message button
    Then total window count should be "2"
