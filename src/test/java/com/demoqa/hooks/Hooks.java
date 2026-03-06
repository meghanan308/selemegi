package com.demoqa.hooks;

import com.demoqa.base.DriverManager;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import java.time.Duration;

public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        log.info("========================================");
        log.info("Starting Scenario: {}", scenario.getName());
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("========================================");

        String browser   = System.getProperty("browser", ConfigReader.getBrowser());
        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", String.valueOf(ConfigReader.isHeadless())));

        DriverManager.setDriver(browser, headless);

        WebDriver driver = DriverManager.getDriver();
        try {
            driver.manage().window().maximize();
        } catch (WebDriverException e) {
            // Some Chrome/driver/platform combos fail to change window state — continue without failing setup
            log.warn("Could not maximize browser window: {}", e.getMessage());
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        if (scenario.isFailed()) {
            log.error("Scenario FAILED: {}", scenario.getName());
            if (ConfigReader.screenshotOnFail() && driver != null) {
                byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes(driver);
                scenario.attach(screenshot, "image/png", "Failure Screenshot - " + scenario.getName());
            }
        } else {
            log.info("Scenario PASSED: {}", scenario.getName());
        }

        DriverManager.quitDriver();
        log.info("Browser closed after scenario: {}", scenario.getName());
    }
}