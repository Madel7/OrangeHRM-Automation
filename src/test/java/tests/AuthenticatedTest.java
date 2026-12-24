package tests;
import org.example.pages.auth.LoginPage;
import org.testng.annotations.BeforeMethod;


public class AuthenticatedTest extends BaseTest {

    @BeforeMethod
    public void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
    }
}