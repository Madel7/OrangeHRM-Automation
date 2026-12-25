package tests.auth;

import org.example.pages.auth.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;

public class DashboardTest extends AuthenticatedTest {

    @Test
    public void verifyDashboardDisplayed() {

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        dashboardPage.waitUntilLoaded();

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard page should be displayed"
        );
    }

    @Test
    public void verifyDashboardWidgets() {

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        dashboardPage.waitUntilLoaded();

        Assert.assertTrue(
                dashboardPage.isWidgetDisplayed("Time at Work"),
                "Time at Work widget should be displayed"
        );

        Assert.assertTrue(
                dashboardPage.isWidgetDisplayed("My Actions"),
                "My Actions widget should be displayed"
        );

        Assert.assertTrue(
                dashboardPage.isWidgetDisplayed("Quick Launch"),
                "Quick Launch widget should be displayed"
        );
    }

    @Test
    public void navigateToBuzzPage() {
        DashboardPage dashboardPage =
                new DashboardPage(driver);
        dashboardPage.openBuzzPage();

        dashboardPage.waitForUrl("/buzz/viewBuzz");
    }

}
