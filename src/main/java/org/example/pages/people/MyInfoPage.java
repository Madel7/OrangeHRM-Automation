package org.example.pages.people;

import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MyInfoPage extends BasePage {

    @FindBy(xpath = "//span[text()='My Info']")
    private WebElement myInfoMenu;

    @FindBy(className = "oxd-form-loader")
    private List<WebElement> loaders;

    @FindBy(name = "firstName")
    private WebElement firstName;

    @FindBy(name = "middleName")
    private WebElement middleName;

    @FindBy(name = "lastName")
    private WebElement lastName;

    @FindBy(xpath = "(//button[@type='submit'])[1]")
    private WebElement saveButton;

    @FindBy(css = ".oxd-toast--success")
    private WebElement successToast;

    @FindBy(css = ".oxd-input-field-error-message")
    private WebElement fieldError;
    @FindBy(xpath = "//a[text()='Contact Details']")
    private WebElement contactDetailsTab;

    @FindBy(xpath = "//label[text()='Work Email']/../following-sibling::div//input")
    private WebElement workEmail;
    @FindBy(xpath = "//label[text()='Mobile']/../following-sibling::div//input")
    private WebElement mobile;

    @FindBy(xpath = "//a[text()='Emergency Contacts']")
    private WebElement emergencyTab;

    @FindBy(xpath = "(//button[normalize-space()='Add'])[1]")
    private WebElement addContactButton;

    @FindBy(xpath = "//label[text()='Name']/../following-sibling::div//input")
    private WebElement contactName;

    @FindBy(xpath = "//label[text()='Relationship']/../following-sibling::div//input")
    private WebElement relationship;


    public MyInfoPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        wait.until(ExpectedConditions.elementToBeClickable(myInfoMenu)).click();
        waitForForm();
    }

    public void waitForForm() {
        wait.until(ExpectedConditions.visibilityOf(firstName));
        wait.until(d -> loaders.isEmpty());
        wait.until(d -> !firstName.getAttribute("value").isEmpty());
    }

    private void replaceText(WebElement field, String text) {
        wait.until(ExpectedConditions.elementToBeClickable(field));
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        field.sendKeys(text);
    }

    private void save() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void updateName(String first, String middle, String last) {
        replaceText(firstName, first);
        replaceText(middleName, middle);
        replaceText(lastName, last);
        save();
    }

    public void clearFirstName() {
        replaceText(firstName, "");
        save();
    }

    public boolean isSaved() {
        return wait.until(ExpectedConditions.visibilityOf(successToast)).isDisplayed();
    }

    public String getFirstName() {
        return firstName.getAttribute("value");
    }

    public String getLastName() {
        return lastName.getAttribute("value");
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(fieldError)).getText();
    }
    public void openContactDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(contactDetailsTab)).click();
        wait.until(ExpectedConditions.visibilityOf(workEmail));
        wait.until(d -> loaders.isEmpty());
    }

    public void updateWorkEmail(String mail) {
        replaceText(workEmail, mail);
        save();
    }


    public void updateMobile(String number) {
        replaceText(mobile, number);
        save();
    }

    public void addEmergencyContact(String name, String relation, String number) {
        wait.until(ExpectedConditions.elementToBeClickable(emergencyTab)).click();
        wait.until(d -> loaders.isEmpty());
        wait.until(ExpectedConditions.elementToBeClickable(addContactButton)).click();
        replaceText(contactName, name);
        replaceText(relationship, relation);
        replaceText(mobile, number);
        save();
    }

    public boolean isContactListed(String name) {
        By row = By.xpath("//div[@class='oxd-table-card'][contains(.,'" + name + "')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(row)).isDisplayed();
    }
}