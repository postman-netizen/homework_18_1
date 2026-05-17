package org.example.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import static org.openqa.selenium.support.PageFactory.initElements;

public class HomePage {
    private WebDriver driver;

    @FindBy(css = "#apus-header > div > section > div > div.elementor-column.elementor-col-33.elementor-top-column.elementor-element.elementor-element-423b6e2 > div > div.elementor-element.elementor-element-d759319.elementor-widget__width-auto.elementor-widget.elementor-widget-apus_element_user_info > div > div > div.login-register-btn")
    private WebElement loginLink;

    @FindBy(css = "#menu-item-4021 > a")
    private WebElement jobsLink;

    @FindBy(css = "#menu-item-7301 > a")
    private WebElement contactUsLink;


    public HomePage(WebDriver driver) {
        this.driver = driver;
        initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    public void  clickLogin() {
        loginLink.click();
    }

    public void  clickJobsButton() {jobsLink.click();}

    public void clickContactUsLink(){contactUsLink.click();}
}
