package tests.people;

import org.example.pages.people.MyInfoPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;

public class MyInfoTest extends AuthenticatedTest {

    @Test(description = "Verify that personal name information can be updated and saved successfully")
    public void updatePersonalName() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.updateName("Toqa", "QA", "Tester");
        Assert.assertTrue(myInfo.isSaved(), "Success message not shown");

        driver.navigate().refresh();
        myInfo.waitForForm();
        Assert.assertEquals(myInfo.getFirstName(), "Toqa");
        Assert.assertEquals(myInfo.getLastName(), "Tester");
    }

    @Test(description = "Verify that the First Name field is required")
    public void firstNameIsRequired() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.clearFirstName();
        Assert.assertEquals(myInfo.getErrorMessage(), "Required");
    }

    @Test(description = "Verify that a valid work email address can be updated successfully")
    public void updateValidWorkEmail() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.openContactDetails();
        myInfo.updateWorkEmail("qa" + System.currentTimeMillis() + "@example.com");
        Assert.assertTrue(myInfo.isSaved());
    }

    @Test(description = "Verify that an invalid work email format displays a validation error")
    public void invalidWorkEmailShowsError() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.openContactDetails();
        myInfo.updateWorkEmail("toqa.com");
        Assert.assertEquals(myInfo.getErrorMessage(), "Expected format: admin@example.com");
    }

    @Test(description = "Verify that the Last Name field is required")
    public void lastNameIsRequired() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.updateName("Toqa", "QA", "");
        Assert.assertEquals(myInfo.getErrorMessage(), "Required");
    }

    @Test(description = "Verify that entering more than 30 characters in the First Name field displays a validation error")
    public void firstNameOver30CharsShowsError() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.updateName("A".repeat(31), "QA", "Tester");
        Assert.assertEquals(myInfo.getErrorMessage(), "Should not exceed 30 characters");
    }

    @Test(description = "Verify that entering letters in the Mobile field displays a validation error")
    public void mobileWithLettersShowsError() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.openContactDetails();
        myInfo.updateMobile("abc123");
        Assert.assertEquals(myInfo.getErrorMessage(), "Allows numbers and only + - / ( )");
    }

    @Test(description = "Verify that an emergency contact can be added successfully")
    public void addEmergencyContact() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        String name = "Contact" + System.currentTimeMillis();
        myInfo.open();
        myInfo.addEmergencyContact(name, "Sister", "01000000000");
        Assert.assertTrue(myInfo.isContactListed(name));
    }

}
