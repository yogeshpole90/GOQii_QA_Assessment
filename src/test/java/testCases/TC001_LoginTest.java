package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void verifyValidLogin() {
        test = extent.createTest("TC001 - Valid Login");
        logger.info("===== TC001: Valid Login =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(p.getProperty("username"), p.getProperty("password"));

        ProductsPage productsPage = new ProductsPage(driver);
        String title = productsPage.getPageTitle();

        logger.info("Page title after login: " + title);
        Assert.assertEquals(title, "Products", "Login failed - Products page not displayed");
    }

    @Test(priority = 2, description = "Verify login fails with invalid credentials")
    public void verifyInvalidLogin() {
        test = extent.createTest("TC001b - Invalid Login");
        logger.info("===== TC001b: Invalid Login =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "wrong_password");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not shown for invalid credentials");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Unexpected error message: " + loginPage.getErrorMessage());
    }
}
