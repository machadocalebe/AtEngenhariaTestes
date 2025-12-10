package br.infnet.at.ex4;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // Login Form Elements
    @FindBy(css = "[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "[data-qa='login-button']")
    private WebElement loginBtn;

    // Signup Form Elements
    @FindBy(css = "[data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(css = "[data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(css = "[data-qa='signup-button']")
    private WebElement signupBtn;

    // Error Messages
    @FindBy(css = "form[action='/login'] p")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        loginEmailInput.sendKeys(email);
        loginPasswordInput.sendKeys(password);
        loginBtn.click();
    }

    public void startSignup(String name, String email) {
        signupNameInput.sendKeys(name);
        signupEmailInput.sendKeys(email);
        signupBtn.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}