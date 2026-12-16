package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends PageBase {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private final By userNameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");


    public void setUserNameInput(String userName) {
        type(userNameInput, userName);
    }

    public void setPasswordInput(String password) {
        type(passwordInput, password);
    }

    public void clickOnLoginButton() {
        click(loginButton);
    }

    public void login(String userName, String password) {
        setUserNameInput(userName);
        setPasswordInput(password);
        clickOnLoginButton();
    }
}
