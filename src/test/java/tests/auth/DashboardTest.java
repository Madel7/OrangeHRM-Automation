package tests.auth;

import org.example.pages.auth.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;

public class DashboardTest extends AuthenticatedTest {

    @Test(description = "Verify that the Dashboard page is displayed successfully after login")
    public void verifyDashboardDisplayed() {

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        dashboardPage.waitUntilLoaded();

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard page should be displayed"
        );
    }

    @Test(description = "Verify that all expected widgets are displayed on the Dashboard")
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

    @Test(description = "Verify that the user can navigate from the Dashboard to the Buzz page")
    public void navigateToBuzzPage() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.openBuzzPage();
        dashboardPage.waitForUrl("/buzz/viewBuzz");
    }

}