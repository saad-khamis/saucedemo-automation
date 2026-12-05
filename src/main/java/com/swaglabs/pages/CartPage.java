package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Cart page: /cart.html */
public class CartPage extends BasePage {

    private final By cartList    = By.className("cart_list");
    private final By cartItems   = By.className("cart_item");
    private final By checkoutBtn = By.id("checkout");
    private final By cartBadge   = By.className("shopping_cart_badge");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrl("cart.html");
    }

    public int getItemCount() {
        // Wait for the list container first: the rows are rendered with it, so
        // counting before it exists would sample the page mid-navigation and
        // report 0 items even when the cart is not empty.
        waitForUrl("cart.html");
        waitForPresence(cartList);
        return driver.findElements(cartItems).size();
    }

    /** productId example: "sauce-labs-backpack" */
    public void removeItem(String productId) {
        By removeButton = By.id("remove-" + productId);
        click(removeButton);
        // Mirror of addToCart: the button going away is the app confirming the
        // removal committed, so a following count or badge read sees the truth.
        wait.until(ExpectedConditions.invisibilityOfElementLocated(removeButton));
    }

    public String getCartBadgeCount() {
        return isPresent(cartBadge) ? driver.findElement(cartBadge).getText() : "0";
    }

    public void checkout() {
        click(checkoutBtn);
    }
}
