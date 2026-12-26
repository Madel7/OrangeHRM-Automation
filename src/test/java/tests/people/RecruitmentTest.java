package tests.people;

import org.example.pages.people.RecruitmentPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;
import utils.JsonReader;

import java.nio.file.Files;
import java.io.IOException;
import java.util.Map;

public class RecruitmentTest extends AuthenticatedTest {

    @Test(description = "Verify that a candidate can be added successfully with valid information")
    public void addValidCandidate() {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        String last = "Auto" + System.currentTimeMillis();

        recruitment.openAddCandidate();
        recruitment.addCandidate("Sara", last, "sara@example.com");

        Assert.assertTrue(recruitment.isCandidateSaved());
        Assert.assertTrue(recruitment.getCandidateName(last).contains(last));
    }

    @DataProvider(name = "invalidCandidates")
    public Object[][] invalidCandidates() throws IOException {
        return JsonReader.read("src/test/resources/testdata/invalidCandidates.json");
    }

    @Test(description = "Verify that invalid candidate information displays the expected validation error", dataProvider = "invalidCandidates")
    public void invalidCandidateShowsError(Map<String, String> data) {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        recruitment.openAddCandidate();
        recruitment.addCandidate(data.get("firstName"), data.get("lastName"), data.get("email"));

        Assert.assertEquals(recruitment.getErrorMessage(), data.get("error"));
    }

    @Test(description = "Verify that an existing candidate can be found using the candidate search")
    public void searchForAddedCandidate() {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        String last = "Auto" + System.currentTimeMillis();

        recruitment.openAddCandidate();
        recruitment.addCandidate("Sara", last, "sara@example.com");
        Assert.assertTrue(recruitment.isCandidateSaved());

        recruitment.searchCandidate(last);
        Assert.assertTrue(recruitment.isCandidateInResults(last));
    }

    @Test(description = "Verify that cancelling the candidate creation process does not save the candidate")
    public void cancelDoesNotSaveCandidate() {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        String last = "Cancel" + System.currentTimeMillis();

        recruitment.openAddCandidate();
        recruitment.fillAndCancel("Sara", last, "sara@example.com");

        Assert.assertTrue(recruitment.isCandidateNotFound(last), "Candidate was saved");
    }

    @Test(description = "Verify that a candidate can be added successfully with a valid PDF resume")
    public void uploadValidResume() throws IOException {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        String cv = Files.createTempFile("cv", ".pdf").toString();
        recruitment.openAddCandidate();
        recruitment.uploadResume(cv);
        recruitment.addCandidate("Sara", "Cv" + System.currentTimeMillis(), "sara@example.com");
        Assert.assertTrue(recruitment.isCandidateSaved());
    }

    @Test(description = "Verify that uploading an unsupported resume file type displays a validation error")
    public void invalidResumeTypeShowsError() throws IOException {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        String image = Files.createTempFile("cv", ".png").toString();
        Files.writeString(java.nio.file.Path.of(image), "dummy content");
        recruitment.openAddCandidate();
        recruitment.uploadResume(image);
        Assert.assertEquals(recruitment.getErrorMessage(), "File type not allowed");
    }

    @Test(description = "Verify that an existing candidate can be deleted successfully")
    public void deleteCandidate() {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        String last = "Delete" + System.currentTimeMillis();
        recruitment.openAddCandidate();
        recruitment.addCandidate("Sara", last, "sara@example.com");
        Assert.assertTrue(recruitment.isCandidateSaved());

        recruitment.deleteCandidate(last);
        driver.navigate().refresh();
        Assert.assertTrue(recruitment.isCandidateNotFound(last));
    }

    @Test(description = "Verify that a candidate can be successfully shortlisted")
    public void shortlistCandidate() {
        RecruitmentPage recruitment = new RecruitmentPage(driver);
        recruitment.openAddCandidate();
        recruitment.selectFirstVacancy();
        recruitment.addCandidate("Sara", "Short" + System.currentTimeMillis(), "sara@example.com");
        Assert.assertTrue(recruitment.isCandidateSaved());

        recruitment.shortlist();
        Assert.assertTrue(recruitment.isShortlisted());
    }
}