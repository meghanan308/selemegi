@Widgets @Slider @Regression
Feature: Slider - Verify slider movement and value change

  Background:
    Given user navigates to "https://demoqa.com/slider"

  @TC034
  Scenario: Move slider to target value
    # Data sourced from TestData.xlsx > Slider sheet > Row 0 (targetValue=75)
    When user moves slider from excel row 0
    Then slider value should match excel row 0

  @TC035
  Scenario: Move slider to minimum value
    # Data sourced from TestData.xlsx > Slider sheet > Row 1 (targetValue=0)
    When user moves slider from excel row 1
    Then slider value should match excel row 1
