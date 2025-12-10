package br.infnet.at.ex4;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "a[href='/login']")
    private WebElement loginLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToLoginPage() {
        loginLink.click();
    }
}