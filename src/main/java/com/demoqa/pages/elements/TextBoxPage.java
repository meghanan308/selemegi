package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextBoxPage extends BasePage {

    private final By fullNameInput     = By.id("userName");
    private final By emailInput        = By.id("userEmail");
    private final By currentAddressInput = By.id("currentAddress");
    private final By permanentAddressInput = By.id("permanentAddress");
    private final By submitButton      = By.id("submit");
    private final By outputName        = By.id("name");
    private final By outputEmail       = By.id("email");
    private final By outputCurrentAddr = By.id("currentAddress");
    private final By outputPermAddr    = By.id("permanentAddress");

    public TextBoxPage(WebDriver driver) { super(driver); }

    public void enterFullName(String name)            { type(fullNameInput, name); }
    public void enterEmail(String email)              { type(emailInput, email); }
    public void enterCurrentAddress(String address)   { type(currentAddressInput, address); }
    public void enterPermanentAddress(String address) { type(permanentAddressInput, address); }

    public void clickSubmit() { jsClick(submitButton); }

    public String getOutputName()        { return getText(outputName); }
    public String getOutputEmail()       { return getText(outputEmail); }
    public String getOutputCurrentAddr() { return getText(outputCurrentAddr); }
    public String getOutputPermAddr()    { return getText(outputPermAddr); }

    public boolean isOutputDisplayed() { return isDisplayed(outputName); }
}
