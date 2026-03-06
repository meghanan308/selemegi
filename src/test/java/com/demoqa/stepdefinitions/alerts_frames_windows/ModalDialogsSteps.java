package com.demoqa.stepdefinitions.alerts_frames_windows;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.alerts_frames_windows.ModalDialogsPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class ModalDialogsSteps {

    private ModalDialogsPage modalDialogsPage;

    private ModalDialogsPage getPage() {
        if (modalDialogsPage == null)
            modalDialogsPage = new ModalDialogsPage(DriverManager.getDriver());
        return modalDialogsPage;
    }

    @When("user opens small modal")
    public void userOpensSmallModal() { getPage().openSmallModal(); }

    @When("user opens large modal")
    public void userOpensLargeModal() { getPage().openLargeModal(); }

    @When("user closes small modal")
    public void userClosesSmallModal() { getPage().closeSmallModal(); }

    @When("user closes large modal")
    public void userClosesLargeModal() { getPage().closeLargeModal(); }

    @Then("small modal should be displayed with title {string}")
    public void smallModalShouldBeDisplayedWithTitle(String expected) {
        Assertions.assertThat(getPage().isSmallModalDisplayed()).isTrue();
        Assertions.assertThat(getPage().getSmallModalTitle()).isEqualTo(expected);
    }

    @Then("large modal should be displayed with title {string}")
    public void largeModalShouldBeDisplayedWithTitle(String expected) {
        Assertions.assertThat(getPage().isLargeModalDisplayed()).isTrue();
        Assertions.assertThat(getPage().getLargeModalTitle()).isEqualTo(expected);
    }

    @Then("small modal should not be visible")
    public void smallModalShouldNotBeVisible() {
        Assertions.assertThat(getPage().isSmallModalDisplayed())
                .as("Small modal should not be visible after closing").isFalse();
    }

    @Then("large modal should not be visible")
    public void largeModalShouldNotBeVisible() {
        Assertions.assertThat(getPage().isLargeModalDisplayed())
                .as("Large modal should not be visible after closing").isFalse();
    }

    /** Excel-driven: open/close modal from ModalDialogs sheet */
    @When("user opens and closes modal from excel row {int}")
    public void userOpensAndClosesModalFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.modalDialogsData().get(rowIndex);
        String type = data.getOrDefault("modalType", "small");
        if ("large".equals(type)) {
            getPage().openLargeModal();
            getPage().closeLargeModal();
        } else {
            getPage().openSmallModal();
            getPage().closeSmallModal();
        }
    }

    @Then("modal should be closed after excel row {int}")
    public void modalShouldBeClosedAfterExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.modalDialogsData().get(rowIndex);
        String type = data.getOrDefault("modalType", "small");
        if ("large".equals(type)) {
            Assertions.assertThat(getPage().isLargeModalDisplayed())
                    .as("Large modal should be closed").isFalse();
        } else {
            Assertions.assertThat(getPage().isSmallModalDisplayed())
                    .as("Small modal should be closed").isFalse();
        }
    }
}
