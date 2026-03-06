package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicPropertiesPage extends BasePage {

    private final By enableAfterBtn      = By.id("enableAfter");
    private final By colorChangeBtn      = By.id("colorChange");
    private final By visibleAfterBtn     = By.id("visibleAfter");

    public DynamicPropertiesPage(WebDriver driver) { super(driver); }

    public boolean isEnableAfterButtonEnabled() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(enableAfterBtn));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isVisibleAfterButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(visibleAfterBtn));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getColorChangeBtnColor() {
        return getAttribute(colorChangeBtn, "class");
    }
}
