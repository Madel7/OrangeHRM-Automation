package org.example.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.pages.BasePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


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
