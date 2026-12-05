package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.base.TestData;
import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.ProductDetailPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Inventory / sorting / product-detail test cases (TC_PROD_001 .. TC_PROD_004). */
public class InventoryTest extends BaseTest {

    private InventoryPage inventory;

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        // Runs after BaseTest.setUp (TestNG runs the superclass @BeforeMethod first).
        inventory = loginAsStandardUser();
    }

    @Test(description = "TC_PROD_001 - Sort products by Name (A to Z)")
    public void sortByNameAtoZ() {
        inventory.sortBy("az");

        List<String> names = inventory.getProductNames();
        List<String> expected = new ArrayList<>(names);
        expected.sort(Comparator.naturalOrder());

        Assert.assertEquals(names, expected, "Products should be in A-Z order");
        Assert.assertEquals(names.get(0), "Sauce Labs Backpack", "First item A-Z");
    }

    @Test(description = "TC_PROD_002 - Sort products by Price (low to high)", groups = {"smoke"})
    public void sortByPriceLowToHigh() {
        inventory.sortBy("lohi");

        List<Double> prices = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(prices);
        expected.sort(Comparator.naturalOrder());

        Assert.assertEquals(prices, expected, "Prices should be ascending");
        Assert.assertEquals(prices.get(0), 7.99, 0.001, "Cheapest product should be $7.99");
    }

    @Test(description = "TC_PROD_003 - Sort products by Price (high to low)")
    public void sortByPriceHighToLow() {
        inventory.sortBy("hilo");

        List<Double> prices = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(prices);
        expected.sort(Comparator.reverseOrder());

        Assert.assertEquals(prices, expected, "Prices should be descending");
        Assert.assertEquals(prices.get(0), 49.99, 0.001, "Most expensive product should be $49.99");
    }

    @Test(description = "TC_PROD_004 - Open a product detail page and return")
    public void openProductDetailAndReturn() {
        inventory.openProduct(TestData.BACKPACK_NAME);

        ProductDetailPage detail = new ProductDetailPage(driver);
        Assert.assertTrue(detail.isLoaded(), "Product detail page should load");
        Assert.assertEquals(detail.getName(), TestData.BACKPACK_NAME, "Detail name should match");

        detail.backToProducts();
        Assert.assertTrue(inventory.isLoaded(), "Back button should return to the Products page");
    }
}
