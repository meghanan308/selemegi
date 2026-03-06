@Elements @CheckBox @Regression
Feature: CheckBox - Verify tree node checkbox interactions

  Background:
    Given user navigates to "https://demoqa.com/checkbox"

  @TC004
  Scenario: Expand all checkboxes and select home
    # Data sourced from TestData.xlsx > CheckBox sheet > Row 0 (action=expandAndSelectHome)
    When user performs checkbox action from excel row 0
    Then result should display selected items

  @TC005
  Scenario: Collapse all nodes after expanding
    # Data sourced from TestData.xlsx > CheckBox sheet > Row 1 (action=expandAndCollapse)
    When user performs checkbox action from excel row 1
    Then tree nodes should be collapsed

  @TC006
  Scenario: Select individual checkbox by label
    # Data sourced from TestData.xlsx > CheckBox sheet > Row 2 (action=selectByLabel, label=Desktop)
    When user performs checkbox action from excel row 2
    Then result should display selected items
