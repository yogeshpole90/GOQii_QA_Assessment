package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC002_AddToCartTest extends BaseClass {

    private static final String PRODUCT_NAME = "Sauce Labs Backpack";

    @Test(priority = 1, description = "Verify product is visible on inventory page")
    public void verifyProductVisible() {
        test = extent.createTest("TC002a - Product Visible");
        logger.info("===== TC002a: Product Visible =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(p.getProperty("username"), p.getProperty("password"));

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isProductPresent(PRODUCT_NAME),
                "Product not found: " + PRODUCT_NAME);
        logger.info("Product found: " + PRODUCT_NAME);
    }

    @Test(priority = 2, description = "Verify product is added to cart and cart count updates")
    public void verifyAddToCart() {
        test = extent.createTest("TC002b - Add Product to Cart");
        logger.info("===== TC002b: Add to Cart =====");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(p.getProperty("username"), p.getProperty("password"));

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart(PRODUCT_NAME);

        int cartCount = productsPage.getCartCount();
        logger.info("Cart count after adding product: " + cartCount);
        Assert.assertEquals(cartCount, 1, "Cart count should be 1 after adding one product");
    }
}
