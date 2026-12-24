package tests;

import org.testng.annotations.BeforeMethod;
import org.example.pages.auth.LoginPage;

public class AuthenticatedTest extends BaseTest {

    @BeforeMethod
    public void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
    }
}