package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.pages.MenuComponent;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Navigation test case (TC_NAV_001). */
public class NavigationTest extends BaseTest {

    @Test(description = "TC_NAV_001 - Logout returns to the login page", groups = {"smoke"})
    public void logoutReturnsToLogin() {
        loginAsStandardUser();

        new MenuComponent(driver).logout();

        Assert.assertTrue(loginPage.isLoaded(),
                "After logout the login page should be shown again");
    }
}
