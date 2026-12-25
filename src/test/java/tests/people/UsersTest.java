package tests.people;

import org.example.pages.auth.LoginPage;
import org.example.pages.people.PimPage;
import org.example.pages.people.UsersPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.BaseTest;

import java.time.Duration;

public class UsersTest extends BaseTest {

    //new id every run
    String id = "" + System.currentTimeMillis() % 100000;


    //login before every test
    @BeforeMethod
    public void loginAsAdmin() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        //wait until we are inside the site
        driver.findElement(By.className("oxd-userdropdown-name"));
    }


    //Adding a valid user
    @Test
    public void addValidUser() {
        //the user needs an employee , so we add one first
        PimPage pimPage = new PimPage(driver);
        pimPage.open();
        pimPage.clickAdd();
        pimPage.enterEmployeeInfo("Auto" + id,"","Test",id);
        pimPage.clickSave();
        Assert.assertTrue(pimPage.isSaved());

        UsersPage usersPage = new UsersPage(driver);
        usersPage.open();
        usersPage.clickAdd();
        usersPage.addUser("ESS", "Auto" + id, "Enabled", "user" + id, "Test@1234", "Test@1234");
        usersPage.clickSave();

        Assert.assertTrue(usersPage.isSaved());
    }


    //Search for the user we added
    @Test(dependsOnMethods = "addValidUser")
    public void searchUser() {
        UsersPage usersPage = new UsersPage(driver);

        usersPage.open();
        usersPage.searchByUsername("user" + id);

        Assert.assertTrue(usersPage.isListed("user" + id));
    }


    //Saving an empty form
    @Test
    public void emptyFormShowsRequired() {
        UsersPage usersPage = new UsersPage(driver);

        usersPage.open();
        usersPage.clickAdd();
        usersPage.clickSave();

        Assert.assertFalse(driver.findElements(By.xpath("//span[text()='Required']")).isEmpty());
    }


    //Using an existing username
    @Test
    public void duplicateUsernameShowsError() {
        UsersPage usersPage = new UsersPage(driver);

        usersPage.open();
        usersPage.clickAdd();
        usersPage.enterUsername("Admin");

        Assert.assertTrue(usersPage.isDuplicateErrorShown());
    }


    //Two different passwords
    @Test
    public void passwordMismatchShowsError() {
        UsersPage usersPage = new UsersPage(driver);

        usersPage.open();
        usersPage.clickAdd();
        usersPage.enterPasswords("Test@1234", "Test@9999");

        Assert.assertTrue(usersPage.isMismatchErrorShown());
    }


    //Delete the user at the end
    @Test(dependsOnMethods = "searchUser")
    public void deleteUser() {
        UsersPage usersPage = new UsersPage(driver);

        usersPage.open();
        usersPage.searchByUsername("user" + id);
        usersPage.deleteUser("user" + id);

        Assert.assertTrue(usersPage.isDeleted());
    }
}