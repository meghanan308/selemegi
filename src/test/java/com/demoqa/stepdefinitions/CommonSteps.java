package com.demoqa.stepdefinitions;

import com.demoqa.base.DriverManager;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class CommonSteps {

    private static final Logger log = LogManager.getLogger(CommonSteps.class);

    @Given("user navigates to {string}")
    public void userNavigatesTo(String url) {
        WebDriver driver = DriverManager.getDriver();
        log.info("Navigating to URL: {}", url);
        driver.get(url);
    }
}
