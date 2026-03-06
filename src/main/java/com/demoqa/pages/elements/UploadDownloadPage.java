package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadDownloadPage extends BasePage {

    private final By downloadButton    = By.id("downloadButton");
    private final By uploadInput       = By.id("uploadFile");
    private final By uploadedFilePath  = By.id("uploadedFilePath");

    public UploadDownloadPage(WebDriver driver) { super(driver); }

    public void clickDownload() { click(downloadButton); }

    public void uploadFile(String absolutePath) {
        driver.findElement(uploadInput).sendKeys(absolutePath);
    }

    public String getUploadedFilePath() { return getText(uploadedFilePath); }
    public boolean isUploadedFileDisplayed() { return isDisplayed(uploadedFilePath); }
}
