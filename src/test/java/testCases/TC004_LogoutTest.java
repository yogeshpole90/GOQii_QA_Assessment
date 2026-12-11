package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.MenuPage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC004_LogoutTest extends BaseClass {

    @Test(description = "Verify user can logout successfully and is redirected to login page")
    public void verifyLogout() throws InterruptedException {
        test = extent.createTest("TC004 - Logout");
        logger.info("===== TC004: Logout =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(p.getProperty("username"), p.getProperty("password"));

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getPageTitle(), "Products", "Not on Products page before logout");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.logout();

        String currentUrl = driver.getCurrentUrl();
        logger.info("URL after logout: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("saucedemo.com"), "Not redirected to login page after logout");
        Assert.assertTrue(new LoginPage(driver).isErrorDisplayed() == false,
                "Unexpected error on login page after logout");
    }
}
