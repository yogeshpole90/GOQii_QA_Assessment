package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.LoginPage;
import pageObjects.MenuPage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC005_EndToEndFlowTest extends BaseClass {

    private static final String PRODUCT_NAME = "Sauce Labs Backpack";

    @Test(description = "End-to-End: Login > Add Product to Cart > Verify Cart > Logout")
    public void verifyEndToEndFlow() throws InterruptedException {
        test = extent.createTest("TC005 - End-to-End Flow");
        logger.info("===== TC005: End-to-End Flow =====");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(p.getProperty("username"), p.getProperty("password"));
        logger.info("Step 1 - Login successful");

        // Step 2: Verify Products page
        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getPageTitle(), "Products", "Products page not loaded");
        logger.info("Step 2 - Products page verified");

        // Step 3: Add product to cart
        Assert.assertTrue(productsPage.isProductPresent(PRODUCT_NAME), "Product not found: " + PRODUCT_NAME);
        productsPage.addProductToCart(PRODUCT_NAME);
        Assert.assertEquals(productsPage.getCartCount(), 1, "Cart count mismatch after adding product");
        logger.info("Step 3 - Product added to cart: " + PRODUCT_NAME);

        // Step 4: Verify cart
        productsPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart", "Cart page not displayed");
        Assert.assertTrue(cartPage.isProductInCart(PRODUCT_NAME), "Product missing from cart");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart item count mismatch");
        logger.info("Step 4 - Cart verified");

        // Step 5: Logout
        MenuPage menuPage = new MenuPage(driver);
        menuPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "Logout redirect failed");
        logger.info("Step 5 - Logout successful");

        logger.info("TC005 PASSED - End-to-End flow completed successfully");
    }
}
