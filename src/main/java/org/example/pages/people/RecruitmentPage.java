package org.example.pages.people;

import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RecruitmentPage extends BasePage {

    @FindBy(xpath = "//span[text()='Recruitment']")
    private WebElement recruitmentMenu;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;

    @FindBy(name = "firstName")
    private WebElement firstName;

    @FindBy(name = "lastName")
    private WebElement lastName;

    @FindBy(xpath = "//label[text()='Email']/../following-sibling::div//input")
    private WebElement email;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//h6[text()='Application Stage']")
    private WebElement applicationStage;

    @FindBy(css = ".oxd-input-field-error-message")
    private WebElement fieldError;

    @FindBy(xpath = "//label[text()='Candidate Name']/../following-sibling::div//input")
    private WebElement candidateNameSearch;

    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    private WebElement cancelButton;
    @FindBy(css = "input[type='file']")
    private WebElement resume;

    @FindBy(xpath = "//label[text()='Vacancy']/../following-sibling::div//div[contains(@class,'oxd-select-text')]")
    private WebElement vacancy;

    @FindBy(xpath = "(//div[@role='option'])[2]")
    private WebElement firstVacancy;

    @FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
    private WebElement confirmDelete;

    @FindBy(css = ".oxd-toast--success")
    private WebElement successToast;

    @FindBy(xpath = "//button[normalize-space()='Shortlist']")
    private WebElement shortlistButton;

    @FindBy(xpath = "//p[contains(.,'Status: Shortlisted')]")
    private WebElement shortlistedStatus;



    public RecruitmentPage(WebDriver driver) {
        super(driver);
    }

    private void clickOn(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).sendKeys(text);
    }

    public void openAddCandidate() {
        clickOn(recruitmentMenu);
        clickOn(addButton);
    }

    public void addCandidate(String first, String last, String mail) {
        type(firstName, first);
        type(lastName, last);
        type(email, mail);
        clickOn(saveButton);
    }

    public boolean isCandidateSaved() {
        return wait.until(ExpectedConditions.visibilityOf(applicationStage)).isDisplayed();
    }

    // dynamic locator: the name changes every run, so @FindBy can't be used
    public String getCandidateName(String expected) {
        By name = By.xpath("//p[contains(normalize-space(),'" + expected + "')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(name)).getText();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(fieldError)).getText();
    }

    public void searchCandidate(String name) {
        clickOn(recruitmentMenu);
        type(candidateNameSearch, name);

        By option = By.xpath("//div[@role='option'][contains(.,'" + name + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
        clickOn(saveButton);
    }

    public boolean isCandidateInResults(String name) {
        By row = By.xpath("//div[@class='oxd-table-card'][contains(.,'" + name + "')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(row)).isDisplayed();
    }
    public void fillAndCancel(String first, String last, String mail) {
        type(firstName, first);
        type(lastName, last);
        type(email, mail);
        clickOn(cancelButton);
        wait.until(ExpectedConditions.urlContains("viewCandidates"));
    }

    public boolean isCandidateNotFound(String name) {
        type(candidateNameSearch, name);
        By noRecords = By.xpath("//div[@role='listbox'][contains(.,'No Records Found')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(noRecords)).isDisplayed();
    }


    // the file input is hidden, so send the path without waiting for visibility
    public void uploadResume(String path) {
        wait.until(d -> resume.isEnabled());
        resume.sendKeys(path);
    }

    public void selectFirstVacancy() {
        clickOn(vacancy);
        clickOn(firstVacancy);
    }

    public void deleteCandidate(String name) {
        searchCandidate(name);
        By trash = By.xpath("//div[@class='oxd-table-card'][contains(.,'" + name + "')]//i[contains(@class,'bi-trash')]/..");
        wait.until(ExpectedConditions.elementToBeClickable(trash)).click();
        clickOn(confirmDelete);
        wait.until(ExpectedConditions.visibilityOf(successToast));
    }

    public void shortlist() {
        clickOn(shortlistButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Shortlist Candidate']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("oxd-form-loader")));
        clickOn(saveButton);
    }

    public boolean isShortlisted() {
        return wait.until(ExpectedConditions.visibilityOf(shortlistedStatus)).isDisplayed();
    }
}
