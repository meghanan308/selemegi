package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ButtonsPage extends BasePage {

    private final By doubleClickBtn  = By.id("doubleClickBtn");
    private final By rightClickBtn   = By.id("rightClickBtn");
    private final By dynamicClickBtn = By.xpath("//button[text()='Click Me']");
    private final By doubleClickMsg  = By.id("doubleClickMessage");
    private final By rightClickMsg   = By.id("rightClickMessage");
    private final By dynamicClickMsg = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver driver) { super(driver); }

    public void performDoubleClick() {
        // Selenium Actions.doubleClick can fail on modern Chrome; use JS dispatchEvent
        WebElement btn = waitForElementClickable(doubleClickBtn);
        scrollToElement(btn);
        executeScript(
            "var e = new MouseEvent('dblclick', {bubbles:true, cancelable:true});" +
            "arguments[0].dispatchEvent(e);", btn);
    }

    public void performRightClick() {
        WebElement btn = waitForElementClickable(rightClickBtn);
        scrollToElement(btn);
        actions.contextClick(btn).perform();
    }

    public void performDynamicClick() {
        click(dynamicClickBtn);
    }

    public String getDoubleClickMessage()  { return getText(doubleClickMsg); }
    public String getRightClickMessage()   { return getText(rightClickMsg); }
    public String getDynamicClickMessage() { return getText(dynamicClickMsg); }
}
