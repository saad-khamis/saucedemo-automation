package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout: Complete! — /checkout-complete.html */
public class CheckoutCompletePage extends BasePage {

    private final By header = By.className("complete-header"); // "Thank you for your order!"

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrl("checkout-complete.html");
    }

    public String getConfirmationMessage() {
        return getText(header);
    }
}
