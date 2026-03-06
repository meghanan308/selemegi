package com.demoqa.stepdefinitions.interactions;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.interactions.DroppablePage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class DroppableSteps {

    private DroppablePage droppablePage;

    private DroppablePage getPage() {
        if (droppablePage == null) droppablePage = new DroppablePage(DriverManager.getDriver());
        return droppablePage;
    }

    @When("user drags the element to the drop target")
    public void userDragsTheElementToTheDropTarget() { getPage().dragAndDrop(); }

    @Then("drop target text should be {string}")
    public void dropTargetTextShouldBe(String expected) {
        Assertions.assertThat(getPage().getDropText())
                .as("Drop text mismatch").contains(expected);
    }

    @Then("element is successfully dropped")
    public void elementIsSuccessfullyDropped() {
        Assertions.assertThat(getPage().isDropped())
                .as("Element should be dropped").isTrue();
    }

    /** Excel-driven: drag and verify from Droppable sheet */
    @When("user performs droppable action from excel row {int}")
    public void userPerformsDroppableActionFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.droppableData().get(rowIndex);
        if ("drag".equals(data.getOrDefault("action", ""))) {
            getPage().dragAndDrop();
        }
    }

    @Then("droppable result should match excel row {int}")
    public void droppableResultShouldMatchExcelRow(int rowIndex) {
        String expected = ExcelDataProvider.droppableData().get(rowIndex)
                .getOrDefault("expectedText", "Dropped!");
        Assertions.assertThat(getPage().getDropText())
                .as("Drop text should match Excel row " + rowIndex).contains(expected);
    }
}
