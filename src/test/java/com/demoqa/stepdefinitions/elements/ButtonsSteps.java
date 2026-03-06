package com.demoqa.stepdefinitions.elements;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.elements.ButtonsPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class ButtonsSteps {

    private ButtonsPage buttonsPage;

    private ButtonsPage getPage() {
        if (buttonsPage == null) buttonsPage = new ButtonsPage(DriverManager.getDriver());
        return buttonsPage;
    }

    @When("user performs double click on {string} button")
    public void userPerformsDoubleClickOnButton(String btnName) {
        getPage().performDoubleClick();
    }

    @When("user performs right click on {string} button")
    public void userPerformsRightClickOnButton(String btnName) {
        getPage().performRightClick();
    }

    @When("user performs single click on {string} button")
    public void userPerformsSingleClickOnButton(String btnName) {
        getPage().performDynamicClick();
    }

    @Then("message {string} should be displayed")
    public void messageShouldBeDisplayed(String expectedMsg) {
        String actualMsg;
        if (expectedMsg.contains("double click")) {
            actualMsg = getPage().getDoubleClickMessage();
        } else if (expectedMsg.contains("right click")) {
            actualMsg = getPage().getRightClickMessage();
        } else {
            actualMsg = getPage().getDynamicClickMessage();
        }
        Assertions.assertThat(actualMsg)
                .as("Click message mismatch").containsIgnoringCase(expectedMsg);
    }

    /** Excel-driven: perform click type from Buttons sheet */
    @When("user performs button click from excel row {int}")
    public void userPerformsButtonClickFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.buttonsData().get(rowIndex);
        String clickType = data.getOrDefault("clickType", "");
        switch (clickType) {
            case "double": getPage().performDoubleClick(); break;
            case "right":  getPage().performRightClick();  break;
            case "single": getPage().performDynamicClick(); break;
            default: throw new IllegalArgumentException("Unknown clickType: " + clickType);
        }
    }

    /** Excel-driven: verify message from Buttons sheet */
    @Then("button message should match excel row {int}")
    public void buttonMessageShouldMatchExcelRow(int rowIndex) {
        Map<String, String> data   = ExcelDataProvider.buttonsData().get(rowIndex);
        String clickType           = data.getOrDefault("clickType", "");
        String expectedMsg         = data.getOrDefault("expectedMessage", "");
        String actualMsg;
        switch (clickType) {
            case "double": actualMsg = getPage().getDoubleClickMessage();  break;
            case "right":  actualMsg = getPage().getRightClickMessage();   break;
            default:       actualMsg = getPage().getDynamicClickMessage(); break;
        }
        Assertions.assertThat(actualMsg)
                .as("Button message from Excel row " + rowIndex).containsIgnoringCase(expectedMsg);
    }
}
