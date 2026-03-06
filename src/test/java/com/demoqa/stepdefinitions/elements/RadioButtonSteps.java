package com.demoqa.stepdefinitions.elements;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.elements.RadioButtonPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

public class RadioButtonSteps {

    private RadioButtonPage radioButtonPage;

    private RadioButtonPage getPage() {
        if (radioButtonPage == null) {
            radioButtonPage = new RadioButtonPage(DriverManager.getDriver());
        }
        return radioButtonPage;
    }

    @When("user selects {string} radio button")
    public void userSelectsRadioButton(String label) {
        getPage().selectRadioByLabel(label);
    }

    @Then("selected radio text should be {string}")
    public void selectedRadioTextShouldBe(String expected) {
        Assertions.assertThat(getPage().getSelectedValue())
                .as("Selected radio button text mismatch")
                .isEqualTo(expected);
    }

    @Then("{string} radio button should be disabled")
    public void radioButtonShouldBeDisabled(String label) {
        if (label.equalsIgnoreCase("No")) {
            Assertions.assertThat(getPage().isNoRadioDisabled())
                    .as("No radio button should be disabled")
                    .isTrue();
        }
    }
}
