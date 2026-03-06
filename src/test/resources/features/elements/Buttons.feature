@Elements @Buttons @Regression @Smoke
Feature: Buttons - Verify single, double and right click actions

  Background:
    Given user navigates to "https://demoqa.com/buttons"

  @TC014
  Scenario: Perform double click action
    # Data sourced from TestData.xlsx > Buttons sheet > Row 0 (clickType=double)
    When user performs button click from excel row 0
    Then button message should match excel row 0

  @TC015
  Scenario: Perform right click action
    # Data sourced from TestData.xlsx > Buttons sheet > Row 1 (clickType=right)
    When user performs button click from excel row 1
    Then button message should match excel row 1

  @TC016
  Scenario: Perform dynamic click action
    # Data sourced from TestData.xlsx > Buttons sheet > Row 2 (clickType=single)
    When user performs button click from excel row 2
    Then button message should match excel row 2
