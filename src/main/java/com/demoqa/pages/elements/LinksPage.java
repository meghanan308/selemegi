package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LinksPage extends BasePage {

    private final By homeLink         = By.id("simpleLink");
    private final By dynamicHomeLink  = By.id("dynamicLink");
    private final By createdLink      = By.id("created");
    private final By noContentLink    = By.id("no-content");
    private final By movedLink        = By.id("moved");
    private final By badRequestLink   = By.id("bad-request");
    private final By unauthorizedLink = By.id("unauthorized");
    private final By forbiddenLink    = By.id("forbidden");
    private final By notFoundLink     = By.id("invalid-url");
    private final By responseMessage  = By.id("linkResponse");

    public LinksPage(WebDriver driver) { super(driver); }

    public void clickHomeLink()         { click(homeLink); }
    public void clickDynamicHomeLink()  { click(dynamicHomeLink); }
    public void clickCreatedLink()      { jsClick(createdLink); }
    public void clickNoContentLink()    { jsClick(noContentLink); }
    public void clickMovedLink()        { jsClick(movedLink); }
    public void clickBadRequestLink()   { jsClick(badRequestLink); }
    public void clickUnauthorizedLink() { jsClick(unauthorizedLink); }
    public void clickForbiddenLink()    { jsClick(forbiddenLink); }
    public void clickNotFoundLink()     { jsClick(notFoundLink); }

    public String getResponseMessage()  { return getText(responseMessage); }
    public boolean isResponseDisplayed(){ return isDisplayed(responseMessage); }
}
