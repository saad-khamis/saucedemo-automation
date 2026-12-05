package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.base.TestData;
import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/** Cart test cases (TC_CART_001 .. TC_CART_002). */
public class CartTest extends BaseTest {

    private InventoryPage inventory;

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        inventory = loginAsStandardUser();
    }

    @Test(description = "TC_CART_001 - Add item updates the cart badge", groups = {"smoke"})
    public void addItemUpdatesBadge() {
        inventory.addToCart(TestData.BACKPACK_ID);
        Assert.assertEquals(inventory.getCartBadgeCount(), "1",
                "Cart badge should show 1 after adding an item");
    }

    @Test(description = "TC_CART_002 - Remove item from the cart page", groups = {"smoke"})
    public void removeItemFromCart() {
        inventory.addToCart(TestData.BACKPACK_ID);
        inventory.goToCart();

        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getItemCount(), 1, "One item should be in the cart");

        cart.removeItem(TestData.BACKPACK_ID);
        Assert.assertEquals(cart.getItemCount(), 0, "Cart should be empty after remove");
        Assert.assertEquals(cart.getCartBadgeCount(), "0", "Badge should disappear (count 0)");
    }
}
