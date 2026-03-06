package com.demoqa.stepdefinitions.widgets;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.widgets.DatePickerPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

public class DatePickerSteps {

    private DatePickerPage datePickerPage;

    private DatePickerPage getPage() {
        if (datePickerPage == null) {
            datePickerPage = new DatePickerPage(DriverManager.getDriver());
        }
        return datePickerPage;
    }

    @When("user selects date {string}")
    public void userSelectsDate(String date) {
        getPage().selectDate(date);
    }

    @When("user selects date and time {string}")
    public void userSelectsDateAndTime(String dateTime) {
        getPage().selectDateTime(dateTime);
    }

    @Then("selected date should be {string}")
    public void selectedDateShouldBe(String expected) {
        Assertions.assertThat(getPage().getSelectedDate())
                .as("Selected date mismatch").isEqualTo(expected);
    }

    @Then("selected date-time should contain {string}")
    public void selectedDateTimeShouldContain(String expected) {
        Assertions.assertThat(getPage().getSelectedDateTime())
                .as("DateTime should contain: " + expected).contains(expected);
    }
}
