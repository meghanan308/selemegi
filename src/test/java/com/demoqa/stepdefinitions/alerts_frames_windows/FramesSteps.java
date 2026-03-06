package com.demoqa.stepdefinitions.alerts_frames_windows;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.alerts_frames_windows.FramesPage;
import io.cucumber.java.en.Then;
import org.assertj.core.api.Assertions;

public class FramesSteps {

    private FramesPage framesPage;

    private FramesPage getPage() {
        if (framesPage == null) {
            framesPage = new FramesPage(DriverManager.getDriver());
        }
        return framesPage;
    }

    @Then("text in Frame 1 should be {string}")
    public void textInFrame1ShouldBe(String expected) {
        Assertions.assertThat(getPage().getFrame1Text())
                .as("Frame 1 text mismatch")
                .isEqualTo(expected);
    }

    @Then("text in Frame 2 should be {string}")
    public void textInFrame2ShouldBe(String expected) {
        Assertions.assertThat(getPage().getFrame2Text())
                .as("Frame 2 text mismatch")
                .isEqualTo(expected);
    }
}
