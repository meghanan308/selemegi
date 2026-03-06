package com.demoqa.pages.bookstore;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class BookStorePage extends BasePage {

    private final By searchBox   = By.id("searchBox");
    private final By bookTitles  = By.cssSelector(".rt-td a");
    private final By loginButton = By.id("login");
    // Loading spinner shown while books are being fetched
    private final By loadingRow  = By.cssSelector(".-loading.-active");

    public BookStorePage(WebDriver driver) { super(driver); }

    /**
     * Wait for async book data to load before interacting.
     * Waits for loading indicator to disappear OR for at least one book item to appear.
     */
    private void waitForBooksToLoad() {
        try {
            // wait for either condition (loading disappears OR book item present)
            WebDriver localDriver = this.driver;
            var localWait = new org.openqa.selenium.support.ui.WebDriverWait(localDriver, Duration.ofSeconds(10));
            try {
                localWait.until(ExpectedConditions.or(
                        ExpectedConditions.invisibilityOfElementLocated(loadingRow),
                        ExpectedConditions.presenceOfElementLocated(bookTitles)
                ));
            } catch (Exception ignored) {
                // fallback: try a slightly longer wait for presence of bookTitles
                try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        } catch (Exception ignored) {}
    }

    public void searchBook(String title) {
        waitForBooksToLoad();
        type(searchBox, title);
        try { Thread.sleep(600); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
    }

    public void clickLogin() { click(loginButton); }

    public List<WebElement> getAllBooks() {
        waitForBooksToLoad();
        return findElements(bookTitles);
    }

    public int getBookCount() { return getAllBooks().size(); }

    public void clickBookByTitle(String title) {
        waitForBooksToLoad();
        getAllBooks().stream()
                .filter(b -> b.getText().equalsIgnoreCase(title))
                .findFirst()
                .ifPresent(this::click);
    }

    public boolean isBookPresent(String title) {
        waitForBooksToLoad();
        return getAllBooks().stream().anyMatch(b -> b.getText().contains(title));
    }
}