package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * InvalidLoginTest class contains test cases for validating login failure scenarios.
 * Extends BaseTest to inherit WebDriver initialization and teardown functionality.
 * 
 * Test Coverage:
 * - Invalid username with valid password
 * - Valid username with invalid password
 * - Empty username and password
 * - Empty username only
 * - Empty password only
 * - Invalid credentials with "Remember Me" option
 * 
 * @author Selenium Framework
 * @version 1.0
 */
public class InvalidLoginTest extends BaseTest {
    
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
     * Verifies that error message is displayed when invalid username is provided.
     * 
     * Test Steps:
     * 1. Enter invalid username
     * 2. Enter valid password
     * 3. Click login button
     * 4. Verify error message is displayed
     */
    @Test(priority = 1, description = "Verify error message for invalid username with valid password")
    public void verifyInvalidUsernameValidPassword() {
        loginPage.performLogin("invaliduser@salesforce.com", "ValidPassword123");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for invalid username");
    }
    
    /**
     * Verifies that error message is displayed when invalid password is provided.
     * 
     * Test Steps:
     * 1. Navigate to login page
     * 2. Enter valid username
     * 3. Enter invalid password
     * 4. Click login button
     * 5. Verify error message is displayed
     */
    @Test(priority = 2, description = "Verify error message for valid username with invalid password")
    public void verifyValidUsernameInvalidPassword() {
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
        loginPage.performLogin("validuser@salesforce.com", "InvalidPassword");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for invalid password");
    }
    
    /**
     * Verifies that error message is displayed when both username and password are empty.
     * 
     * Test Steps:
     * 1. Navigate to login page
     * 2. Leave username field empty
     * 3. Leave password field empty
     * 4. Click login button
     * 5. Verify error message is displayed
     */
    @Test(priority = 3, description = "Verify error message for empty username and password")
    public void verifyEmptyUsernameAndPassword() {
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
        loginPage.performLogin("", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for empty credentials");
    }
    
    /**
     * Verifies that error message is displayed when username is empty.
     * 
     * Test Steps:
     * 1. Navigate to login page
     * 2. Leave username field empty
     * 3. Enter valid password
     * 4. Click login button
     * 5. Verify error message is displayed
     */
    @Test(priority = 4, description = "Verify error message for empty username")
    public void verifyEmptyUsername() {
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
        loginPage.performLogin("", "ValidPassword123");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for empty username");
    }
    
    /**
     * Verifies that error message is displayed when password is empty.
     * 
     * Test Steps:
     * 1. Navigate to login page
     * 2. Enter valid username
     * 3. Leave password field empty
     * 4. Click login button
     * 5. Verify error message is displayed
     */
    @Test(priority = 5, description = "Verify error message for empty password")
    public void verifyEmptyPassword() {
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
        loginPage.performLogin("validuser@salesforce.com", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for empty password");
    }
    
    /**
     * Verifies that error message is displayed for invalid credentials with "Remember Me" option.
     * 
     * Test Steps:
     * 1. Navigate to login page
     * 2. Enter invalid username
     * 3. Enter invalid password
     * 4. Select "Remember Me" option
     * 5. Click login button
     * 6. Verify error message is displayed
     */
    @Test(priority = 6, description = "Verify error message for invalid credentials with Remember Me")
    public void verifyInvalidCredentialsWithRememberMe() {
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
        loginPage.performLoginWithRememberMe("invaliduser@salesforce.com", "InvalidPassword");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for invalid credentials with remember me");
    }
}
