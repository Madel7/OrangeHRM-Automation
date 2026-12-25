package org.example.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.pages.BasePage;

public class LoginPage extends BasePage {

    By username = By.name("username");
    By password = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");
    By loginError = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
    By required = By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");

    public boolean isLoginErrorDisplayed() {
       return driver.findElement(loginError).isDisplayed();
    }

    public boolean isRequiredErrorDisplayed() {
       return driver.findElement(required).isDisplayed();
    }

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        driver.findElement(this.username).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(this.password).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
