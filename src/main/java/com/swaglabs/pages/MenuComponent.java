package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * The burger (hamburger) side menu that is shared across the logged-in pages.
 * Kept as its own component because it is not tied to a single page.
 */
public class MenuComponent extends BasePage {

    private final By burgerButton = By.id("react-burger-menu-btn");
    private final By logoutLink   = By.id("logout_sidebar_link");

    public MenuComponent(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        click(burgerButton);
        click(logoutLink);
    }
}
