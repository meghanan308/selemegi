package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramesPage extends BasePage {

    private final By frame1  = By.id("frame1");
    private final By frame2  = By.id("frame2");
    private final By heading = By.id("sampleHeading");

    public FramesPage(WebDriver driver) { super(driver); }

    public String getFrame1Text() {
        switchToFrame(frame1);
        String text = getText(heading);
        switchToDefaultContent();
        return text;
    }

    public String getFrame2Text() {
        switchToFrame(frame2);
        String text = getText(heading);
        switchToDefaultContent();
        return text;
    }
}
