package com.demoqa.stepdefinitions.elements;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.elements.TextBoxPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class TextBoxSteps {

    private TextBoxPage textBoxPage;

    private TextBoxPage getPage() {
        if (textBoxPage == null) textBoxPage = new TextBoxPage(DriverManager.getDriver());
        return textBoxPage;
    }

    // ── Steps that accept inline values (used by feature file parameters) ────

    @When("user enters full name {string}")
    public void userEntersFullName(String name) {
        getPage().enterFullName(name);
    }

    @And("user enters email {string}")
    public void userEntersEmail(String email) {
        getPage().enterEmail(email);
    }

    @And("user enters current address {string}")
    public void userEntersCurrentAddress(String address) {
        getPage().enterCurrentAddress(address);
    }

    @And("user enters permanent address {string}")
    public void userEntersPermanentAddress(String address) {
        getPage().enterPermanentAddress(address);
    }

    @And("user clicks Submit button")
    public void userClicksSubmitButton() {
        getPage().clickSubmit();
    }

    @Then("output section should be displayed")
    public void outputSectionShouldBeDisplayed() {
        Assertions.assertThat(getPage().isOutputDisplayed())
                .as("Output section should be visible after submit")
                .isTrue();
    }

    @And("output name should be {string}")
    public void outputNameShouldBe(String expected) {
        Assertions.assertThat(getPage().getOutputName())
                .as("Output name mismatch").isEqualTo(expected);
    }

    @And("output email should be {string}")
    public void outputEmailShouldBe(String expected) {
        Assertions.assertThat(getPage().getOutputEmail())
                .as("Output email mismatch").isEqualTo(expected);
    }

    // ── Excel-driven step: submit form using row from TextBox sheet ──────────

    @When("user submits text box form from excel row {int}")
    public void userSubmitsTextBoxFormFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.textBoxData().get(rowIndex);
        getPage().enterFullName(data.getOrDefault("fullName", ""));
        String email = data.getOrDefault("email", "");
        if (!email.isEmpty()) getPage().enterEmail(email);
        String curr = data.getOrDefault("currentAddress", "");
        if (!curr.isEmpty()) getPage().enterCurrentAddress(curr);
        String perm = data.getOrDefault("permanentAddress", "");
        if (!perm.isEmpty()) getPage().enterPermanentAddress(perm);
        getPage().clickSubmit();
    }
}
