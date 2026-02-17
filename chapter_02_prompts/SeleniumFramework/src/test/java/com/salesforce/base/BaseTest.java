package com.salesforce.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

/**
 * BaseTest class provides common WebDriver initialization and teardown functionality
 * for all test classes in the framework.
 * 
 * Features:
 * - Cross-browser support (Chrome, Firefox, Edge)
 * - Configurable browser selection via TestNG parameters
 * - Standardized browser options and timeouts
 * - Automatic driver cleanup after each test method
 * 
 * @author Selenium Framework
 * @version 1.0
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected static final String BASE_URL = "https://login.salesforce.com/?locale=in";
    private static final int IMPLICIT_WAIT_TIMEOUT = 10;
    private static final int PAGE_LOAD_TIMEOUT = 30;
    
    /**
     * Initializes WebDriver before each test method execution.
     * Supports browser selection via TestNG parameter.
     * 
     * @param browser Browser type (chrome/firefox/edge). Defaults to chrome if not specified.
     */
    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        driver = initializeDriver(browser);
        configureDriver();
        driver.get(BASE_URL);
    }
    
    /**
     * Initializes the WebDriver based on the specified browser type.
     * 
     * @param browser Browser type to initialize
     * @return Configured WebDriver instance
     * @throws IllegalArgumentException if unsupported browser is specified
     */
    private WebDriver initializeDriver(String browser) {
        WebDriver webDriver;
        
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                webDriver = new ChromeDriver(getChromeOptions());
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                webDriver = new FirefoxDriver(getFirefoxOptions());
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                webDriver = new EdgeDriver(getEdgeOptions());
                break;
                
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser + 
                    ". Supported browsers are: chrome, firefox, edge");
        }
        
        return webDriver;
    }
    
    /**
     * Configures common WebDriver settings including timeouts.
     */
    private void configureDriver() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_TIMEOUT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
    }
    
    /**
     * Returns ChromeOptions with standard configurations.
     * 
     * @return Configured ChromeOptions
     */
    private ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        return options;
    }
    
    /**
     * Returns FirefoxOptions with standard configurations.
     * 
     * @return Configured FirefoxOptions
     */
    private FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        options.addPreference("dom.webnotifications.enabled", false);
        return options;
    }
    
    /**
     * Returns EdgeOptions with standard configurations.
     * 
     * @return Configured EdgeOptions
     */
    private EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        return options;
    }
    
    /**
     * Quits the WebDriver instance after each test method execution.
     * Ensures proper cleanup of browser resources.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    
    /**
     * Navigates to the base URL.
     * Useful for resetting the browser state during tests.
     */
    protected void navigateToBaseUrl() {
        driver.get(BASE_URL);
    }
    
    /**
     * Gets the current WebDriver instance.
     * 
     * @return Current WebDriver instance
     */
    protected WebDriver getDriver() {
        return driver;
    }
}
