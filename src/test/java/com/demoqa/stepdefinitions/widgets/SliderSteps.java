package com.demoqa.stepdefinitions.widgets;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.widgets.SliderPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class SliderSteps {

    private SliderPage sliderPage;

    private SliderPage getPage() {
        if (sliderPage == null) sliderPage = new SliderPage(DriverManager.getDriver());
        return sliderPage;
    }

    @When("user moves slider to value {string}")
    public void userMovesSliderToValue(String value) {
        getPage().moveSliderToValue(Integer.parseInt(value));
    }

    @Then("slider value should be {string}")
    public void sliderValueShouldBe(String expected) {
        Assertions.assertThat(getPage().getSliderValue())
                .as("Slider value mismatch").isEqualTo(expected);
    }

    /** Excel-driven: move and verify slider from Slider sheet */
    @When("user moves slider from excel row {int}")
    public void userMovesSliderFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.sliderData().get(rowIndex);
        getPage().moveSliderToValue(Integer.parseInt(data.get("targetValue")));
    }

    @Then("slider value should match excel row {int}")
    public void sliderValueShouldMatchExcelRow(int rowIndex) {
        String expected = ExcelDataProvider.sliderData().get(rowIndex).get("targetValue");
        Assertions.assertThat(getPage().getSliderValue())
                .as("Slider value mismatch (Excel row " + rowIndex + ")").isEqualTo(expected);
    }
}
