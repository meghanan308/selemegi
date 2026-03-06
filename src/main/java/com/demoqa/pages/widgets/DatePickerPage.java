package com.demoqa.pages.widgets;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DatePickerPage extends BasePage {

    private final By dateInput     = By.id("datePickerMonthYearInput");
    private final By dateTimeInput = By.id("dateAndTimePickerInput");

    public DatePickerPage(WebDriver driver) { super(driver); }

    public void selectDate(String date) {
        WebElement input = waitForElementClickable(dateInput);
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(date);
        input.sendKeys(Keys.ENTER);
    }

    public void selectDateTime(String dateTime) {
        WebElement input = waitForElementClickable(dateTimeInput);
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(dateTime);
        input.sendKeys(Keys.ENTER);
    }

    public String getSelectedDate()     { return getAttribute(dateInput, "value"); }
    public String getSelectedDateTime() { return getAttribute(dateTimeInput, "value"); }
}
