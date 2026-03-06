@Interactions @Droppable @Regression
Feature: Droppable - Verify drag and drop behaviour

  Background:
    Given user navigates to "https://demoqa.com/droppable"

  @TC036
  Scenario: Drag element and drop onto target
    # Data sourced from TestData.xlsx > Droppable sheet > Row 0 (action=drag, expectedText=Dropped!)
    When user performs droppable action from excel row 0
    Then droppable result should match excel row 0

  @TC037
  Scenario: Verify drop target text changes after drop
    # Data sourced from TestData.xlsx > Droppable sheet > Row 1
    When user performs droppable action from excel row 1
    Then element is successfully dropped
