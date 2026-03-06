package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RadioButtonPage extends BasePage {

    private final By yesRadio        = By.cssSelector("label[for='yesRadio']");
    private final By impressiveRadio = By.cssSelector("label[for='impressiveRadio']");
    private final By noRadio         = By.cssSelector("label[for='noRadio']");
    private final By successText     = By.cssSelector(".mt-3 span.text-success");

    public RadioButtonPage(WebDriver driver) { super(driver); }

    public void selectYes()        { jsClick(yesRadio); }
    public void selectImpressive() { jsClick(impressiveRadio); }
    public void selectNo()         { jsClick(noRadio); }

    public String getSelectedValue() { return getText(successText); }

    public void selectRadioByLabel(String label) {
        switch (label.toLowerCase()) {
            case "yes":
                selectYes();
                break;
            case "impressive":
                selectImpressive();
                break;
            case "no":
                selectNo();
                break;
            default:
                throw new IllegalArgumentException("Unknown radio label: " + label);
        }
    }

    public boolean isNoRadioDisabled() {
        return driver.findElement(By.id("noRadio")).getAttribute("disabled") != null;
    }
}
