package org.example.pages.requests;

import org.example.pages.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class ClaimSearchPage extends BasePage {
//    Search form
    By Employee_name_input= By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input");
    By Reference_Id_input=By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/input");
    By From_Date_input = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[2]/div/div[1]/div/div[2]/div/div/input");
    By To_Date_input = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[2]/div/div[2]/div/div[2]/div/div/input");
    By Search_btn = By.cssSelector("button[type='submit'].orangehrm-left-space");
    By Reset_btn=By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[3]/button[1]");

By Reference_Id_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[1]/div");

    By Employee_name_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[2]/div");

    By Event_Name_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[3]/div");

    By Currency_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[5]/div");
    By Submitted_Date_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[6]/div");
    By Status_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[7]/div");
    By Amount_div = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div[1]/div/div[8]/div");

    By viewDetails_btn = By.cssSelector("button.oxd-table-cell-action-space");

    public ClaimSearchPage(WebDriver driver){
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

    public void enterValidData(String employeeName, String referenceId, String eventName,
                               String status, String fromDate, String toDate, String include) {

        if (hasValue(employeeName)) typeAndPick(Employee_name_input, employeeName);
        if (hasValue(referenceId))  typeAndPick(Reference_Id_input, referenceId);
        if (hasValue(fromDate))     sendKeys(From_Date_input, fromDate);
        if (hasValue(toDate))       sendKeys(To_Date_input, toDate);
        if (hasValue(eventName))    selectFromDropdownByLabel("Event Name", eventName);
        if (hasValue(status))       selectFromDropdownByLabel("Status", status);
        if (hasValue(include))      selectFromDropdownByLabel("Include", include);
    }

    public void searchWithDefault() {
        click(Search_btn);
    }

    private String valueOf(By input) {
        return driver.findElement(input).getDomProperty("value");
    }

    private String selected(String label) {
        return getText(By.xpath("//label[normalize-space()='" + label + "']"
                + "/ancestor::div[contains(@class,'oxd-input-group')]"
                + "//div[contains(@class,'oxd-select-text-input')]"));
    }

    public void fillForReset() {
        typeAndPick(Employee_name_input, "a");
        typeAndPick(Reference_Id_input, "20");
        sendKeys(From_Date_input, "2026-01-03" + Keys.TAB);
        sendKeys(To_Date_input, "2026-03-12" + Keys.TAB);
        selectFromDropdownByLabel("Status", "Submitted");
        selectFromDropdownByLabel("Include", "Current and Past Employees");
    }

    public boolean areFieldsFilled() {
        return !valueOf(Employee_name_input).isEmpty()
                && !valueOf(Reference_Id_input).isEmpty()
                && !valueOf(From_Date_input).isEmpty()
                && !valueOf(To_Date_input).isEmpty()
                && selected("Status").equals("Submitted")
                && selected("Include").equals("Current and Past Employees");
    }

    public boolean areFieldsCleared() {
        return valueOf(Employee_name_input).isEmpty()
                && valueOf(Reference_Id_input).isEmpty()
                && valueOf(From_Date_input).isEmpty()
                && valueOf(To_Date_input).isEmpty()
                && selected("Status").equals("-- Select --")
                && selected("Include").equals("-- Select --");
    }

    public void resetBtnAction() {
        click(Reset_btn);
    }
    public boolean checkSearchResluts(){

            if (!getText(Reference_Id_div).isEmpty() && !getText(Employee_name_div).isEmpty() && !getText(Event_Name_div).isEmpty() && !getText(Currency_div).isEmpty()){
                return true;
            }
            return false;
    }


public void showRecordDetails(){
        click(viewDetails_btn);
}


    private void typeOnly(By input, String text) {
        sendKeys(input, text);
        By hint = By.cssSelector(".oxd-autocomplete-option");
        wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                .until(d -> !d.findElements(hint).isEmpty()
                        && !d.findElement(hint).getText().contains("Searching"));
    }

    public void enterInvalidData(Map<String, String> data) {
        if (data.containsKey("employeeName")) typeOnly(Employee_name_input, data.get("employeeName"));
        if (data.containsKey("referenceId"))  typeOnly(Reference_Id_input, data.get("referenceId"));
        if (data.containsKey("fromDate"))     sendKeys(From_Date_input, data.get("fromDate") + Keys.TAB);
        if (data.containsKey("toDate"))       sendKeys(To_Date_input, data.get("toDate") + Keys.TAB);
        click(Search_btn);
    }

    public String errorUnder(String label) {
        return getText(By.xpath("//label[normalize-space()='" + label + "']"
                + "/ancestor::div[contains(@class,'oxd-input-group')]"
                + "//span[contains(@class,'error-message')]"));
    }
}
