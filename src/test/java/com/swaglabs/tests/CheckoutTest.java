package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.base.TestData;
import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.CheckoutCompletePage;
import com.swaglabs.pages.CheckoutStepOnePage;
import com.swaglabs.pages.CheckoutStepTwoPage;
import com.swaglabs.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/** Checkout test cases (TC_CHK_001 .. TC_CHK_004). */
public class CheckoutTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginAddItemAndStartCheckout() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart(TestData.BACKPACK_ID);
        inventory.goToCart();
        new CartPage(driver).checkout();
        // Now on Checkout: Your Information page.
    }

    @Test(description = "TC_CHK_001 - Enter valid checkout information", groups = {"smoke"})
    public void validCheckoutInformation() {
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.enterInfo(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.ZIP_CODE);
        stepOne.clickContinue();

        Assert.assertTrue(new CheckoutStepTwoPage(driver).isLoaded(),
                "Should move to the Checkout Overview page");
    }

    @Test(description = "TC_CHK_002 - Complete the order", groups = {"smoke"})
    public void completeOrder() {
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.enterInfo(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.ZIP_CODE);
        stepOne.clickContinue();

        new CheckoutStepTwoPage(driver).finish();

        CheckoutCompletePage complete = new CheckoutCompletePage(driver);
        Assert.assertTrue(complete.isLoaded(), "Should reach the Checkout Complete page");
        Assert.assertEquals(complete.getConfirmationMessage(), "Thank you for your order!",
                "Confirmation message should be shown");
    }

    @Test(description = "TC_CHK_003 - Empty First Name is rejected", groups = {"smoke"})
    public void emptyFirstNameShowsError() {
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.enterInfo("", TestData.LAST_NAME, TestData.ZIP_CODE);
        stepOne.clickContinue();

        Assert.assertEquals(stepOne.getErrorMessage(), "Error: First Name is required",
                "Validation error should appear and block checkout");
    }

    @Test(description = "TC_CHK_004 - Total equals item total plus tax", groups = {"smoke"})
    public void totalEqualsItemTotalPlusTax() {
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.enterInfo(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.ZIP_CODE);
        stepOne.clickContinue();

        CheckoutStepTwoPage overview = new CheckoutStepTwoPage(driver);
        double expectedTotal = overview.getItemTotal() + overview.getTax();

        Assert.assertEquals(overview.getTotal(), expectedTotal, 0.001,
                "Displayed Total should equal item total + tax");
    }
}
