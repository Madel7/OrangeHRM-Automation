package tests.auth;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.example.pages.auth.LoginPage;
import tests.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
}
