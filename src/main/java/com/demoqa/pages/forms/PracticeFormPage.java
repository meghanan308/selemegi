package com.demoqa.pages.forms;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

public class PracticeFormPage extends BasePage {

    private final By firstNameInput   = By.id("firstName");
    private final By lastNameInput    = By.id("lastName");
    private final By emailInput       = By.id("userEmail");
    private final By mobileInput      = By.id("userNumber");
    private final By addressInput     = By.id("currentAddress");
    private final By submitButton     = By.id("submit");
    private final By modalTitle       = By.id("example-modal-sizes-title-lg");
    private final By modalCloseButton = By.id("closeLargeModal");
    private final By modalVisible     = By.cssSelector(".modal.show");
    private final By tableRows        = By.cssSelector(".modal-body table tbody tr");

    public PracticeFormPage(WebDriver driver) { super(driver); }

    public void enterFirstName(String name)  { type(firstNameInput, name); }
    public void enterLastName(String name)   { type(lastNameInput,  name); }
    public void enterEmail(String email)     { type(emailInput,     email); }
    public void enterMobile(String mobile)   { type(mobileInput,    mobile); }
    public void enterAddress(String address) { type(addressInput,   address); }

    public void selectGender(String gender) {
        jsClick(By.xpath("//label[text()='" + gender + "']"));
    }

    public void selectHobby(String hobby) {
        jsClick(By.xpath("//label[text()='" + hobby + "']"));
    }

    public void enterSubject(String subject) {
        By subjectsInput = By.id("subjectsInput");
        type(subjectsInput, subject);
        waitForElementVisible(By.cssSelector(".subjects-auto-complete__menu"))
                .findElement(By.cssSelector(".subjects-auto-complete__option")).click();
    }

    public void selectState(String state) {
        By stateInput = By.id("react-select-3-input");
        type(stateInput, state);
        waitForElementVisible(By.cssSelector("#stateCity-wrapper .css-26l3qy-menu"));
        driver.findElement(By.cssSelector("#stateCity-wrapper .css-26l3qy-menu div")).click();
    }

    public void selectCity(String city) {
        By cityInput = By.id("react-select-4-input");
        type(cityInput, city);
        waitForElementVisible(By.cssSelector("#stateCity-wrapper .css-26l3qy-menu"));
        driver.findElement(By.cssSelector("#stateCity-wrapper .css-26l3qy-menu div")).click();
    }

    public void uploadPicture(String filePath) {
        driver.findElement(By.id("uploadPicture")).sendKeys(filePath);
    }

    public void clickSubmit() { jsClick(submitButton); }

    public boolean isModalDisplayed() {
        try {
            return driver.findElement(modalTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getModalTitle() { return getText(modalTitle); }

    public String getSubmittedValue(String fieldLabel) {
        List<WebElement> rows = findElements(tableRows);
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2 && cells.get(0).getText().equalsIgnoreCase(fieldLabel)) {
                return cells.get(1).getText();
            }
        }
        return "";
    }

    /** Close the modal and wait for the fade-out animation to complete */
    public void closeModal() {
        try {
            WebElement btn = driver.findElement(modalCloseButton);
            scrollToElement(btn);
            jsClick(btn);
        } catch (Exception ignored) {
            try { jsClick(modalCloseButton); } catch (Exception e) { /* ignore */ }
        }
        // Poll for disappearance with a timeout to handle CSS animation/overlay races
        Instant end = Instant.now().plus(Duration.ofSeconds(10));
        while (Instant.now().isBefore(end)) {
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            try {
                List<WebElement> els = driver.findElements(modalVisible);
                if (els.isEmpty()) return; // modal gone
            } catch (Exception ignored) { return; }
        }
        // final best-effort: try to remove focus by scrolling top
        try { scrollToTop(); } catch (Exception ignored) {}
    }
}
