package tests.requests;

import org.example.pages.requests.ClaimAssignPage;
import org.example.pages.requests.ClaimSearchPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;
import utils.JsonReader;

import java.io.IOException;
import java.util.Map;

public class ClaimAssignTest extends AuthenticatedTest {
    ClaimAssignPage caPage;

    @BeforeMethod()
    public void initPage() {
        caPage = new ClaimAssignPage(driver);
        caPage.navigateTo("https://opensource-demo.orangehrmlive.com/web/index.php/claim/assignClaim");
    }

    @DataProvider(name = "validClaims")
    public Object[][] validClaims() throws IOException {
        return JsonReader.read("src/test/resources/testdata/claim-create-valid.json");
    }

    @DataProvider(name = "invalidClaims")
    public Object[][] invalidClaims() throws IOException {
        return JsonReader.read("src/test/resources/testdata/claim-create-invalid.json");
    }

    @Test(description = "Verify that a claim can be created successfully using valid data", dataProvider = "validClaims")
    public void verifyClaimIsCreatedWithValidCases(Map<String, String> data) {
        caPage.createClaim(data);

        Assert.assertTrue(caPage.isClaimCreated(), data.get("tcId"));
    }

    @Test(description = "Verify that cancelling the claim assignment process returns the user to the assigned claims page without creating a claim")
    public void verifyCancelReturnsWithoutCreatingClaim(){
        caPage.checkCancelaction();
        String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/claim/viewAssignClaim";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedUrl);
    }

    @Test(dataProvider = "invalidClaims",
            description = "Verify that invalid claim information is rejected and appropriate validation errors are displayed")
    public void verifyInvalidClaimIsRejected(Map<String, String> data) {
        caPage.submitInvalidClaim(data);

        String[][] fields = {
                {"Employee Name", data.get("employeeError")},
                {"Event", data.get("eventError")},
                {"Currency", data.get("currencyError")}
        };

        for (String[] field : fields) {
            if (!field[1].isEmpty()) {
                String actual = caPage.errorUnder(field[0]);
                Assert.assertTrue(field[1].contains(actual), data.get("tcId") + ": " + actual);
            }
        }

        Assert.assertFalse(driver.getCurrentUrl().contains("/assignClaim/id/"), data.get("tcId"));
    }
}