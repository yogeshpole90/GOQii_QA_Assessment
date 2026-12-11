package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(className = "title")
    private WebElement lbl_pageTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> lst_cartItemNames;

    @FindBy(className = "cart_item")
    private List<WebElement> lst_cartItems;

    @FindBy(id = "continue-shopping")
    private WebElement btn_continueShopping;

    public String getPageTitle() {
        return lbl_pageTitle.getText();
    }

    public boolean isProductInCart(String productName) {
        return lst_cartItemNames.stream()
                .anyMatch(item -> item.getText().equalsIgnoreCase(productName));
    }

    public int getCartItemCount() {
        return lst_cartItems.size();
    }
}
