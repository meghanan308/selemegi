package com.demoqa.stepdefinitions.alerts_frames_windows;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.alerts_frames_windows.AlertsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

public class AlertsSteps {

    private AlertsPage alertsPage;

    private AlertsPage getPage() {
        if (alertsPage == null) {
            alertsPage = new AlertsPage(DriverManager.getDriver());
        }
        return alertsPage;
    }

    @When("user clicks {string} alert button")
    public void userClicksAlertButton(String buttonName) {
        getPage().clickAlertButton();
    }

    @When("user clicks timer alert button")
    public void userClicksTimerAlertButton() {
        getPage().clickTimerAlertButton();
    }

    @When("user clicks confirm button")
    public void userClicksConfirmButton() {
        getPage().clickConfirmButton();
    }

    @When("user clicks prompt button")
    public void userClicksPromptButton() {
        getPage().clickPromptButton();
    }

    @Then("alert should be displayed with text {string}")
    public void alertShouldBeDisplayedWithText(String expectedText) {
        Assertions.assertThat(getPage().getAlertText())
                .as("Alert text mismatch")
                .contains(expectedText);
    }

    @Then("alert should appear after 5 seconds")
    public void alertShouldAppearAfterFiveSeconds() {
        String text = getPage().getAlertText();
        Assertions.assertThat(text).isNotEmpty();
    }

    @And("user accepts the alert")
    public void userAcceptsTheAlert() {
        getPage().acceptAlert();
    }

    @And("user accepts the confirm box")
    public void userAcceptsTheConfirmBox() {
        getPage().acceptAlert();
    }

    @And("user dismisses the confirm box")
    public void userDismissesTheConfirmBox() {
        getPage().dismissAlert();
    }

    @And("user types {string} in the prompt")
    public void userTypesInThePrompt(String text) {
        getPage().typeInPrompt(text);
    }

    @Then("confirm result should be {string}")
    public void confirmResultShouldBe(String expected) {
        Assertions.assertThat(getPage().getConfirmResult())
                .as("Confirm result mismatch")
                .isEqualTo(expected);
    }

    @Then("prompt result should contain {string}")
    public void promptResultShouldContain(String expected) {
        Assertions.assertThat(getPage().getPromptResult())
                .as("Prompt result should contain: " + expected)
                .contains(expected);
    }
}
