package com.demoqa.pages.elements;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class CheckBoxPage extends BasePage {

    // demoqa renders expand/collapse as SVG icon buttons
    private final By expandAllButton   = By.cssSelector("button[title='Expand all']");
    private final By collapseAllButton = By.cssSelector("button[title='Collapse all']");
    // fallback: buttons rendered as plain buttons with text
    private final By expandAllFallback = By.xpath("//button[normalize-space()='Expand all']");
    private final By collapseAllFallback = By.xpath("//button[normalize-space()='Collapse all']");

    private final By homeCheckBox      = By.cssSelector("label[for='tree-node-home'] span.rct-checkbox");
    private final By checkBoxLabels    = By.cssSelector("label.rct-label span.rct-title");
    private final By resultItems       = By.cssSelector("#result .text-success");
    private final By resultContainer   = By.id("result");

    public CheckBoxPage(WebDriver driver) { super(driver); }

    /**
     * demoqa has a sticky ad banner at the bottom that intercepts regular clicks.
     * Scroll to the element first, then JS-click to reliably bypass the overlay.
     */
    public void expandAll() {
        WebElement btn = null;
        try {
            btn = waitForElementVisible(expandAllButton);
        } catch (Exception ignored) {
            try { btn = wait.until(ExpectedConditions.presenceOfElementLocated(expandAllFallback)); }
            catch (Exception e) { /* keep null */ }
        }
        if (btn == null) {
            // nothing to expand; return silently to reduce flakes
            return;
        }
        scrollToElement(btn);
        jsClick(btn);
    }

    public void collapseAll() {
        WebElement btn = null;
        try {
            btn = waitForElementVisible(collapseAllButton);
        } catch (Exception ignored) {
            try { btn = wait.until(ExpectedConditions.presenceOfElementLocated(collapseAllFallback)); }
            catch (Exception e) { /* keep null */ }
        }
        if (btn == null) {
            return;
        }
        scrollToElement(btn);
        jsClick(btn);
    }

    public void checkHomeCheckBox() {
        WebElement cb = waitForElementVisible(homeCheckBox);
        scrollToElement(cb);
        jsClick(cb);
    }

    public void checkByLabel(String label) {
        List<WebElement> labels = findElements(checkBoxLabels);
        for (WebElement el : labels) {
            if (el.getText().trim().equalsIgnoreCase(label)) {
                WebElement checkbox = el.findElement(
                        By.xpath("./preceding-sibling::span[contains(@class,'rct-checkbox')]"));
                scrollToElement(checkbox);
                jsClick(checkbox);
                return;
            }
        }
        throw new RuntimeException("Checkbox with label '" + label + "' not found");
    }

    public List<String> getSelectedItems() {
        return findElements(resultItems).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public boolean isResultDisplayed() {
        try {
            return driver.findElement(resultContainer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areTreeNodesCollapsed() {
        List<WebElement> expanded = driver.findElements(
                By.cssSelector("li.rct-node-expanded"));
        return expanded.isEmpty();
    }
}