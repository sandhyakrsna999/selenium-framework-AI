package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ValidLoginTest class contains test cases for validating successful login scenarios.
 * Extends BaseTest to inherit WebDriver initialization and teardown functionality.
 * 
 * Test Coverage:
 * - Login page load verification
 * - Valid credentials login
 * - Valid credentials with "Remember Me" option
 * 
 * @author Selenium Framework
 * @version 1.0
 */
public class ValidLoginTest extends BaseTest {
    
    private LoginPage loginPage;
    
    /**
     * Initializes the LoginPage object before each test method.
     * This runs after BaseTest's @BeforeMethod which sets up the driver.
     */
    @BeforeMethod
    public void initializePageObjects() {
        loginPage = new LoginPage(driver);
    }
    
    /**
     * Verifies that the login page loads correctly with all required elements.
     * 
     * Test Steps:
     * 1. Navigate to login page (handled by BaseTest)
     * 2. Verify login button is displayed
     * 3. Verify URL matches expected login page URL
     */
    @Test(priority = 1, description = "Verify login page loads with all required elements")
    public void verifyLoginPageLoaded() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
            "Login button should be displayed");
        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL, 
            "URL should match login page");
    }
    
    /**
     * Verifies successful login with valid credentials.
     * 
     * Test Steps:
     * 1. Enter valid username
     * 2. Enter valid password
     * 3. Click login button
     * 4. Verify no error message is displayed
     */
    @Test(priority = 2, description = "Verify successful login with valid credentials")
    public void verifyValidLoginWithCredentials() {
        loginPage.enterUsername("validuser@salesforce.com");
        loginPage.enterPassword("ValidPassword123");
        loginPage.clickLoginButton();
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), 
            "Error message should not be displayed for valid credentials");
    }
    
    /**
     * Verifies successful login with valid credentials and "Remember Me" option selected.
     * 
     * Test Steps:
     * 1. Navigate to login page
     * 2. Enter valid credentials with "Remember Me" option
     * 3. Click login button
     * 4. Verify no error message is displayed
     */
    @Test(priority = 3, description = "Verify successful login with Remember Me option")
    public void verifyValidLoginWithRememberMe() {
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
        loginPage.performLoginWithRememberMe("validuser@salesforce.com", "ValidPassword123");
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), 
            "Error message should not be displayed when remember me is selected");
    }
}
