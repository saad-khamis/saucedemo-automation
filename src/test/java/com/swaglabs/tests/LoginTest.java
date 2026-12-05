package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.base.TestData;
import com.swaglabs.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Authentication test cases (TC_LOGIN_001 .. TC_LOGIN_005). */
public class LoginTest extends BaseTest {

    @Test(description = "TC_LOGIN_001 - Valid login", groups = {"smoke"})
    public void validLogin() {
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);

        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertTrue(inventory.isLoaded(),
                "User should land on the Products page after a valid login");
    }

    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return new Object[][] {
            // username, password, expected error message
            { "standard_user", "wrong_pass",                                  // TC_LOGIN_002
              "Epic sadface: Username and password do not match any user in this service" },
            { "", "secret_sauce",                                             // TC_LOGIN_003
              "Epic sadface: Username is required" },
            { "standard_user", "",                                           // TC_LOGIN_004
              "Epic sadface: Password is required" },
            { "locked_out_user", "secret_sauce",                             // TC_LOGIN_005
              "Epic sadface: Sorry, this user has been locked out." }
        };
    }

    @Test(dataProvider = "invalidLogins",
          description = "TC_LOGIN_002..005 - Invalid login scenarios",
          groups = {"smoke"})
    public void invalidLogin(String username, String password, String expectedError) {
        loginPage.login(username, password);
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                "Wrong error message for user='" + username + "'");
    }
}
