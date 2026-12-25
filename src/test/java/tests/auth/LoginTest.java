package tests.auth;

import org.example.pages.auth.DashboardPage;
import org.example.pages.people.UsersPage;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.example.pages.auth.LoginPage;
import tests.BaseTest;

public class LoginTest extends BaseTest {

    private String username;
    private String password = "Test@123";

    @Test(description = "Verify that login fails when an incorrect password is entered")
    public void invalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "123");
        Assert.assertTrue(loginPage.isLoginErrorDisplayed());
    }

    @Test(description = "Verify that login fails when an incorrect username is entered")
    public void invalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("M", "admin123");
        Assert.assertTrue(loginPage.isLoginErrorDisplayed());
    }

    @Test(description = "Verify that required field validation is displayed when both username and password are empty")
    public void emptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        Assert.assertTrue(loginPage.isRequiredErrorDisplayed());
    }

    @Test(description = "Verify that required field validation is displayed when the username is empty")
    public void emptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "admin123");
        Assert.assertTrue(loginPage.isRequiredErrorDisplayed());
    }

    @Test(description = "Verify that required field validation is displayed when the password is empty")
    public void emptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "");
        Assert.assertTrue(loginPage.isRequiredErrorDisplayed());
    }

    @Test(description = "Verify that an admin can successfully log in using valid credentials")
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test(priority = 0, description = "Verify that a newly created ESS user can successfully log in with valid credentials")
    public void userLoginAfterCreation() {
        LoginPage loginPage = new LoginPage(driver);
        username = "Mohamed" + System.currentTimeMillis();
        password = "Test@123";

        //Admin Login
        loginPage.login("Admin", "admin123");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));

        DashboardPage dashboardPage = new DashboardPage(driver);
        UsersPage usersPage = new UsersPage(driver);

        //Create User
        usersPage.open();
        usersPage.clickAdd();

        usersPage.addUser("ESS", "Radha  Gupta", "Enabled", username, password, password);

        usersPage.clickSave();
        Assert.assertTrue(usersPage.isSaved());

        // Admin Logout
        dashboardPage.logout();

        // Login with New User
        loginPage.login(username, password);
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        Assert.assertEquals(dashboardPage.CompareName(), "Radha Gupta");
        System.out.println(dashboardPage.CompareName());
    }

    @Test(dependsOnMethods = "userLoginAfterCreation",
            description = "Verify that a deleted user cannot log in using previously valid credentials")
    public void deleteUserAndVerifyLoginFailure() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        UsersPage usersPage = new UsersPage(driver);

        //Delete User
        usersPage.open();
        usersPage.searchByUsername(username);

        Assert.assertTrue(usersPage.isListed(username));

        usersPage.deleteUser(username);
        Assert.assertTrue(usersPage.isDeleted());

        //Admin Logout
        dashboardPage.logout();

        //Try Login with Deleted User
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.isLoginErrorDisplayed());
    }

}
