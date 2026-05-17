package org.example.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {
    private WebDriver driver;

    @FindBy(css = "#heading-_candidate_heading_general_title > div > div.cmb-row.cmb-type-wp-job-board-pro-file.cmb2-id--candidate-featured-image > div.cmb-td > div.label-can-drag > div > div")
    private WebElement uploadPhotoBtn;

    @FindBy(css = "#_candidate_front > input.button-primary")
    private WebElement saveButton;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickUploadPhotoBtn(){
        uploadPhotoBtn.click();
    }

    public void clickSaveButton(){
        saveButton.click();
    }

}
