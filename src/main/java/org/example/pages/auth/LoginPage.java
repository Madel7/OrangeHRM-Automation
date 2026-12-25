package org.example.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.pages.BasePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    By username = By.name("username");
    By password = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");
    By loginError = By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']");
    By required = By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");

    public boolean isLoginErrorDisplayed() {
      return isDisplayed(loginError);
    }

    public boolean isRequiredErrorDisplayed() {
       return driver.findElement(required).isDisplayed();
    }

    public LoginPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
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
