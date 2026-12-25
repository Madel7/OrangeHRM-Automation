package tests.people;

import org.example.pages.people.MyInfoPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;

public class MyInfoTest extends AuthenticatedTest {

    @Test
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

    @Test
    public void firstNameIsRequired() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.clearFirstName();
        Assert.assertEquals(myInfo.getErrorMessage(), "Required");
    }
    @Test
    public void updateValidWorkEmail() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.openContactDetails();
        myInfo.updateWorkEmail("qa" + System.currentTimeMillis() + "@example.com");
        Assert.assertTrue(myInfo.isSaved());
    }

    @Test
    public void invalidWorkEmailShowsError() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.openContactDetails();
        myInfo.updateWorkEmail("toqa.com");
        Assert.assertEquals(myInfo.getErrorMessage(), "Expected format: admin@example.com");
    }
    @Test
    public void lastNameIsRequired() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.updateName("Toqa", "QA", "");
        Assert.assertEquals(myInfo.getErrorMessage(), "Required");
    }

    @Test
    public void firstNameOver30CharsShowsError() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.updateName("A".repeat(31), "QA", "Tester");
        Assert.assertEquals(myInfo.getErrorMessage(), "Should not exceed 30 characters");
    }
    @Test
    public void mobileWithLettersShowsError() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        myInfo.open();
        myInfo.openContactDetails();
        myInfo.updateMobile("abc123");
        Assert.assertEquals(myInfo.getErrorMessage(), "Allows numbers and only + - / ( )");
    }

    @Test
    public void addEmergencyContact() {
        MyInfoPage myInfo = new MyInfoPage(driver);
        String name = "Contact" + System.currentTimeMillis();
        myInfo.open();
        myInfo.addEmergencyContact(name, "Sister", "01000000000");
        Assert.assertTrue(myInfo.isContactListed(name));
    }

}