package org.example.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.pages.BasePage;

public class DashboardPage extends BasePage {

    private final By userDropdown = By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']");
    private final By logoutButton = By.xpath("//a[normalize-space()='Logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        driver.findElement(userDropdown).click();
        driver.findElement(logoutButton).click();
    }
}
