package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MenuPage extends BasePage {

    public MenuPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "react-burger-menu-btn")
    private WebElement btn_menu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement lnk_logout;

    public void openMenu() {
        btn_menu.click();
    }

    public void clickLogout() throws InterruptedException {
        Thread.sleep(500);
        lnk_logout.click();
    }

    public void logout() throws InterruptedException {
        openMenu();
        clickLogout();
    }
}
