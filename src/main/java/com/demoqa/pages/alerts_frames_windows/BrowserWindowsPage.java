package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BrowserWindowsPage extends BasePage {

    private final By newTabButton       = By.id("tabButton");
    private final By newWindowButton    = By.id("windowButton");
    private final By newWindowMsgButton = By.id("messageWindowButton");
    private final By sampleHeading      = By.id("sampleHeading");

    public BrowserWindowsPage(WebDriver driver) { super(driver); }

    public void clickNewTab()       { click(newTabButton); }
    public void clickNewWindow()    { click(newWindowButton); }
    public void clickMessageWindow(){ click(newWindowMsgButton); }

    public void switchToNewWindowAndVerify() { switchToNewWindow(); }

    public String getNewTabHeading() {
        switchToNewWindow();
        return getText(sampleHeading);
    }

    public String getWindowCount() {
        return String.valueOf(driver.getWindowHandles().size());
    }
}
