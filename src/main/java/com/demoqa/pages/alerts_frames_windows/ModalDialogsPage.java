package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ModalDialogsPage extends BasePage {

    private final By smallModalBtn      = By.id("showSmallModal");
    private final By largeModalBtn      = By.id("showLargeModal");
    private final By smallModalTitle    = By.id("example-modal-sizes-title-sm");
    private final By largeModalTitle    = By.id("example-modal-sizes-title-lg");
    private final By closeSmallModal    = By.id("closeSmallModal");
    private final By closeLargeModal    = By.id("closeLargeModal");
    // The modal backdrop is the container; we wait for it to disappear after close
    private final By modalContainer     = By.cssSelector(".modal.show");

    public ModalDialogsPage(WebDriver driver) { super(driver); }

    public void openSmallModal()  { click(smallModalBtn); }
    public void openLargeModal()  { click(largeModalBtn); }

    public void closeSmallModal() {
        click(closeSmallModal);
        // Wait for the fade-out animation to complete
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalContainer));
    }

    public void closeLargeModal() {
        click(closeLargeModal);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalContainer));
    }

    public String getSmallModalTitle() { return getText(smallModalTitle); }
    public String getLargeModalTitle() { return getText(largeModalTitle); }

    public boolean isSmallModalDisplayed() {
        try { return driver.findElement(smallModalTitle).isDisplayed(); }
        catch (Exception e) { return false; }
    }

    public boolean isLargeModalDisplayed() {
        try { return driver.findElement(largeModalTitle).isDisplayed(); }
        catch (Exception e) { return false; }
    }
}
