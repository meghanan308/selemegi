package com.demoqa.stepdefinitions.elements;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.elements.CheckBoxPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class CheckBoxSteps {

    private CheckBoxPage checkBoxPage;

    private CheckBoxPage getPage() {
        if (checkBoxPage == null) checkBoxPage = new CheckBoxPage(DriverManager.getDriver());
        return checkBoxPage;
    }

    @When("user clicks expand all button")
    public void userClicksExpandAllButton() { getPage().expandAll(); }

    @When("user clicks collapse all button")
    public void userClicksCollapseAllButton() { getPage().collapseAll(); }

    @And("user selects Home checkbox")
    public void userSelectsHomeCheckbox() { getPage().checkHomeCheckBox(); }

    @And("user selects checkbox with label {string}")
    public void userSelectsCheckboxWithLabel(String label) { getPage().checkByLabel(label); }

    @Then("result should display selected items")
    public void resultShouldDisplaySelectedItems() {
        Assertions.assertThat(getPage().isResultDisplayed())
                .as("Result section should be displayed after selecting checkbox").isTrue();
    }

    @Then("tree nodes should be collapsed")
    public void treeNodesShouldBeCollapsed() {
        Assertions.assertThat(getPage().areTreeNodesCollapsed())
                .as("All tree nodes should be collapsed").isTrue();
    }

    /** Excel-driven: perform checkbox action from CheckBox sheet */
    @When("user performs checkbox action from excel row {int}")
    public void userPerformsCheckboxActionFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.checkBoxData().get(rowIndex);
        String action = data.getOrDefault("action", "");
        String label  = data.getOrDefault("label", "");
        switch (action) {
            case "expandAndSelectHome":
                getPage().expandAll();
                getPage().checkHomeCheckBox();
                break;
            case "expandAndCollapse":
                getPage().expandAll();
                getPage().collapseAll();
                break;
            case "selectByLabel":
                getPage().expandAll();
                getPage().checkByLabel(label);
                break;
            default:
                throw new IllegalArgumentException("Unknown checkbox action: " + action);
        }
    }
}
