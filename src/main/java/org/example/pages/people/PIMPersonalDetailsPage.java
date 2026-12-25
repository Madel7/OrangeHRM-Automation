package org.example.pages.people;

import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMPersonalDetailsPage extends BasePage {


    private By employeeName = By.xpath("//div[@class='orangehrm-edit-employee-name']/h6[string-length(normalize-space()) > 0]");

    // fields
    private By otherIdField = By.xpath("//label[text()='Other Id']/../..//input");
    private By licenseNumberField = By.xpath("//label[text()=\"Driver's License Number\"]/../..//input");
    private By licenseExpiryField = By.xpath("//label[text()='License Expiry Date']/../..//input");
    private By birthDateField = By.xpath("//label[text()='Date of Birth']/../..//input");

    // dropdowns
    private By nationalityBox = By.xpath("//label[text()='Nationality']/../..//div[@class='oxd-select-text-input']");
    private By maritalBox = By.xpath("//label[text()='Marital Status']/../..//div[@class='oxd-select-text-input']");

    // save
    private By saveButton = By.xpath("//button[@type='submit']");   // the first Save
    private By successMessage = By.xpath("//p[text()='Successfully Updated']");

    public PIMPersonalDetailsPage(WebDriver driver) {
        super(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void waitForForm() {
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        longWait.until(ExpectedConditions.urlContains("viewPersonalDetails"));
        longWait.until(ExpectedConditions.visibilityOfElementLocated(employeeName));
    }

    public void enterIds(String otherId, String license) {
        driver.findElement(otherIdField).sendKeys(Keys.CONTROL + "a");
        driver.findElement(otherIdField).sendKeys(otherId);
        driver.findElement(licenseNumberField).sendKeys(Keys.CONTROL + "a");
        driver.findElement(licenseNumberField).sendKeys(license);
    }

    public void enterDates(String expiry, String birth) {
        driver.findElement(licenseExpiryField).sendKeys(Keys.CONTROL + "a");
        driver.findElement(licenseExpiryField).sendKeys(expiry);
        driver.findElement(birthDateField).sendKeys(Keys.CONTROL + "a");
        driver.findElement(birthDateField).sendKeys(birth);
    }

    public void selectNationality(String nationality) {
        driver.findElement(nationalityBox).click();
        driver.findElement(By.xpath("//div[@role='option']//span[text()='" + nationality + "']")).click();
    }

    public void selectMaritalStatus(String status) {
        driver.findElement(maritalBox).click();
        driver.findElement(By.xpath("//div[@role='option']//span[text()='" + status + "']")).click();
    }

    public void selectGender(String gender) {
        driver.findElement(By.xpath("//label[normalize-space()='" + gender + "']")).click();
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public boolean isSaved() {
        return driver.findElement(successMessage).isDisplayed();
    }
}