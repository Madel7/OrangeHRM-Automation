package tests.auth;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.example.pages.auth.LoginPage;
import tests.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void invalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "123");
        Assert.assertTrue(loginPage.isLoginErrorDisplayed());
    }

    @Test
    public void invalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("M", "admin123");
        Assert.assertTrue(loginPage.isLoginErrorDisplayed());
    }

    @Test
    public void emptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        Assert.assertTrue(loginPage.isRequiredErrorDisplayed());
    }

    @Test
    public void emptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "admin123");
        Assert.assertTrue(loginPage.isRequiredErrorDisplayed());
    }

    @Test
    public void emptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "");
        Assert.assertTrue(loginPage.isRequiredErrorDisplayed());
    }

    @Test
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
}

