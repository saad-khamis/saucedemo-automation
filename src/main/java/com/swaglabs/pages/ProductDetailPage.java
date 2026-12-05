package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Single product page: /inventory-item.html?id=... */
public class ProductDetailPage extends BasePage {

    private final By name    = By.className("inventory_details_name");
    private final By price   = By.className("inventory_details_price");
    private final By backBtn = By.id("back-to-products");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrl("inventory-item.html");
    }

    public String getName() {
        return getText(name);
    }

    public String getPrice() {
        return getText(price);
    }

    public void backToProducts() {
        click(backBtn);
    }
}
