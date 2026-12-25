package tests.auth;

import org.example.pages.auth.DashboardPage;
import tests.AuthenticatedTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends AuthenticatedTest {

    @Test
    public void verifyLogout() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
