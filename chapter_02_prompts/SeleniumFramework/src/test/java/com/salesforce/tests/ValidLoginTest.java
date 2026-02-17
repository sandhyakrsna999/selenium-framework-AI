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

public class ValidLoginTest {
    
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
    public void verifyLoginPageLoaded() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should be displayed");
        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL, "URL should match login page");
    }
    
    @Test(priority = 2)
    public void verifyValidLoginWithCredentials() {
        loginPage.enterUsername("validuser@salesforce.com");
        loginPage.enterPassword("ValidPassword123");
        loginPage.clickLoginButton();
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), "Error message should not be displayed for valid credentials");
    }
    
    @Test(priority = 3)
    public void verifyValidLoginWithRememberMe() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.performLoginWithRememberMe("validuser@salesforce.com", "ValidPassword123");
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), "Error message should not be displayed when remember me is selected");
    }
    
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
