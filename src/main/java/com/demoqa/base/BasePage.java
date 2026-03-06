package com.demoqa.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected static final Logger log = LogManager.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    // ── Navigation ──────────────────────────────────────────
    public void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        driver.get(url);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // ── Click ────────────────────────────────────────────────
    public void click(By locator) {
        log.info("Clicking on: {}", locator);
        waitForElementClickable(locator).click();
    }

    public void click(WebElement element) {
        waitForElementClickable(element).click();
    }

    public void jsClick(WebElement element) {
        log.info("JS click on element");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void jsClick(By locator) {
        jsClick(driver.findElement(locator));
    }

    // ── Input ────────────────────────────────────────────────
    public void type(By locator, String text) {
        log.info("Typing '{}' into: {}", text, locator);
        WebElement el = waitForElementVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    public void type(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    public void clearAndType(By locator, String text) {
        WebElement el = waitForElementVisible(locator);
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(Keys.DELETE);
        el.sendKeys(text);
    }

    // ── Select ───────────────────────────────────────────────
    public void selectByVisibleText(By locator, String text) {
        new Select(waitForElementVisible(locator)).selectByVisibleText(text);
    }

    public void selectByValue(By locator, String value) {
        new Select(waitForElementVisible(locator)).selectByValue(value);
    }

    public void selectByIndex(By locator, int index) {
        new Select(waitForElementVisible(locator)).selectByIndex(index);
    }

    // ── Waits ────────────────────────────────────────────────
    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean waitForElementInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForUrl(String urlContains) {
        wait.until(ExpectedConditions.urlContains(urlContains));
    }

    // ── Get Text / Attribute ─────────────────────────────────
    public String getText(By locator) {
        return waitForElementVisible(locator).getText().trim();
    }

    public String getText(WebElement element) {
        return element.getText().trim();
    }

    public String getAttribute(By locator, String attribute) {
        return waitForElementVisible(locator).getAttribute(attribute);
    }

    // ── State Checks ─────────────────────────────────────────
    public boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isEnabled(By locator) {
        return driver.findElement(locator).isEnabled();
    }

    public boolean isSelected(By locator) {
        return driver.findElement(locator).isSelected();
    }

    // ── List Elements ────────────────────────────────────────
    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    // ── Scroll ───────────────────────────────────────────────
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // ── Alert ────────────────────────────────────────────────
    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public void typeInAlert(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    // ── Frames ───────────────────────────────────────────────
    public void switchToFrame(By locator) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    public void switchToFrame(int index) {
        driver.switchTo().frame(index);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // ── Window ───────────────────────────────────────────────
    public void switchToNewWindow() {
        String currentHandle = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(currentHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    public void closeCurrentWindowAndSwitch() {
        driver.close();
        driver.switchTo().window(driver.getWindowHandles().iterator().next());
    }

    // ── JS Executor ──────────────────────────────────────────
    public Object executeScript(String script, Object... args) {
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }

    public void highlightElement(WebElement element) {
        executeScript("arguments[0].style.border='3px solid red'", element);
    }
}
