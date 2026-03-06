package com.demoqa.stepdefinitions.alerts_frames_windows;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.alerts_frames_windows.BrowserWindowsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

public class BrowserWindowsSteps {

    private BrowserWindowsPage browserWindowsPage;

    private BrowserWindowsPage getPage() {
        if (browserWindowsPage == null) {
            browserWindowsPage = new BrowserWindowsPage(DriverManager.getDriver());
        }
        return browserWindowsPage;
    }

    @When("user clicks New Tab button")
    public void userClicksNewTabButton() {
        getPage().clickNewTab();
    }

    @When("user clicks New Window button")
    public void userClicksNewWindowButton() {
        getPage().clickNewWindow();
    }

    @When("user clicks New Window Message button")
    public void userClicksNewWindowMessageButton() {
        getPage().clickMessageWindow();
    }

    @Then("a new tab should open")
    public void aNewTabShouldOpen() {
        Assertions.assertThat(DriverManager.getDriver().getWindowHandles().size())
                .as("A new tab should have opened")
                .isGreaterThan(1);
    }

    @And("new tab heading should be {string}")
    public void newTabHeadingShouldBe(String expected) {
        Assertions.assertThat(getPage().getNewTabHeading())
                .as("New tab heading mismatch")
                .isEqualTo(expected);
    }

    @Then("total window count should be {string}")
    public void totalWindowCountShouldBe(String expected) {
        Assertions.assertThat(getPage().getWindowCount())
                .as("Window count mismatch")
                .isEqualTo(expected);
    }
}
