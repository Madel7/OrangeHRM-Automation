package org.example.pages.people;

import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class PimPage extends BasePage {

    private String url = "https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList";

    // add employee
    private By addButton = By.xpath("//button[normalize-space()='Add']");
    private By photoInput = By.xpath("//input[@type='file']");
    private By firstNameField = By.name("firstName");
    private By middleNameField = By.name("middleName");
    private By lastNameField = By.name("lastName");
    private By employeeIdField = By.xpath("//label[text()='Employee Id']/../..//input");
    private By saveButton = By.xpath("//button[@type='submit']");

    //login
    private By loginSwitch = By.xpath("//span[contains(@class,'oxd-switch-input')]");
    private By usernameField = By.xpath("//label[text()='Username']/../..//input");
    private By passwordField = By.xpath("//label[text()='Password']/../..//input");
    private By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../..//input");

    //search and delete
    private By employeeNameField = By.xpath("//label[text()='Employee Name']/../..//input");
    private By confirmDelete = By.xpath("//button[normalize-space()='Yes, Delete']");

    //messages
    private By personalDetailsTitle = By.xpath("//h6[text()='Personal Details']");
    private By duplicateError = By.xpath("//span[contains(.,'already exists')]");
    private By deletedMessage = By.xpath("//p[text()='Successfully Deleted']");

    public PimPage(WebDriver driver) {
        super(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(url);
    }

    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    public void uploadPhoto(String path) {
        driver.findElement(photoInput).sendKeys(path);
    }

    public void enterEmployeeInfo(String first, String middle, String last, String id) {
        // wait until the form finishes loading and the site fills its own ID
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-form-loader")));
        wait.until(d -> !d.findElement(employeeIdField).getDomProperty("value").isEmpty());

        driver.findElement(firstNameField).sendKeys(first);
        driver.findElement(middleNameField).sendKeys(middle);
        driver.findElement(lastNameField).sendKeys(last);
        driver.findElement(employeeIdField).sendKeys(Keys.CONTROL + "a");
        driver.findElement(employeeIdField).sendKeys(id);
    }

    public void enableLoginDetails() {
        driver.findElement(loginSwitch).click();
    }

    public void enterLoginDetails(String username, String password, String confirmPassword) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void clickSave() {
        wait.ignoring(ElementClickInterceptedException.class)
                .until(d -> {
                    d.findElement(saveButton).click();
                    return true;
                });
    }

    public boolean isSaved() {
        return driver.findElement(personalDetailsTitle).isDisplayed();
    }

    public void searchByName(String name) {
        driver.findElement(employeeNameField).sendKeys(name);
        driver.findElement(By.xpath("//div[@role='option']//span[contains(.,'" + name + "')]")).click();
        driver.findElement(saveButton).click();   // Search button
    }

    // the table row of one employee
    private String row(String name) {
        return "//div[@class='oxd-table-card'][contains(.,'" + name + "')]";
    }

    public boolean isListed(String name) {
        return driver.findElement(By.xpath(row(name))).isDisplayed();
    }

    public void clickEdit(String name) {
        driver.findElement(By.xpath(row(name) + "//i[contains(@class,'bi-pencil-fill')]")).click();
    }

    public void deleteEmployee(String name) {
        driver.findElement(By.xpath(row(name) + "//i[contains(@class,'bi-trash')]")).click();
        driver.findElement(confirmDelete).click();
    }

    public boolean isDeleted() {
        return driver.findElement(deletedMessage).isDisplayed();
    }

    public boolean isDuplicateErrorShown() {
        return driver.findElement(duplicateError).isDisplayed();
    }
}