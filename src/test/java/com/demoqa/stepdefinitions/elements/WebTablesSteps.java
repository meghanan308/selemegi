package com.demoqa.stepdefinitions.elements;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.elements.WebTablesPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.util.Map;

public class WebTablesSteps {

    private WebTablesPage webTablesPage;

    private WebTablesPage getPage() {
        if (webTablesPage == null) webTablesPage = new WebTablesPage(DriverManager.getDriver());
        return webTablesPage;
    }

    @When("user clicks Add button")
    public void userClicksAddButton() { getPage().clickAdd(); }

    /** Inline DataTable step — still supported for backward compatibility */
    @And("user fills registration form with:")
    public void userFillsRegistrationFormWith(DataTable dataTable) {
        Map<String, String> row = dataTable.asMaps().get(0);
        getPage().fillRegistrationForm(
                row.get("firstName"), row.get("lastName"), row.get("email"),
                row.get("age"), row.get("salary"), row.get("department"));
    }

    /** Excel-driven: add a new record using data from WebTables sheet */
    @When("user adds web table record from excel row {int}")
    public void userAddsWebTableRecordFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.webTablesData().get(rowIndex);
        getPage().clickAdd();
        getPage().fillRegistrationForm(
                data.get("firstName"), data.get("lastName"), data.get("email"),
                data.get("age"), data.get("salary"), data.get("department"));
        getPage().submitForm();
    }

    @And("user submits the form")
    public void userSubmitsTheForm() { getPage().submitForm(); }

    @When("user searches for {string}")
    public void userSearchesFor(String term) { getPage().search(term); }

    /** Excel-driven: search using searchTerm from WebTables sheet */
    @When("user searches web table from excel row {int}")
    public void userSearchesWebTableFromExcelRow(int rowIndex) {
        String term = ExcelDataProvider.webTablesData().get(rowIndex).get("searchTerm");
        getPage().search(term);
    }

    @And("user deletes the first record")
    public void userDeletesTheFirstRecord() { getPage().deleteFirstRecord(); }

    @And("user edits the first record")
    public void userEditsTheFirstRecord() { getPage().editFirstRecord(); }

    @And("user clears firstName and enters {string}")
    public void userClearsFirstNameAndEnters(String name) {
        var el = DriverManager.getDriver().findElement(By.id("firstName"));
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(Keys.DELETE);
        el.sendKeys(name);
    }

    @Then("record with {string} should be present in table")
    public void recordWithShouldBePresentInTable(String searchTerm) {
        Assertions.assertThat(getPage().isRecordPresent(searchTerm))
                .as("Record with [" + searchTerm + "] should be present").isTrue();
    }

    @Then("table search results should contain {string}")
    public void tableSearchResultsShouldContain(String term) {
        Assertions.assertThat(getPage().isRecordPresent(term))
                .as("Table search results should contain: " + term).isTrue();
    }

    @Then("record with {string} should not be visible")
    public void recordWithShouldNotBeVisible(String term) {
        Assertions.assertThat(getPage().isRecordPresent(term))
                .as("Record [" + term + "] should NOT be in table after deletion").isFalse();
    }
}
