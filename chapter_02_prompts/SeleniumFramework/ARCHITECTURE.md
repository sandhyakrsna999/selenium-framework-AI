# Framework Architecture Diagram

## Class Hierarchy

```
┌─────────────────────────────────────────────────────────────┐
│                         BaseTest                            │
│  (src/test/java/com/salesforce/base/BaseTest.java)         │
├─────────────────────────────────────────────────────────────┤
│  Fields:                                                    │
│    - protected WebDriver driver                             │
│    - protected static final String BASE_URL                 │
│                                                             │
│  Methods:                                                   │
│    + @BeforeMethod setup(String browser)                    │
│    + @AfterMethod tearDown()                                │
│    # initializeDriver(String browser): WebDriver            │
│    # configureDriver(): void                                │
│    # getChromeOptions(): ChromeOptions                      │
│    # getFirefoxOptions(): FirefoxOptions                    │
│    # getEdgeOptions(): EdgeOptions                          │
│    # navigateToBaseUrl(): void                              │
│    # getDriver(): WebDriver                                 │
└─────────────────────────────────────────────────────────────┘
                            ▲
                            │
                            │ extends
                            │
        ┌───────────────────┴───────────────────┐
        │                                       │
        │                                       │
┌───────┴────────┐                    ┌────────┴────────┐
│ ValidLoginTest │                    │InvalidLoginTest │
├────────────────┤                    ├─────────────────┤
│  Fields:       │                    │  Fields:        │
│  - LoginPage   │                    │  - LoginPage    │
│                │                    │                 │
│  Methods:      │                    │  Methods:       │
│  + @BeforeMethod│                   │  + @BeforeMethod│
│    initPage()  │                    │    initPage()   │
│  + @Test       │                    │  + @Test        │
│    verify...() │                    │    verify...()  │
└────────────────┘                    └─────────────────┘
```

## Component Interaction Flow

```
┌──────────────┐
│  testng.xml  │
│              │
│ - Defines    │
│   browser    │
│   parameter  │
└──────┬───────┘
       │
       │ Passes browser parameter
       │
       ▼
┌──────────────────────────────────────────────┐
│           BaseTest.setup()                   │
│                                              │
│  1. Receives browser parameter               │
│  2. Calls initializeDriver(browser)          │
│  3. Configures driver (timeouts, options)    │
│  4. Navigates to BASE_URL                    │
└──────┬───────────────────────────────────────┘
       │
       │ Driver initialized
       │
       ▼
┌──────────────────────────────────────────────┐
│    ValidLoginTest / InvalidLoginTest         │
│                                              │
│  1. @BeforeMethod initializePageObjects()    │
│     - Creates LoginPage with driver          │
│                                              │
│  2. @Test methods execute                    │
│     - Use loginPage to interact              │
│     - Use driver for assertions              │
└──────┬───────────────────────────────────────┘
       │
       │ Test execution complete
       │
       ▼
┌──────────────────────────────────────────────┐
│         BaseTest.tearDown()                  │
│                                              │
│  1. Quits the driver                         │
│  2. Sets driver to null                      │
│  3. Cleans up resources                      │
└──────────────────────────────────────────────┘
```

## Page Object Model Structure

```
┌─────────────────────────────────────────────┐
│              LoginPage                      │
│  (src/main/java/com/salesforce/pages/)     │
├─────────────────────────────────────────────┤
│  Fields:                                    │
│    - WebDriver driver                       │
│    - WebElement usernameField               │
│    - WebElement passwordField               │
│    - WebElement loginButton                 │
│    - WebElement rememberMeCheckbox          │
│    - WebElement errorMessage                │
│                                             │
│  Constructor:                               │
│    + LoginPage(WebDriver driver)            │
│      - Initializes PageFactory              │
│                                             │
│  Methods:                                   │
│    + enterUsername(String username)         │
│    + enterPassword(String password)         │
│    + clickLoginButton()                     │
│    + selectRememberMe()                     │
│    + performLogin(user, pass)               │
│    + performLoginWithRememberMe(user, pass) │
│    + isLoginButtonDisplayed()               │
│    + isErrorMessageDisplayed()              │
└─────────────────────────────────────────────┘
                    ▲
                    │
                    │ Uses
                    │
        ┌───────────┴───────────┐
        │                       │
┌───────┴────────┐    ┌─────────┴────────┐
│ValidLoginTest  │    │InvalidLoginTest  │
│                │    │                  │
│ - Uses         │    │ - Uses           │
│   LoginPage    │    │   LoginPage      │
│   methods      │    │   methods        │
└────────────────┘    └──────────────────┘
```

## Test Execution Lifecycle

```
┌─────────────────────────────────────────────────────────┐
│                    Test Lifecycle                       │
└─────────────────────────────────────────────────────────┘

1. TestNG Suite Starts
   │
   ├─→ Reads testng.xml
   │   └─→ Gets browser parameter
   │
2. For Each Test Class
   │
   ├─→ For Each Test Method
   │   │
   │   ├─→ @BeforeMethod (BaseTest.setup)
   │   │   ├─→ Initialize WebDriver
   │   │   ├─→ Configure browser options
   │   │   ├─→ Set timeouts
   │   │   └─→ Navigate to BASE_URL
   │   │
   │   ├─→ @BeforeMethod (Test.initializePageObjects)
   │   │   └─→ Create LoginPage instance
   │   │
   │   ├─→ @Test method executes
   │   │   ├─→ Interact with page elements
   │   │   ├─→ Perform actions
   │   │   └─→ Assert results
   │   │
   │   └─→ @AfterMethod (BaseTest.tearDown)
   │       └─→ Quit driver and cleanup
   │
3. TestNG Suite Ends
   └─→ Generate reports
```

## Browser Configuration Flow

```
┌──────────────────────────────────────────────────────────┐
│              Browser Selection Flow                      │
└──────────────────────────────────────────────────────────┘

testng.xml
    │
    ├─→ <parameter name="browser" value="chrome"/>
    │
    ▼
BaseTest.setup(String browser)
    │
    ├─→ switch(browser.toLowerCase())
    │
    ├─→ case "chrome":
    │   ├─→ WebDriverManager.chromedriver().setup()
    │   ├─→ getChromeOptions()
    │   │   ├─→ --start-maximized
    │   │   ├─→ --disable-notifications
    │   │   ├─→ --disable-popup-blocking
    │   │   └─→ --disable-infobars
    │   └─→ new ChromeDriver(options)
    │
    ├─→ case "firefox":
    │   ├─→ WebDriverManager.firefoxdriver().setup()
    │   ├─→ getFirefoxOptions()
    │   │   ├─→ --start-maximized
    │   │   └─→ dom.webnotifications.enabled = false
    │   └─→ new FirefoxDriver(options)
    │
    └─→ case "edge":
        ├─→ WebDriverManager.edgedriver().setup()
        ├─→ getEdgeOptions()
        │   ├─→ --start-maximized
        │   ├─→ --disable-notifications
        │   └─→ --disable-popup-blocking
        └─→ new EdgeDriver(options)
```

## Framework Benefits

```
┌─────────────────────────────────────────────────────────┐
│                  Before Refactoring                     │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ValidLoginTest                InvalidLoginTest        │
│  ├─ WebDriver setup            ├─ WebDriver setup      │
│  ├─ Browser config             ├─ Browser config       │
│  ├─ Timeouts                   ├─ Timeouts             │
│  ├─ Navigate to URL            ├─ Navigate to URL      │
│  ├─ Test methods               ├─ Test methods         │
│  └─ Driver teardown            └─ Driver teardown      │
│                                                         │
│  ❌ Code Duplication                                    │
│  ❌ Hard to Maintain                                    │
│  ❌ No Cross-Browser Support                            │
└─────────────────────────────────────────────────────────┘

                        ▼ REFACTORED ▼

┌─────────────────────────────────────────────────────────┐
│                  After Refactoring                      │
├─────────────────────────────────────────────────────────┤
│                                                         │
│                    BaseTest                             │
│         ├─ WebDriver initialization                     │
│         ├─ Cross-browser support                        │
│         ├─ Browser configurations                       │
│         ├─ Timeout configurations                       │
│         ├─ Helper methods                               │
│         └─ Teardown logic                               │
│                      ▲                                  │
│                      │                                  │
│         ┌────────────┴────────────┐                     │
│         │                         │                     │
│  ValidLoginTest          InvalidLoginTest              │
│  ├─ extends BaseTest     ├─ extends BaseTest           │
│  ├─ Initialize pages     ├─ Initialize pages           │
│  └─ Test methods         └─ Test methods               │
│                                                         │
│  ✅ No Code Duplication                                 │
│  ✅ Easy to Maintain                                    │
│  ✅ Cross-Browser Support                               │
│  ✅ Professional Structure                              │
└─────────────────────────────────────────────────────────┘
```

## Summary

This architecture provides:
- **Single Responsibility**: Each class has a clear purpose
- **Inheritance**: Tests inherit common functionality from BaseTest
- **Encapsulation**: Page elements and actions are encapsulated in LoginPage
- **Reusability**: Common code is in BaseTest, used by all test classes
- **Maintainability**: Changes in one place affect all tests
- **Scalability**: Easy to add new test classes and page objects
