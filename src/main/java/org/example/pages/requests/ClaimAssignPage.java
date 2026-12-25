package org.example.pages.requests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import  org.example.pages.BasePage;
import java.time.Duration;
import java.util.Map;

public class ClaimAssignPage extends BasePage{
    By Employee_name_input=By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div/div/div[2]/div/div/input");

    By Remarks_input = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/div/div/div/div[2]/textarea");

    By Create_btn = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[4]/button[2]");

    By Cancel_btn = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[4]/button[1]");

    By assignCliamTitle = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[1]/h6");
    public ClaimAssignPage(WebDriver webDriver){
        super(webDriver);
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


    public void createClaim(Map<String, String> data) {
        if (hasValue(data.get("employeeName"))) typeAndPick(Employee_name_input, data.get("employeeName"));
        if (hasValue(data.get("eventName")))    selectFromDropdownByLabel("Event", data.get("eventName"));
        if (hasValue(data.get("currency")))     selectFromDropdownByLabel("Currency", data.get("currency"));
        if (hasValue(data.get("remarks")))      sendKeys(Remarks_input, data.get("remarks"));
        click(Create_btn);
    }


    public boolean isClaimCreated() {
        wait.until(ExpectedConditions.urlContains("/assignClaim/id/"));

       return isDisplayed(assignCliamTitle);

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




    public void checkCancelaction(){
        click(Cancel_btn);
    }



    public void submitInvalidClaim(Map<String, String> data) {
        typeOnly(Employee_name_input,data.get("employeeName"));
        if (hasValue(data.get("eventName"))) selectFromDropdownByLabel("Event", data.get("eventName"));
        if (hasValue(data.get("currency")))  selectFromDropdownByLabel("Currency", data.get("currency"));
        click(Create_btn);
    }

    public String errorUnder(String label) {
        return getText(By.xpath("//label[normalize-space()='" + label + "']"
                + "/ancestor::div[contains(@class,'oxd-input-group')]"
                + "//span[contains(@class,'error-message')]"));
    }


    private void typeOnly(By input, String text) {
        if (text == null || text.isEmpty()) return;

        sendKeys(input, text);
        if (!text.isBlank()) {
            By hint = By.cssSelector(".oxd-autocomplete-option");
            wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                    .until(d -> !d.findElements(hint).isEmpty()
                            && !d.findElement(hint).getText().contains("Searching"));
        }
        sendKeys(input, org.openqa.selenium.Keys.TAB.toString());
    }

}
