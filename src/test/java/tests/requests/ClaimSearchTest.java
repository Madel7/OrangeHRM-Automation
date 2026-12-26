package tests.requests;

import org.example.pages.requests.ClaimSearchPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;
import tests.BaseTest;
import utils.JsonReader;

import java.io.IOException;
import java.util.Map;

public class ClaimSearchTest extends AuthenticatedTest {
    ClaimSearchPage csPage;

    @BeforeMethod()
    public void initPage() {
        csPage = new ClaimSearchPage(driver);
        csPage.navigateTo("https://opensource-demo.orangehrmlive.com/web/index.php/claim/viewAssignClaim");
    }

    @DataProvider(name = "validSearch")
    public Object[][] validSearch() {
        try {
            Object[][] data = JsonReader.read("src/test/resources/testdata/search-valid.json");
            System.out.println("Data rows: " + data.length);
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @DataProvider(name = "invalidSearch")
    public Object[][] invalidSearch() {
        try {
            Object[][] data = JsonReader.read("src/test/resources/testdata/search-invalid.json");
            System.out.println("Data rows: " + data.length);
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    @Test(description = "Verify that searching with valid criteria returns matching claim records", dataProvider = "validSearch")
    public void verifySearchReturnsMatchingResultsWithValidCriteria(Map<String, String> data) {
        csPage.enterValidData(
                data.get("employeeName"),
                data.get("referenceId"),
                data.get("eventName"),
                data.get("status"),
                data.get("fromDate"),
                data.get("toDate"),
                data.get("include"));

        csPage.searchWithDefault();

        Assert.assertTrue(csPage.checkSearchResluts(), data.get("tcId"));
    }


    @Test(description = "Verify that searching with default criteria displays all current employees' claims")
    public void verifySearchWithDefaultCriteriaListsAllCurrentEmployeesClaims(){

        csPage.searchWithDefault();
        Assert.assertTrue(csPage.checkSearchResluts());

    }

    @Test(description = "Verify that the Reset button clears all entered search criteria")
    public void verifyResetAction() {
        csPage.fillForReset();
        Assert.assertTrue(csPage.areFieldsFilled(), "Fields were not filled");

        csPage.resetBtnAction();
        Assert.assertTrue(csPage.areFieldsCleared(), "Reset did not clear the fields");
    }

    @Test(description = "Verify that clicking View Details opens the selected claim's details page")
    public void verifyViewDetailsOpensTheSelectedClaim(){
        csPage.showRecordDetails();
        String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/claim/submitClaim/id/3";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedUrl);
    }



    @Test(description = "Verify that invalid search criteria display the expected validation errors", dataProvider = "invalidSearch")
    public void verifyInvalidCases(Map<String, String> data){
        csPage.enterInvalidData(data);

        Assert.assertEquals(csPage.errorUnder(data.get("errorField")), data.get("expected"), data.get("tcId"));

    }
}