package org.example.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class JobsPage {
    private WebDriver driver;

    @FindBy(css = "#LelvX_title")
    private WebElement jobTitleField;

    @FindBy(css = "#select2-LelvX_location-container")
    private WebElement locationDropdown;

    @FindBy(css = "#select2-LelvX_category-container")
    private WebElement categoryDropdown;

    @FindBy(css = "#select2-LelvX_type-container")
    private WebElement typeDropdown;

    @FindBy(css = "#main-container > div > div.row > div.sidebar-wrapper.col-lg-4.col-12 > aside > aside.widget.widget_apus_elementor_template > div > section > div > div > div > div > div > div > form > div > div.row > div > button")
    private WebElement findJobsButton;

    public JobsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterJobTitle(String jobTitle) {
        jobTitleField.clear();
        jobTitleField.sendKeys(jobTitle);
    }

   public void clickLocationDropdown() {
        locationDropdown.click();
    }

    public void clickCategoryDropdown() {
        categoryDropdown.click();
    }

    public void clickTypeDropdown() {
        typeDropdown.click();
    }

    public void clickFindJobsButton() {
        findJobsButton.click();
    }

}
