package com.demoqa.stepdefinitions.bookstore;

import com.demoqa.base.DriverManager;
import com.demoqa.pages.bookstore.BookStorePage;
import com.demoqa.pages.bookstore.LoginPage;
import com.demoqa.utils.ExcelDataProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.Map;

public class BookStoreSteps {

    private BookStorePage bookStorePage;
    private LoginPage loginPage;

    private BookStorePage getBookStorePage() {
        if (bookStorePage == null) bookStorePage = new BookStorePage(DriverManager.getDriver());
        return bookStorePage;
    }

    private LoginPage getLoginPage() {
        if (loginPage == null) loginPage = new LoginPage(DriverManager.getDriver());
        return loginPage;
    }

    @Then("book list should not be empty")
    public void bookListShouldNotBeEmpty() {
        Assertions.assertThat(getBookStorePage().getBookCount())
                .as("Book list should not be empty").isGreaterThan(0);
    }

    @When("user searches for book {string}")
    public void userSearchesForBook(String title) { getBookStorePage().searchBook(title); }

    @Then("book search results should contain {string}")
    public void bookSearchResultsShouldContain(String title) {
        Assertions.assertThat(getBookStorePage().isBookPresent(title))
                .as("Book [" + title + "] should be in results").isTrue();
    }

    @When("user clicks login button")
    public void userClicksLoginButton() { getBookStorePage().clickLogin(); }

    @Then("user should be on login page")
    public void userShouldBeOnLoginPage() {
        Assertions.assertThat(DriverManager.getDriver().getCurrentUrl())
                .as("User should be redirected to login page").contains("login");
    }

    @When("user enters username {string}")
    public void userEntersUsername(String username) { getLoginPage().enterUsername(username); }

    @And("user enters bookstore password {string}")
    public void userEntersBookstorePassword(String password) { getLoginPage().enterPassword(password); }

    @And("user clicks the login button")
    public void userClicksTheLoginButton() { getLoginPage().clickLogin(); }

    @Then("user should be logged in")
    public void userShouldBeLoggedIn() {
        Assertions.assertThat(getLoginPage().isLogoutButtonDisplayed())
                .as("User should be logged in — logout button should be visible").isTrue();
    }

    @When("user clicks on book {string}")
    public void userClicksOnBook(String title) { getBookStorePage().clickBookByTitle(title); }

    @Then("book detail page should be displayed")
    public void bookDetailPageShouldBeDisplayed() {
        Assertions.assertThat(DriverManager.getDriver().getCurrentUrl())
                .as("Should be on book detail page").contains("demoqa.com");
    }

    /** Excel-driven: search for book using BookStore sheet */
    @When("user searches for book from excel row {int}")
    public void userSearchesForBookFromExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.bookStoreData().get(rowIndex);
        getBookStorePage().searchBook(data.getOrDefault("searchTerm", ""));
    }

    /** Excel-driven: verify book in results using BookStore sheet */
    @Then("book from excel row {int} should be in results")
    public void bookFromExcelRowShouldBeInResults(int rowIndex) {
        String title = ExcelDataProvider.bookStoreData().get(rowIndex)
                .getOrDefault("searchTerm", "");
        Assertions.assertThat(getBookStorePage().isBookPresent(title))
                .as("Book [" + title + "] should be in results").isTrue();
    }

    /** Excel-driven: login using BookStore sheet credentials */
    @When("user logs in using bookstore excel row {int}")
    public void userLogsInUsingBookstoreExcelRow(int rowIndex) {
        Map<String, String> data = ExcelDataProvider.bookStoreData().get(rowIndex);
        getLoginPage().enterUsername(data.getOrDefault("username", ""));
        getLoginPage().enterPassword(data.getOrDefault("password", ""));
        getLoginPage().clickLogin();
    }
}
