package com.demoqa.stepdefinitions.forms;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.forms.PracticeFormPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class PracticeFormSteps {

    private PracticeFormPage practiceFormPage;

    private PracticeFormPage getPage() {
        if (practiceFormPage == null)
            practiceFormPage = new PracticeFormPage(DriverManager.getDriver());
        return practiceFormPage;
    }

    @When("user enters student first name {string}")
    public void userEntersStudentFirstName(String firstName) { getPage().enterFirstName(firstName); }

    @And("user enters student last name {string}")
    public void userEntersStudentLastName(String lastName) { getPage().enterLastName(lastName); }

    @And("user enters student email {string}")
    public void userEntersStudentEmail(String email) { getPage().enterEmail(email); }

    @And("user selects gender {string}")
    public void userSelectsGender(String gender) { getPage().selectGender(gender); }

    @And("user enters mobile number {string}")
    public void userEntersMobileNumber(String mobile) { getPage().enterMobile(mobile); }

    @And("user selects hobby {string}")
    public void userSelectsHobby(String hobby) { getPage().selectHobby(hobby); }

    @And("user enters student current address {string}")
    public void userEntersStudentCurrentAddress(String address) { getPage().enterAddress(address); }

    @And("user clicks form submit")
    public void userClicksFormSubmit() { getPage().clickSubmit(); }

    @Then("success modal should be displayed")
    public void successModalShouldBeDisplayed() {
        Assertions.assertThat(getPage().isModalDisplayed())
                .as("Success modal should appear after form submission").isTrue();
    }

    @And("modal title should be {string}")
    public void modalTitleShouldBe(String expectedTitle) {
        Assertions.assertThat(getPage().getModalTitle())
                .as("Modal title mismatch").isEqualTo(expectedTitle);
    }

    @And("submitted {string} should be {string}")
    public void submittedFieldShouldBe(String field, String expectedValue) {
        Assertions.assertThat(getPage().getSubmittedValue(field))
                .as("Submitted value for [" + field + "] mismatch").isEqualTo(expectedValue);
    }

    @When("user closes the modal")
    public void userClosesTheModal() { getPage().closeModal(); }

    @Then("modal should not be visible")
    public void modalShouldNotBeVisible() {
        Assertions.assertThat(getPage().isModalDisplayed())
                .as("Modal should not be visible after closing").isFalse();
    }

    /**
     * Excel-driven: fill and submit the practice form using a row from PracticeForm sheet.
     * Row columns: firstName, lastName, email, gender, mobile, hobbies (comma-sep), currentAddress
     */
    @When("user submits practice form from excel row {int}")
    public void userSubmitsPracticeFormFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.practiceFormData().get(rowIndex);
        getPage().enterFirstName(data.getOrDefault("firstName", ""));
        getPage().enterLastName(data.getOrDefault("lastName", ""));
        String email = data.getOrDefault("email", "");
        if (!email.isEmpty()) getPage().enterEmail(email);
        getPage().selectGender(data.getOrDefault("gender", "Male"));
        getPage().enterMobile(data.getOrDefault("mobile", ""));
        String hobbies = data.getOrDefault("hobbies", "");
        if (!hobbies.isEmpty()) {
            for (String hobby : hobbies.split(",")) {
                getPage().selectHobby(hobby.trim());
            }
        }
        String address = data.getOrDefault("currentAddress", "");
        if (!address.isEmpty()) getPage().enterAddress(address);
        getPage().clickSubmit();
    }

    /** Excel-driven: verify submitted field value using PracticeForm sheet */
    @Then("submitted field {string} should match excel row {int} column {string}")
    public void submittedFieldShouldMatchExcelRowColumn(String field, int rowIndex, String column) {
        String expected = ExcelDataProvider.practiceFormData().get(rowIndex).getOrDefault(column, "");
        Assertions.assertThat(getPage().getSubmittedValue(field))
                .as("Submitted " + field + " mismatch").isEqualTo(expected);
    }
}
