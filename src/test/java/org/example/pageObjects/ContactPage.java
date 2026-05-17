package org.example.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
    private WebDriver driver;

    @FindBy(name = "your-name")
    private WebElement nameField;

    @FindBy(name = "your-subject")
    private WebElement subjectField;

    @FindBy(name = "your-email")
    private WebElement emailField;

    @FindBy(name = "your-message")
    private WebElement messageField;

    @FindBy(css = "button[type='submit']")
    private WebElement sendButton;

    @FindBy(css = "div.wpcf7-response-output")
    private WebElement successMessage;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterName(String name){
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterSubject(String subject){
        subjectField.clear();
        subjectField.sendKeys(subject);
    }

    public void enterEmail(String email){
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterMessage(String message){
        messageField.clear();
        messageField.sendKeys(message);
    }

    public void clickSendButton(){
        sendButton.click();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }


}
