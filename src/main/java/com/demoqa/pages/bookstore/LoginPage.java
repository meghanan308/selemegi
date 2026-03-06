package com.demoqa.pages.bookstore;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput   = By.id("userName");
    private final By passwordInput   = By.id("password");
    private final By loginButton     = By.id("login");
    private final By newUserButton   = By.id("newUser");
    private final By loggedUserName  = By.id("userName-value");
    private final By logoutButton    = By.id("submit");

    public LoginPage(WebDriver driver) { super(driver); }

    public void enterUsername(String username) { type(usernameInput, username); }
    public void enterPassword(String password) { type(passwordInput, password); }
    public void clickLogin()                   { click(loginButton); }
    public void clickNewUser()                 { click(newUserButton); }
    public void clickLogout()                  { jsClick(logoutButton); }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getLoggedUsername()          { return getText(loggedUserName); }
    public boolean isLogoutButtonDisplayed()   { return isDisplayed(logoutButton); }
    public boolean isLoginButtonDisplayed()    { return isDisplayed(loginButton); }
}
