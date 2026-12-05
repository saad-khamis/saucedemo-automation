package com.swaglabs.base;

import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.util.Locale;

/**
 * Opens a fresh browser before every test and closes it after, so no test
 * leaks state into the next one. Also exposes a couple of shared helpers.
 */
public class BaseTest {

    static {
        // Selenium builds the driver's "--port=%d" argument with String.format, which uses
        // the JVM's FORMAT locale. On a machine whose Windows regional format uses
        // Arabic-Indic digits (e.g. ar_EG) that yields "--port=٩٦٠٥";
        // chromedriver answers "Invalid port. Exiting..." and quits within ~200 ms, so every
        // test dies with "Driver server process died prematurely". Pinning the FORMAT locale
        // to a Latin-digit one keeps the generated argument ASCII. Harmless elsewhere.
        Locale.setDefault(Locale.Category.FORMAT, Locale.US);
    }

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser", "headless"})
    public void setUp(@Optional("chrome") String browser,
                      @Optional("false") String headless) {

        // Selenium Manager (built into Selenium 4.6+) downloads the driver automatically.
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(headless)) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        // Explicit waits only (in BasePage). No implicit wait, to avoid mixing the two.

        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Shortcut used by every test that needs to start from a logged-in state. */
    protected InventoryPage loginAsStandardUser() {
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
        return new InventoryPage(driver);
    }
}
