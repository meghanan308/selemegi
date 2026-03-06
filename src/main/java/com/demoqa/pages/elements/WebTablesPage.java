package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class WebTablesPage extends BasePage {

    private final By addButton       = By.id("addNewRecordButton");
    private final By searchBox       = By.id("searchBox");
    private final By firstNameInput  = By.id("firstName");
    private final By lastNameInput   = By.id("lastName");
    private final By emailInput      = By.id("userEmail");
    private final By ageInput        = By.id("age");
    private final By salaryInput     = By.id("salary");
    private final By departmentInput = By.id("department");
    private final By submitButton    = By.id("submit");
    // rt-td cells that are NOT empty placeholders
    private final By dataCells       = By.cssSelector(".rt-tr-group .rt-td");
    private final By editButtons     = By.cssSelector("span[title='Edit']");
    private final By deleteButtons   = By.cssSelector("span[title='Delete']");

    public WebTablesPage(WebDriver driver) { super(driver); }

    public void clickAdd() { click(addButton); }

    /** Type into search box and wait briefly for React to filter the table */
    public void search(String term) {
        WebElement box = waitForElementVisible(searchBox);
        box.clear();
        box.sendKeys(term);
        // Wait for React to re-render the filtered results
        try { Thread.sleep(800); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
    }

    public void fillRegistrationForm(String firstName, String lastName, String email,
                                     String age, String salary, String department) {
        type(firstNameInput, firstName);
        type(lastNameInput,  lastName);
        type(emailInput,     email);
        type(ageInput,       age);
        type(salaryInput,    salary);
        type(departmentInput,department);
    }

    public void submitForm() { 
        click(submitButton);
        // allow React to update the table with the new record
        try { Thread.sleep(700); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
    }

    /**
     * Search for a term and check whether any non-empty data cell contains it.
     * Uses a short retry to allow React updates to finish.
     */
    public boolean isRecordPresent(String searchTerm) {
        search(searchTerm);
        // try a couple of quick polls for matching visible cells
        for (int i = 0; i < 5; i++) {
            try {
                List<WebElement> cells = findElements(dataCells);
                for (WebElement c : cells) {
                    String txt = c.getText().trim();
                    if (!txt.isEmpty() && txt.contains(searchTerm)) return true;
                }
                Thread.sleep(300);
            } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
        }
        return false;
    }

    public void deleteFirstRecord() {
        List<WebElement> delBtns = findElements(deleteButtons);
        if (!delBtns.isEmpty()) {
            scrollToElement(delBtns.get(0));
            jsClick(delBtns.get(0));
            try { Thread.sleep(500); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
        }
    }

    public void editFirstRecord() {
        List<WebElement> editBtns = findElements(editButtons);
        if (!editBtns.isEmpty()) {
            scrollToElement(editBtns.get(0));
            jsClick(editBtns.get(0));
        }
    }
}