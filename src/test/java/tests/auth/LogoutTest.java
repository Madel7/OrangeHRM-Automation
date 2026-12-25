package tests.auth;

import org.example.pages.auth.DashboardPage;
import tests.AuthenticatedTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends AuthenticatedTest {

    @Test(description = "Verify that logout functionality works correctly and return the user to the login page")
    public void verifyLogout() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
