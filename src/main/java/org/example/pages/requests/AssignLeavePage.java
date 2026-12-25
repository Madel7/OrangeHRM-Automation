package org.example.pages.requests;

import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class AssignLeavePage extends BasePage {

    By employeeNameInput = By.xpath("//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input[@placeholder='Type for hints...']");
    By leaveTypeDropdown = By.xpath("//label[normalize-space()='Leave Type']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]");
    By leaveBalanceText  = By.cssSelector(".orangehrm-leave-balance-text");
    By fromDateInput     = By.xpath("//label[normalize-space()='From Date']/ancestor::div[contains(@class,'oxd-input-group')]//input[@placeholder='yyyy-dd-mm']");
    By toDateInput       = By.xpath("//label[normalize-space()='To Date']/ancestor::div[contains(@class,'oxd-input-group')]//input[@placeholder='yyyy-dd-mm']");
    By commentsInput     = By.xpath("//label[normalize-space()='Comments']/ancestor::div[contains(@class,'oxd-input-group')]//textarea");


    By durationDropdown    = By.xpath("//label[normalize-space()='Duration']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]");
    By partialDaysDropdown = By.xpath("//label[normalize-space()='Partial Days']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]");
    By startDayDropdown    = By.xpath("//label[normalize-space()='Start Day']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]");
    By endDayDropdown      = By.xpath("//label[normalize-space()='End Day']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]");
    By fromTimeInput       = By.xpath("//label[normalize-space()='From']/ancestor::div[contains(@class,'oxd-input-group')]//input"); // مع Specify Time
    By toTimeInput         = By.xpath("//label[normalize-space()='To']/ancestor::div[contains(@class,'oxd-input-group')]//input");   // مع Specify Time

    By assignBtn = By.cssSelector("button[type='submit']");

    By Autocomplete_option = By.cssSelector(".oxd-autocomplete-option");
    By Dropdown_option     = By.cssSelector(".oxd-select-option");
    By Field_error         = By.cssSelector(".oxd-input-field-error-message");
    By Success_toast       = By.cssSelector(".oxd-toast--success");

    By Confirm_dialog     = By.cssSelector(".oxd-dialog-sheet");
    By Confirm_ok_btn     = By.xpath("//div[contains(@class,'oxd-dialog-sheet')]//button[normalize-space()='Ok']");
    By Confirm_cancel_btn = By.xpath("//div[contains(@class,'oxd-dialog-sheet')]//button[normalize-space()='Cancel']");

    public AssignLeavePage(WebDriver driver) {
        super(driver);
    }

    public void selectFromDropdownByLabel(String labelName, String optionText) {
        By dropdownTrigger = By.xpath(
                "//label[normalize-space()='" + labelName + "']" +
                        "/ancestor::div[contains(@class,'oxd-input-group')]" +
                        "//div[contains(@class,'oxd-select-text')]"
        );

        By listbox = By.xpath(
                "//div[@role='listbox' and contains(@class,'oxd-select-dropdown') and @loading='false']"
        );

        By optionLocator = By.xpath(
                "//div[@role='listbox' and contains(@class,'oxd-select-dropdown')]" +
                        "//*[self::div or self::span][normalize-space()='" + optionText + "']"
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement trigger = wait.until(ExpectedConditions.elementToBeClickable(dropdownTrigger));
        trigger.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(listbox));
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'nearest'});", option);

        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }


    public void createLeave(Map<String, String> data){
        if (hasValue(data.get("employeeName")))
            typeAndPick(employeeNameInput, data.get("employeeName"));
        if (hasValue(data.get("leaveType")))
            selectFromDropdownByLabel("Leave Type", data.get("leaveType"));

        typeText(fromDateInput, data.get("fromDate"));
        typeText(toDateInput, data.get("toDate"));

        if (hasValue(data.get("partialDays")))
            selectFromDropdownByLabel("Partial Days", data.get("partialDays"));


        if (hasValue(data.get("duration")))
            selectFromDropdownByLabel("Duration", data.get("duration"));

        if (hasValue(data.get("startDayDuration")))
            selectFromDropdownByLabel("Start Day", data.get("startDayDuration"));


        if (hasValue(data.get("endDayDuration")))
            selectFromDropdownByLabel("End Day", data.get("endDayDuration"));

        if (hasValue(data.get("fromTime")))
            typeText(fromTimeInput, data.get("fromTime"));

        if (hasValue(data.get("toTime")))
            typeText(toTimeInput, data.get("toTime"));

        if (hasValue(data.get("comment")))
            typeText(commentsInput, data.get("comment"));

        click(assignBtn);
        clickConfirmIfShown();
    }

    public boolean isLeaveCreated(){
        return isDisplayed(Success_toast);
    }
    public void checkCancelAction() {
        typeAndPick(employeeNameInput, "a");
        selectFromDropdownByLabel("Leave Type", "CAN - Bereavement");
        typeText(fromDateInput, "2027-10-05");
        typeText(toDateInput, "2027-10-05");
        click(assignBtn);
        click(Confirm_cancel_btn);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Confirm_dialog));
    }
    public boolean areFieldsFilled() {
        return !driver.findElement(employeeNameInput).getAttribute("value").isBlank()
                && !driver.findElement(leaveTypeDropdown).getText().contains("Select")
                && !driver.findElement(fromDateInput).getAttribute("value").isBlank()
                && !driver.findElement(toDateInput).getAttribute("value").isBlank();
    }


// Helper Functions
    public String getFieldError(String label) {
        List<WebElement> errors = driver.findElements(By.xpath(
                "//label[normalize-space()='" + label + "']" +
                        "/ancestor::div[contains(@class,'oxd-input-group')]" +
                        "//span[contains(@class,'oxd-input-field-error-message')]"));
        return errors.isEmpty() ? "" : errors.get(0).getText();
    }

    private void clickConfirmIfShown() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(Confirm_dialog),
                ExpectedConditions.visibilityOfElementLocated(Success_toast),
                ExpectedConditions.visibilityOfElementLocated(Field_error)));
        if (!driver.findElements(Confirm_ok_btn).isEmpty())
            click(Confirm_ok_btn);
    }

    private void typeText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        if (hasValue(text))
            element.sendKeys(text);
        element.sendKeys(Keys.TAB);
    }

    private boolean hasValue(String value) {
        return value != null && !value.isBlank();
    }

    private void typeAndPick(By input, String text) {
        sendKeys(input, text);
        By hint = By.cssSelector(".oxd-autocomplete-option");
        wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                .until(d -> !d.findElements(hint).isEmpty()
                        && !d.findElement(hint).getText().contains("Searching"));
        click(hint);
    }
}