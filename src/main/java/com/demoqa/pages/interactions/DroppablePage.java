package com.demoqa.pages.interactions;

import com.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DroppablePage extends BasePage {

    private final By draggable = By.id("draggable");
    private final By droppable = By.id("droppable");
    private final By dropText  = By.cssSelector("#droppable p");

    public DroppablePage(WebDriver driver) { super(driver); }

    /**
     * Selenium's built-in dragAndDrop fails on jQuery-UI / HTML5 drag targets in Chrome.
     * Simulate with JS mousedown/mousemove/mouseup sequence.
     */
    public void dragAndDrop() {
        WebElement drag = waitForElementVisible(draggable);
        WebElement drop = waitForElementVisible(droppable);
        scrollToElement(drag);

        String script =
            "function simulateDragDrop(src, dst) {" +
            "  var s = src.getBoundingClientRect(), d = dst.getBoundingClientRect();" +
            "  var sx = s.left + s.width/2, sy = s.top + s.height/2;" +
            "  var dx = d.left + d.width/2, dy = d.top + d.height/2;" +
            "  function fire(el, type, x, y) {" +
            "    el.dispatchEvent(new MouseEvent(type, {bubbles:true, cancelable:true, clientX:x, clientY:y, view:window}));}" +
            "  fire(src,'mousedown',sx,sy); fire(src,'mousemove',sx+1,sy+1);" +
            "  fire(dst,'mousemove',dx,dy); fire(dst,'mouseup',dx,dy); fire(dst,'click',dx,dy);}" +
            "simulateDragDrop(arguments[0],arguments[1]);";
        executeScript(script, drag, drop);

        try { Thread.sleep(600); } catch (InterruptedException ignored) {}
    }

    public String getDropText() {
        try { return waitForElementVisible(dropText).getText().trim(); }
        catch (Exception e) { return ""; }
    }

    public boolean isDropped() { return getDropText().contains("Dropped"); }
}
