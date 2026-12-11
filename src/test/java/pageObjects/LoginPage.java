package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "user-name")
    private WebElement txt_username;

    @FindBy(id = "password")
    private WebElement txt_password;

    @FindBy(id = "login-button")
    private WebElement btn_login;

    @FindBy(css = "[data-test='error']")
    private WebElement lbl_errorMessage;

    public void enterUsername(String username) {
        txt_username.clear();
        txt_username.sendKeys(username);
    }

    public void enterPassword(String password) {
        txt_password.clear();
        txt_password.sendKeys(password);
    }

    public void clickLogin() {
        btn_login.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return lbl_errorMessage.getText();
    }

    public boolean isErrorDisplayed() {
        try {
            return lbl_errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
