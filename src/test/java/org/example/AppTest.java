package org.example;


import org.example.pageObjects.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.SQLOutput;
import java.time.Duration;

public class AppTest extends BaseTest {

    private final String url = "https://www.fintechcareers.com/";

    private ChangePassPage changePass;
    private ContactPage contact;
    private DashboardPage dashboard;
    private JobsPage jobs;
    private HomePage home;
    private ProfilePage profile;

    public void openMainPage() {
        driver.get(url);
    }

    public void loginAsValidUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement loginBtn = driver.findElement(By.cssSelector("#apus-header > div > section > div > div.elementor-column.elementor-col-33.elementor-top-column.elementor-element.elementor-element-423b6e2 > div > div.elementor-element.elementor-element-d759319.elementor-widget__width-auto.elementor-widget.elementor-widget-apus_element_user_info > div > div > div.login-register-btn"));
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();

        WebElement popUp = driver.findElement(By.cssSelector("#apus_login_forgot_form"));
        wait.until(ExpectedConditions.visibilityOf(popUp));

        WebElement username = popUp.findElement(By.cssSelector("#username_or_email"));
        WebElement password = popUp.findElement(By.cssSelector("#login_password"));
        WebElement submitButton = popUp.findElement(By.name("submit"));

        username.clear();
        username.sendKeys("postoenko114@gmail.com");

        password.clear();
        password.sendKeys("Postoenko50");

        submitButton.click();
        wait.until(ExpectedConditions.titleIs("Dashboard | Fintech Careers"));
    }


    @BeforeTest
    public void initPages() {
        changePass = new ChangePassPage(driver);
        contact = new ContactPage(driver);
        dashboard = new DashboardPage(driver);
        jobs = new JobsPage(driver);
        home = new HomePage(driver);
        profile = new ProfilePage(driver);

    }

    @Test
    public void testHomePage() {
        openMainPage();
        Assert.assertEquals(driver.getTitle(), "Fintech Careers - #1 Job Board for Fintech Jobs & Recruitment");
    }

    @Test
    public void testJobsPage() {
        openMainPage();

        WebElement jobsBtn = driver.findElement(By.cssSelector("#menu-item-4021"));
        jobsBtn.click();

        Assert.assertEquals(driver.getCurrentUrl().contains("jobs"), true);
    }

    @Test
    public void testLoginPopup() {
        openMainPage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement loginBtn = driver.findElement(By.cssSelector("#apus-header > div > section > div > div.elementor-column.elementor-col-33.elementor-top-column.elementor-element.elementor-element-423b6e2 > div > div.elementor-element.elementor-element-d759319.elementor-widget__width-auto.elementor-widget.elementor-widget-apus_element_user_info > div > div > div.login-register-btn"));
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();

        WebElement popUp = driver.findElement(By.cssSelector("#apus_login_forgot_form"));


        wait.until(ExpectedConditions.visibilityOf(popUp));


        Assert.assertTrue(popUp.isDisplayed());
    }

    @Test
    public void testFoundJobs() {
        openMainPage();
        WebElement jobsBtn = driver.findElement(By.cssSelector("#menu-item-4021 > a"));
        jobsBtn.click();
        Assert.assertEquals(driver.getCurrentUrl().contains("jobs"), true);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement jobTitle = driver.findElement(By.name("filter-title"));

        jobTitle.clear();
        jobTitle.sendKeys("Analyst");

        WebElement locationDropdown = driver.findElement(By.cssSelector("div:nth-child(2) .select2-selection"));
        locationDropdown.click();
        WebElement selectLocation = driver.findElement(By.xpath("//li[contains(@class,'select2-results__option') and contains(.,'Prague')]"));
        wait.until(ExpectedConditions.elementToBeClickable(selectLocation));
        selectLocation.click();

        WebElement categoryDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#main-container > div > div.row > div.sidebar-wrapper.col-lg-4.col-12 > aside > aside.widget.widget_apus_elementor_template > div > section > div > div > div > div > div > div > form > div > div.main-inner.clearfix > div > div > div:nth-child(3) > div > div > span > span.selection > span")));
        categoryDropdown.click();
        WebElement selectCategory = driver.findElement(By.xpath("//li[contains(@class,'select2-results__option') and contains(.,'Analysts')]"));
        wait.until(ExpectedConditions.elementToBeClickable(selectCategory));
        selectCategory.click();

        WebElement typeDropdown = driver.findElement(By.cssSelector("div:nth-child(4) .select2-selection"));
        typeDropdown.click();
        WebElement selectType = driver.findElement(By.xpath("//li[contains(@class,'select2-results__option') and contains(.,'Full Time')]"));
        selectType.click();

        WebElement findJobsBtn = driver.findElement(By.cssSelector("#main-container > div > div.row > div.sidebar-wrapper.col-lg-4.col-12 > aside > aside.widget.widget_apus_elementor_template > div > section > div > div > div > div > div > div > form > div > div.row > div > button"));

        findJobsBtn.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("filter-title=Analyst"));
    }

    @Test
    public void testValidLogin() {
        openMainPage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement loginBtn = driver.findElement(By.cssSelector("#apus-header > div > section > div > div.elementor-column.elementor-col-33.elementor-top-column.elementor-element.elementor-element-423b6e2 > div > div.elementor-element.elementor-element-d759319.elementor-widget__width-auto.elementor-widget.elementor-widget-apus_element_user_info > div > div > div.login-register-btn"));
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();

        WebElement popUp = driver.findElement(By.cssSelector("#apus_login_forgot_form"));
        wait.until(ExpectedConditions.visibilityOf(popUp));

        WebElement username = driver.findElement(By.cssSelector("#username_or_email"));
        WebElement password = driver.findElement(By.cssSelector("#login_password"));

        username.clear();
        username.sendKeys("postoenko114@gmail.com");

        password.clear();
        password.sendKeys("Postoenko50");

        WebElement submitButton = driver.findElement(By.name("submit"));

        submitButton.click();

        wait.until(ExpectedConditions.titleIs("Dashboard | Fintech Careers"));

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void testInvalidLogin() {
        openMainPage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement loginBtn = driver.findElement(By.cssSelector("#apus-header > div > section > div > div.elementor-column.elementor-col-33.elementor-top-column.elementor-element.elementor-element-423b6e2 > div > div.elementor-element.elementor-element-d759319.elementor-widget__width-auto.elementor-widget.elementor-widget-apus_element_user_info > div > div > div.login-register-btn"));
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();

        WebElement popUp = driver.findElement(By.cssSelector("#apus_login_forgot_form"));
        wait.until(ExpectedConditions.visibilityOf(popUp));

        WebElement username = popUp.findElement(By.cssSelector("#username_or_email"));
        WebElement password = popUp.findElement(By.cssSelector("#login_password"));

        username.clear();
        username.sendKeys("invalid@gmail.com");

        password.clear();
        password.sendKeys("invalid");

        WebElement submitButton = popUp.findElement(By.name("submit"));

        submitButton.click();

        WebElement msg = driver.findElement(By.cssSelector("div.alert.alert-warning"));

        wait.until(ExpectedConditions.visibilityOf(msg));

        Assert.assertEquals(msg.getText(), "Wrong username or password. Please try again!!!");
    }

    @Test
    public void testClickOAuthGoogle() {
        openMainPage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement loginBtn = driver.findElement(By.cssSelector("#apus-header > div > section > div > div.elementor-column.elementor-col-33.elementor-top-column.elementor-element.elementor-element-423b6e2 > div > div.elementor-element.elementor-element-d759319.elementor-widget__width-auto.elementor-widget.elementor-widget-apus_element_user_info > div > div > div.login-register-btn"));
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();

        WebElement popUp = driver.findElement(By.cssSelector("#apus_login_forgot_form"));
        wait.until(ExpectedConditions.visibilityOf(popUp));

        WebElement loginByGoogleBtn = driver.findElement(By.cssSelector("div.google-login-btn-wrapper"));
        loginByGoogleBtn.click();

        wait.until(ExpectedConditions.urlContains("accounts"));

        Assert.assertTrue(driver.getCurrentUrl().contains("accounts"));

    }

    @Test
    public void testClickChangePassButton() {
        openMainPage();
        loginAsValidUser();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement changePassBtn = driver.findElement(By.linkText("Change Password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", changePassBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(changePassBtn));
            changePassBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", changePassBtn);
        }

        wait.until(ExpectedConditions.titleIs("Change Password | Fintech Careers"));
        Assert.assertEquals(driver.getTitle(), "Change Password | Fintech Careers");
    }

    @Test
    public void testLogoutButton() {
        openMainPage();
        loginAsValidUser();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement logOutBtn = driver.findElement(By.linkText("Logout"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", logOutBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(logOutBtn));
            logOutBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", logOutBtn);
        }

        wait.until(ExpectedConditions.titleIs("Fintech Careers - #1 Job Board for Fintech Jobs & Recruitment"));
        Assert.assertEquals(driver.getTitle(), "Fintech Careers - #1 Job Board for Fintech Jobs & Recruitment");
    }

    //Тест не будет работать, потому что пароли неправильные.
    @Test
    public void testChangePassword() {
        openMainPage();
        loginAsValidUser();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement changePassBtn = driver.findElement(By.linkText("Change Password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", changePassBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(changePassBtn));
            changePassBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", changePassBtn);
        }

        wait.until(ExpectedConditions.titleIs("Change Password | Fintech Careers"));
        Assert.assertEquals(driver.getTitle(), "Change Password | Fintech Careers");

        WebElement oldPassword = driver.findElement(By.cssSelector("#change-password-form-old-password"));
        WebElement newPassword = driver.findElement(By.cssSelector("#change-password-form-new-password"));
        WebElement retypePassword = driver.findElement(By.cssSelector("#change-password-form-retype-password"));

        oldPassword.clear();
        oldPassword.sendKeys("validOldPassword");

        newPassword.clear();
        newPassword.sendKeys("validNewPassword");

        retypePassword.click();
        retypePassword.sendKeys("validRetypePassword");

        WebElement changeBtn = driver.findElement(By.cssSelector("#main > div > div > form > button"));
        changeBtn.click();

        wait.until(ExpectedConditions.titleIs("Login - Register | Fintech Careers"));
        Assert.assertEquals(driver.getTitle(), "Login - Register | Fintech Careers");
    }

    @Test
    public void testChangePasswordWithInvalidOldPassword() {
        openMainPage();
        loginAsValidUser();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement changePassBtn = driver.findElement(By.linkText("Change Password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", changePassBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(changePassBtn));
            changePassBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", changePassBtn);
        }

        wait.until(ExpectedConditions.titleIs("Change Password | Fintech Careers"));
        Assert.assertEquals(driver.getTitle(), "Change Password | Fintech Careers");

        WebElement oldPassword = driver.findElement(By.cssSelector("#change-password-form-old-password"));
        WebElement newPassword = driver.findElement(By.cssSelector("#change-password-form-new-password"));
        WebElement retypePassword = driver.findElement(By.cssSelector("#change-password-form-retype-password"));

        oldPassword.clear();
        oldPassword.sendKeys("invalidOldPassword");

        newPassword.clear();
        newPassword.sendKeys("invalidNewPassword1");

        retypePassword.click();
        retypePassword.sendKeys("invalidNewPassword1");

        WebElement changeBtn = driver.findElement(By.cssSelector("#main > div > div > form > button"));
        changeBtn.click();

        WebElement errorMsg = driver.findElement(By.cssSelector("div.alert.alert-warning"));

        wait.until(ExpectedConditions.visibilityOf(errorMsg));

        Assert.assertEquals(errorMsg.getText(), "Your old password is not correct.");
    }

    @Test
    public void testContactUs() {
        openMainPage();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement contactUsBtn = driver.findElement(By.cssSelector("#menu-item-7301 > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", contactUsBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(contactUsBtn));
            contactUsBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", contactUsBtn);
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("contact-us"));

        WebElement nameField = driver.findElement(By.name("your-name"));
        WebElement emailField = driver.findElement(By.name("your-email"));
        WebElement subjectField = driver.findElement(By.name("your-subject"));
        WebElement messageField = driver.findElement(By.name("your-message"));

        nameField.clear();
        nameField.sendKeys("name");

        emailField.clear();
        emailField.sendKeys("email@com.email");

        subjectField.clear();
        subjectField.sendKeys("subject");

        messageField.clear();
        messageField.sendKeys("message");

        WebElement sendBtn = driver.findElement(By.cssSelector("input.wpcf7-submit"));
        sendBtn.click();

        WebElement successMsg = driver.findElement(By.cssSelector("div.wpcf7-response-output"));

        wait.until(ExpectedConditions.visibilityOf(successMsg));

        Assert.assertEquals(successMsg.getText(), "Thank you for your message.");
    }

    @Test
    public void testProfileButton() {
        openMainPage();
        loginAsValidUser();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement profileBtn = driver.findElement(By.cssSelector("#menu-candidate-2 > li.menu-item-1279.aligned-left > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", profileBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(profileBtn));
            profileBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", profileBtn);
        }

        wait.until(ExpectedConditions.titleIs("Profile | Fintech Careers"));

        Assert.assertEquals(driver.getTitle(), "Profile | Fintech Careers");
    }

    @Test
    public void testUploadPhoto() {
        openMainPage();
        loginAsValidUser();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement profileBtn = driver.findElement(By.cssSelector("#menu-candidate-2 > li.menu-item-1279.aligned-left > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", profileBtn);

        try {
            wait.until(ExpectedConditions.visibilityOf(profileBtn));
            profileBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", profileBtn);
        }

        wait.until(ExpectedConditions.titleIs("Profile | Fintech Careers"));

        Assert.assertEquals(driver.getTitle(), "Profile | Fintech Careers");

        String path = "C:\\Users\\user\\Pictures\\Screenshots\\photo.png";

        WebElement fileInput = driver.findElement(By.cssSelector("input.wp-job-board-pro-file-upload[name='_candidate_featured_image']"));
        fileInput.sendKeys(path);

        try {
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception ignored) {}

        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#_candidate_front > input.button-primary")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveBtn);

        try {
            saveBtn.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
        }

        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.messages li.success")));

        Assert.assertEquals(successMsg.getText(), "Profile has been successfully updated.");
    }

}
