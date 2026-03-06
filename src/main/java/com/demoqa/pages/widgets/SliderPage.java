package com.demoqa.pages.widgets;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SliderPage extends BasePage {

    private final By sliderInput = By.cssSelector("input[type='range']");
    private final By sliderValue = By.id("sliderValue");

    public SliderPage(WebDriver driver) { super(driver); }

    public void moveSliderToValue(int targetValue) {
        WebElement slider = waitForElementVisible(sliderInput);
        scrollToElement(slider);
        // Set value via JS then fire 'input' + 'change' events so React state updates
        executeScript(
            "arguments[0].value = arguments[1];" +
            "arguments[0].dispatchEvent(new Event('input',  {bubbles:true}));" +
            "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
            slider, String.valueOf(targetValue));
        // Brief pause for UI re-render
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
    }

    /**
     * demoqa's slider page shows the value in an input#sliderValue whose value
     * attribute is updated by React. Use getAttribute("value") not getText().
     */
    public String getSliderValue() {
        try {
            WebElement el = waitForElementVisible(sliderValue);
            String val = el.getAttribute("value");
            if (val != null && !val.isEmpty()) return val.trim();
            // Fallback: read from the range input itself
            WebElement slider = driver.findElement(sliderInput);
            return slider.getAttribute("value");
        } catch (Exception e) {
            return "";
        }
    }
}
