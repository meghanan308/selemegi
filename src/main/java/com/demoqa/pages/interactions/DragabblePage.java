package com.demoqa.pages.interactions;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DragabblePage extends BasePage {

    private final By dragBox = By.id("dragBox");

    public DragabblePage(WebDriver driver) { super(driver); }

    public void dragElementBy(int xOffset, int yOffset) {
        WebElement drag = waitForElementVisible(dragBox);
        actions.dragAndDropBy(drag, xOffset, yOffset).perform();
    }

    public String getDragBoxLocation() {
        WebElement el = driver.findElement(dragBox);
        return "x=" + el.getLocation().getX() + ", y=" + el.getLocation().getY();
    }
}
