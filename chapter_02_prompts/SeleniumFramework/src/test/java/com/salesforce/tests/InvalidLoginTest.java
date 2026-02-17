package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;

public class InvalidLoginTest {
    
    private WebDriver driver;
    private LoginPage loginPage;
    private static final String BASE_URL = "https://login.salesforce.com/?locale=in";
    
    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
    }
    
    @Test(priority = 1)
    public void verifyInvalidUsernameValidPassword() {
        loginPage.performLogin("invaliduser@salesforce.com", "ValidPassword123");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid username");
    }
    
    @Test(priority = 2)
    public void verifyValidUsernameInvalidPassword() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.performLogin("validuser@salesforce.com", "InvalidPassword");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid password");
    }
    
    @Test(priority = 3)
    public void verifyEmptyUsernameAndPassword() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.performLogin("", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty credentials");
    }
    
    @Test(priority = 4)
    public void verifyEmptyUsername() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.performLogin("", "ValidPassword123");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty username");
    }
    
    @Test(priority = 5)
    public void verifyEmptyPassword() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.performLogin("validuser@salesforce.com", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty password");
    }
    
    @Test(priority = 6)
    public void verifyInvalidCredentialsWithRememberMe() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.performLoginWithRememberMe("invaliduser@salesforce.com", "InvalidPassword");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid credentials with remember me");
    }
    
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
