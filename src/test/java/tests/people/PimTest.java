package tests.people;

import org.example.pages.people.PimPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.BaseTest;
import org.example.pages.auth.LoginPage;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;
import org.example.pages.people.PIMPersonalDetailsPage;

public class PimTest extends BaseTest {

    //new id every run , used by all the tests
    String id = "" + System.currentTimeMillis() % 100000;


    //    //login before every test
    @BeforeMethod
    public void loginAsAdmin() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        //wait until we are inside the site
        driver.findElement(By.className("oxd-userdropdown-name"));
    }


    //Adding employee without login details
    @Test(description = "Verify that an employee can be added successfully without login credentials")
    public void addemployee(){
        PimPage pimPage = new PimPage(driver);
        String path = System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\photo.jpg";

        pimPage.open();
//        pause();
        pimPage.clickAdd();
//        pause();
        pimPage.uploadPhoto(path);
//        pause();
        pimPage.enterEmployeeInfo("Peter" + id,"Tarek","Hany",id);
//        pause();
        pimPage.clickSave();

        PIMPersonalDetailsPage details = new PIMPersonalDetailsPage(driver);
        details.waitForForm();
//        pause();
        details.enterIds(id,"36ASD6");
//        pause();
        details.enterDates("2030-15-05", "2000-20-03");
//        pause();
        details.selectNationality("Egyptian");
//        pause();
        details.selectMaritalStatus("Single");
//        pause();
        details.selectGender("Female");
//        pause();
        details.clickSave();

        Assert.assertTrue(details.isSaved());
    }


    //Adding employee with login details
    @Test(description = "Verify that an employee can be added successfully with login credentials")
    public void addEmployeeWithLoginDetails() {
        PimPage pimPage = new PimPage(driver);

        pimPage.open();
        pimPage.clickAdd();
        pimPage.enterEmployeeInfo("khaled","Tarek","sherif",id + "1");
        pimPage.enableLoginDetails();
        pimPage.enterLoginDetails("user" + id , "Test@1234", "Test@1234");
        pimPage.clickSave();
        Assert.assertTrue(pimPage.isSaved());
    }


    //Missing first & last names fields
    @Test(description = "Verify that validation errors are displayed when First Name and Last Name are missing")
    public void missingNamesShowRequired() {
        PimPage pimPage = new PimPage(driver);

        pimPage.open();
        pimPage.clickAdd();
        pimPage.clickSave();

        int errors = driver.findElements(By.xpath("//span[text()='Required']")).size();
        Assert.assertEquals(errors, 2);
    }


    //Using the same id again
    @Test(description = "Verify that adding an employee with an existing Employee ID displays a duplicate ID error", dependsOnMethods = "addemployee")
    public void duplicateIdShowsError() {
        PimPage pimPage = new PimPage(driver);

        pimPage.open();
        pimPage.clickAdd();
        pimPage.enterEmployeeInfo("Sara","","Ali",id);

        Assert.assertTrue(pimPage.isDuplicateErrorShown());
    }


    //Search by name
    @Test(description = "Verify that an existing employee can be found by searching with their name", dependsOnMethods = "addemployee")
    public void searchEmployeeByName() {
        PimPage pimPage = new PimPage(driver);

        pimPage.open();
//        pause();
        pimPage.searchByName("Peter" + id);
//        pause();

        Assert.assertTrue(pimPage.isListed("Peter" + id));
    }


    //Search and edit the employee we added
    @Test(description = "Verify that an existing employee's information can be updated successfully", dependsOnMethods = "addemployee")
    public void editEmployee() {
        PimPage pimPage = new PimPage(driver);

        pimPage.open();
//        pause();
        pimPage.searchByName("Peter" + id);
//        pause();
        pimPage.clickEdit("Peter" + id);

        PIMPersonalDetailsPage details = new PIMPersonalDetailsPage(driver);
        details.waitForForm();
        details.enterIds(id,"NEW123");
        details.clickSave();

        Assert.assertTrue(details.isSaved());
    }


    //Delete it at the end
    @Test(description = "Verify that an existing employee can be deleted successfully", dependsOnMethods = {"searchEmployeeByName", "editEmployee", "duplicateIdShowsError"})
    public void deleteEmployee() {
        PimPage pimPage = new PimPage(driver);

        pimPage.open();
//        pause();
        pimPage.searchByName("Peter" + id);
//        pause();
        pimPage.deleteEmployee("Peter" + id);

        Assert.assertTrue(pimPage.isDeleted());
    }

//    private void pause() {
//        try {
//            Thread.sleep(2000); // 2 seconds
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//    }
}