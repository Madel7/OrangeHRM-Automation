package org.example.pages.requests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClaimSearchPage {
    WebDriver webDriver;
//    Search form
    By Employee_name_input= By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input");
    By Reference_Id_input=By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/input");
By From_Date_input = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[2]/div/div[1]/div/div[2]/div/div/input");
    By To_Date_input = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[2]/div/div[2]/div/div[2]/div/div/input");
By Search_btn=By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[3]/button[2]");
    By Reset_btn=By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[3]/button[1]");

//    Assign form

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

        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        WebElement trigger = wait.until(ExpectedConditions.elementToBeClickable(dropdownTrigger));
        trigger.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(listbox));
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView({block:'nearest'});", option);
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }



}
