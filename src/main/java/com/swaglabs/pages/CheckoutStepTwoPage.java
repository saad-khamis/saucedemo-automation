package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout: Overview — /checkout-step-two.html */
public class CheckoutStepTwoPage extends BasePage {

    private final By itemTotalLabel = By.className("summary_subtotal_label"); // "Item total: $29.99"
    private final By taxLabel       = By.className("summary_tax_label");      // "Tax: $2.40"
    private final By totalLabel     = By.className("summary_total_label");    // "Total: $32.39"
    private final By finishBtn      = By.id("finish");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrl("checkout-step-two.html");
    }

    public double getItemTotal() {
        return parseAmount(getText(itemTotalLabel));
    }

    public double getTax() {
        return parseAmount(getText(taxLabel));
    }

    public double getTotal() {
        return parseAmount(getText(totalLabel));
    }

    public void finish() {
        click(finishBtn);
    }

    /** Pulls the number out of a label such as "Item total: $29.99". */
    private double parseAmount(String label) {
        String amount = label.substring(label.indexOf("$") + 1).trim();
        return Double.parseDouble(amount);
    }
}
