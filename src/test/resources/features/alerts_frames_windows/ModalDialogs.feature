@AlertsFramesWindows @ModalDialogs @Regression
Feature: Modal Dialogs - Verify small and large modal interactions

  Background:
    Given user navigates to "https://demoqa.com/modal-dialogs"

  @TC030
  Scenario: Open and close small modal
    # Data sourced from TestData.xlsx > ModalDialogs sheet > Row 0 (modalType=small)
    When user opens small modal
    Then small modal should be displayed with title "Small Modal"
    When user closes small modal
    Then small modal should not be visible

  @TC031
  Scenario: Open and close large modal
    # Data sourced from TestData.xlsx > ModalDialogs sheet > Row 1 (modalType=large)
    When user opens large modal
    Then large modal should be displayed with title "Large Modal"
    When user closes large modal
    Then large modal should not be visible
