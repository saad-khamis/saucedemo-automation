package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Parent of every Page Object. Holds the driver, a shared explicit wait,
 * and the low-level actions (click / type / read) so the page classes
 * stay small and readable.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Clears the field then types. An empty value is allowed (used by negative tests). */
    protected void type(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
        }
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }

    /** True if the element exists in the DOM right now (no waiting). */
    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /**
     * Waits until the browser URL contains the given fragment.
     * Returns false instead of throwing on timeout, so the isLoaded() checks
     * that call it stay plain boolean questions and keep their assertion message.
     */
    protected boolean waitForUrl(String fragment) {
        try {
            return wait.until(ExpectedConditions.urlContains(fragment));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Waits until the element is in the DOM. Needed before reading a list the
     * app renders asynchronously: findElements never waits, so counting without
     * this can sample the page mid-render and see nothing.
     */
    protected boolean waitForPresence(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
