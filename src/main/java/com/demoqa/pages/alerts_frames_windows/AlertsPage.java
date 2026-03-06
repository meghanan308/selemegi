package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage extends BasePage {

    private final By alertButton          = By.id("alertButton");
    private final By timerAlertButton     = By.id("timerAlertButton");
    private final By confirmButton        = By.id("confirmButton");
    private final By promtButton          = By.id("promtButton");
    private final By confirmResult        = By.id("confirmResult");
    private final By promptResult         = By.id("promptResult");

    public AlertsPage(WebDriver driver) { super(driver); }

    public void clickAlertButton()       { click(alertButton); }
    public void clickTimerAlertButton()  { click(timerAlertButton); }
    public void clickConfirmButton()     { click(confirmButton); }
    public void clickPromptButton()      { click(promtButton); }

    public String getAlertText()         { return super.getAlertText(); }
    public void acceptAlert()            { super.acceptAlert(); }
    public void dismissAlert()           { super.dismissAlert(); }
    public void typeInPrompt(String text){ super.typeInAlert(text); }

    public String getConfirmResult()     { return getText(confirmResult); }
    public String getPromptResult()      { return getText(promptResult); }
}
