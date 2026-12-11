package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.LoginPage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC003_CartVerificationTest extends BaseClass {

    private static final String PRODUCT_NAME = "Sauce Labs Backpack";

    @Test(description = "Verify cart page shows the correct product after adding to cart")
    public void verifyCartContents() {
        test = extent.createTest("TC003 - Cart Verification");
        logger.info("===== TC003: Cart Verification =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(p.getProperty("username"), p.getProperty("password"));

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart(PRODUCT_NAME);
        productsPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart", "Cart page not displayed");
        Assert.assertTrue(cartPage.isProductInCart(PRODUCT_NAME),
                "Product not found in cart: " + PRODUCT_NAME);
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should contain exactly 1 item");

        logger.info("Cart verified - Product present: " + PRODUCT_NAME);
    }
}
