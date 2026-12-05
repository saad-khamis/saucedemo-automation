package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

/** Products / Inventory page: /inventory.html */
public class InventoryPage extends BasePage {

    private final By title        = By.className("title");                  // "Products"
    private final By sortDropdown = By.className("product_sort_container");  // a <select>
    private final By itemNames    = By.className("inventory_item_name");
    private final By itemPrices   = By.className("inventory_item_price");
    private final By cartBadge    = By.className("shopping_cart_badge");
    private final By cartLink     = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrl("inventory.html") && isPresent(title);
    }

    /** value is one of: az, za, lohi, hilo */
    public void sortBy(String value) {
        new Select(find(sortDropdown)).selectByValue(value);
    }

    public List<String> getProductNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return driver.findElements(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    /** productId example: "sauce-labs-backpack" */
    public void addToCart(String productId) {
        click(By.id("add-to-cart-" + productId));
        // The button flips to "Remove" in the same render that updates the cart
        // state, so this is the app's own signal that the add has committed.
        // Without it the next action can run before the item is really in the cart.
        waitForPresence(By.id("remove-" + productId));
    }

    public String getCartBadgeCount() {
        return isPresent(cartBadge) ? driver.findElement(cartBadge).getText() : "0";
    }

    public void openProduct(String productName) {
        driver.findElements(itemNames).stream()
                .filter(e -> e.getText().equals(productName))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Product not found: " + productName))
                .click();
    }

    public void goToCart() {
        click(cartLink);
    }
}
