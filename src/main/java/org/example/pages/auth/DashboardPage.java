package org.example.pages.auth;


import org.example.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.pages.BasePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage extends BasePage {

    private final By header =
            By.xpath("//h6[normalize-space()='Dashboard']");
    private By buzzProfileImage =
            By.cssSelector(".orangehrm-buzz-profile-image");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(header));
    }

    public boolean isDashboardDisplayed() {
        return isDisplayed(header);
    }

    public boolean isWidgetDisplayed(String title) {
        return isDisplayed(By.xpath(
                "//div[contains(@class,'orangehrm-dashboard-widget-name')]//p[normalize-space()='"
                        + title + "']"
        ));

    }
    public void openBuzzPage() {

        wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(buzzProfileImage)
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/buzz/viewBuzz")
        );




        System.out.println("Current URL after click: " + driver.getCurrentUrl());
    }


    public void waitForUrl(String part) {
        wait.until(ExpectedConditions.urlContains(part));

public class DashboardPage extends BasePage {

    By userDropdown = By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']");
    By logoutButton = By.xpath("//a[normalize-space()='Logout']");
    By UserName = By.xpath("//p[@class='oxd-userdropdown-name']");

    public DashboardPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(userDropdown));
    }

    public String CompareName(){
       return getText(UserName);
    }

    public void logout() {
        driver.findElement(userDropdown).click();
        driver.findElement(logoutButton).click();
    }
}
