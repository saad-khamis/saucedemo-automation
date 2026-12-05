package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout: Your Information — /checkout-step-one.html */
public class CheckoutStepOnePage extends BasePage {

    private final By firstName   = By.id("first-name");
    private final By lastName    = By.id("last-name");
    private final By postalCode  = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrl("checkout-step-one.html");
    }

    public void enterInfo(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
    }

    public void clickContinue() {
        click(continueBtn);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
