package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(className = "title")
    private WebElement lbl_pageTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> lst_productNames;

    @FindBy(className = "inventory_item")
    private List<WebElement> lst_allProducts;

    @FindBy(id = "shopping_cart_container")
    private WebElement btn_cart;

    @FindBy(className = "shopping_cart_badge")
    private WebElement lbl_cartBadge;

    public String getPageTitle() {
        return lbl_pageTitle.getText();
    }

    public boolean isProductPresent(String productName) {
        return lst_productNames.stream()
                .anyMatch(p -> p.getText().equalsIgnoreCase(productName));
    }

    public void addProductToCart(String productName) {
        for (WebElement item : lst_allProducts) {
            WebElement name = item.findElement(org.openqa.selenium.By.className("inventory_item_name"));
            if (name.getText().equalsIgnoreCase(productName)) {
                WebElement addBtn = item.findElement(org.openqa.selenium.By.tagName("button"));
                addBtn.click();
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    public void goToCart() {
        btn_cart.click();
    }

    public int getCartCount() {
        try {
            return Integer.parseInt(lbl_cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }
}
