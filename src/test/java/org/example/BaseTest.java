package org.example;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;


    @BeforeClass
    @Parameters("browser")
    public void setupClass(@Optional("chrome") String browser) {

        if (browser.toLowerCase().equals("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.toLowerCase().equals("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.toLowerCase().equals("edge")) {
            driver = new EdgeDriver();
        } else if (browser.toLowerCase().equals("safari")) {
            driver = new SafariDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }


    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}

