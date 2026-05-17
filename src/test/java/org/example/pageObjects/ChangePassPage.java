package org.example.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ChangePassPage {
    private WebDriver driver;

    @FindBy(name = "old_password")
    private WebElement oldPassField;

    @FindBy(name = "new_password")
    private WebElement newPassField;

    @FindBy(name = "retype_password")
    private WebElement retypePassField;

    @FindBy(css = "#main > div > div > form > button")
    private WebElement changePassButton;


    public ChangePassPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterOldPassword(String oldPass) {
        oldPassField.clear();
        oldPassField.sendKeys(oldPass);
    }

    public void enterNewPassword(String newPass) {
        newPassField.clear();
        newPassField.sendKeys(newPass);
    }

    public void enterRetypePassword(String retypePass) {
        retypePassField.clear();
        retypePassField.sendKeys(retypePass);
    }

    public void clickChangeButton() {
        changePassButton.click();
    }


}
