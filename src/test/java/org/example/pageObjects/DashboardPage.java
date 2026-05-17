package org.example.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
    private WebDriver driver;

    @FindBy(css = "#menu-candidate-2 > li.menu-item-1276.aligned-left > a")
    private WebElement logoutButton;

    @FindBy(css = "#menu-candidate-2 > li.menu-item-1270.aligned-left > a")
    private WebElement changePasswordButton;

    @FindBy(css = "#menu-candidate-2 > li.menu-item-1279.aligned-left > a")
    private WebElement profileButton;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickLogoutButton() {
        logoutButton.click();
    }

    public void clickChangePasswordButton() {
        changePasswordButton.click();
    }

    public void clickProfileButton() {profileButton.click();}

}
