package org.example.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.pages.BasePage;

public class LoginPage extends BasePage {

    By username = By.name("username");
    By password = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String user, String pass) {
        sendKeys(username, user);
        sendKeys(password, pass);
        click(loginButton);
    }
}
