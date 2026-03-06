package com.demoqa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue    = {"com.demoqa.stepdefinitions", "com.demoqa.hooks"},
        tags    = "@Smoke",
        plugin  = {
                "pretty",
                "html:reports/cucumber-reports/smoke-report.html",
                "json:reports/cucumber-reports/smoke.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class SmokeRunner extends AbstractTestNGCucumberTests {
}
