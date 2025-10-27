package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitHelper;

public class LoginPage extends BasePage {
    private WaitHelper waitHelper;

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    public void openLoginPage() {
        open();
    }

    public void clickLoginButton() {
        waitHelper.waitForClickable(loginButton).click();
    }

    public void enterUsername(String username) {
        waitHelper.waitForVisibility(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        waitHelper.waitForVisibility(passwordField).sendKeys(password);
    }
}