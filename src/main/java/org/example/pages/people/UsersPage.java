package org.example.pages.people;

import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class UsersPage extends BasePage {

    private String url = "https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers";

    // add user
    private By addButton = By.xpath("//button[normalize-space()='Add']");
    private By userRoleBox = By.xpath("//label[text()='User Role']/../..//div[@class='oxd-select-text-input']");
    private By employeeNameField = By.xpath("//label[text()='Employee Name']/../..//input");
    private By statusBox = By.xpath("//label[text()='Status']/../..//div[@class='oxd-select-text-input']");
    private By usernameField = By.xpath("//label[text()='Username']/../..//input");
    private By passwordField = By.xpath("//label[text()='Password']/../..//input");
    private By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../..//input");
    private By saveButton = By.xpath("//button[@type='submit']");   // Save and Search

    // delete
    private By confirmDelete = By.xpath("//button[normalize-space()='Yes, Delete']");

    // messages
    private By savedMessage = By.xpath("//p[text()='Successfully Saved']");
    private By deletedMessage = By.xpath("//p[text()='Successfully Deleted']");
    private By duplicateError = By.xpath("//span[text()='Already exists']");
    private By mismatchError = By.xpath("//span[text()='Passwords do not match']");

    public UsersPage(WebDriver driver) {
        super(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(url);
    }

    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    public void addUser(String role, String name, String status,
                        String username, String password, String confirmPassword) {
        driver.findElement(userRoleBox).click();
        driver.findElement(By.xpath("//div[@role='option']//span[contains(.,'" + role + "')]")).click();
        driver.findElement(employeeNameField).sendKeys(name);
        driver.findElement(By.xpath("//div[@role='option']//span[contains(.,'" + name + "')]")).click();
        driver.findElement(statusBox).click();
        driver.findElement(By.xpath("//div[@role='option']//span[contains(.,'" + status + "')]")).click();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPasswords(String password, String confirmPassword) {
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public void searchByUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(saveButton).click();   // Search button
    }

    public boolean isListed(String username) {
        return driver.findElement(By.xpath("//div[@class='oxd-table-card'][contains(.,'" + username + "')]")).isDisplayed();
    }

    public void deleteUser(String username) {
        By deleteButton = By.xpath("//i[@class='oxd-icon bi-trash']");
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteButton))).click();
        click(confirmDelete);
    }

    public boolean isSaved() {
        return driver.findElement(savedMessage).isDisplayed();
    }

    public boolean isDeleted() {
        return driver.findElement(deletedMessage).isDisplayed();
    }

    public boolean isDuplicateErrorShown() {
        return driver.findElement(duplicateError).isDisplayed();
    }

    public boolean isMismatchErrorShown() {
        return driver.findElement(mismatchError).isDisplayed();
    }
}