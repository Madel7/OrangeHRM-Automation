package tests.requests;

import org.example.pages.requests.AssignLeavePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;
import utils.JsonReader;

import java.io.IOException;
import java.util.Map;

public class AssignLeaveTest extends AuthenticatedTest {

    AssignLeavePage alPage;

    @BeforeMethod
    public void initPage() {
        alPage = new AssignLeavePage(driver);
        alPage.navigateTo("https://opensource-demo.orangehrmlive.com/web/index.php/leave/assignLeave");
    }

    @DataProvider(name = "validLeaveData")
    public Object[][] validLeaveData() throws IOException {
        return JsonReader.read("src/test/resources/testdata/assign-leave-valid.json");
    }

    @DataProvider(name = "invalidLeaveData")
    public Object[][] invalidLeaveData() throws IOException {
        return JsonReader.read("src/test/resources/testdata/assign-leave-invalid.json");
    }

    @Test(dataProvider = "validLeaveData")
    public void verifyLeaveIsCreatedWithValidCases(Map<String, String> data) {
        alPage.createLeave(data);
        Assert.assertTrue(alPage.isLeaveCreated());
    }

    @Test(dataProvider = "invalidLeaveData")
    public void verifyLeaveIsNotCreatedWithInvalidCases(Map<String, String> data) {
        alPage.createLeave(data);
        Assert.assertEquals(alPage.getFieldError("Employee Name"), data.get("employeeError"));
        Assert.assertEquals(alPage.getFieldError("Leave Type"), data.get("leaveTypeError"));
        Assert.assertEquals(alPage.getFieldError("From Date"), data.get("fromDateError"));
        Assert.assertEquals(alPage.getFieldError("To Date"), data.get("toDateError"));
        Assert.assertEquals(alPage.getFieldError("To"), data.get("timeError"));
        Assert.assertEquals(alPage.getFieldError("Comments"), data.get("commentError"));
    }
@Test
    public void verifyLeaveIsNOTSavedAfterPressingCancelInTheConfirmDialog(){
    alPage.checkCancelAction();
    Assert.assertTrue(alPage.areFieldsFilled());
}
}

