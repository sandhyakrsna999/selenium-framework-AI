# Quick Start Guide - Selenium Framework

## 🚀 Getting Started

This guide will help you quickly understand and start using the refactored Selenium framework.

---

## 📋 Prerequisites

- Java JDK 8 or higher
- Maven 3.6 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Internet connection (for WebDriverManager to download drivers)

---

## 🏗️ Framework Structure

```
SeleniumFramework/
├── src/
│   ├── main/java/com/salesforce/pages/
│   │   └── LoginPage.java              # Page Object for Login
│   └── test/java/com/salesforce/
│       ├── base/
│       │   └── BaseTest.java           # ⭐ Base class for all tests
│       └── tests/
│           ├── ValidLoginTest.java     # Valid login scenarios
│           └── InvalidLoginTest.java   # Invalid login scenarios
├── testng.xml                           # Test suite configuration
├── pom.xml                              # Maven dependencies
├── README.md                            # Detailed documentation
├── ARCHITECTURE.md                      # Architecture diagrams
└── REFACTORING_SUMMARY.md              # Refactoring details
```

---

## 🎯 Key Concepts

### 1. BaseTest Class (The Foundation)
**Location**: `src/test/java/com/salesforce/base/BaseTest.java`

**What it does**:
- Initializes WebDriver before each test
- Supports Chrome, Firefox, and Edge browsers
- Configures browser options and timeouts
- Cleans up resources after each test

**How to use**:
```java
public class YourNewTest extends BaseTest {
    // Your test automatically gets:
    // - driver (WebDriver instance)
    // - BASE_URL (Salesforce login URL)
    // - navigateToBaseUrl() method
}
```

### 2. Page Object Model
**Location**: `src/main/java/com/salesforce/pages/LoginPage.java`

**What it does**:
- Encapsulates page elements and actions
- Uses PageFactory for element initialization
- Provides reusable methods for page interactions

**How to use**:
```java
@BeforeMethod
public void initializePageObjects() {
    loginPage = new LoginPage(driver);
}

@Test
public void testLogin() {
    loginPage.enterUsername("user@example.com");
    loginPage.enterPassword("password");
    loginPage.clickLoginButton();
}
```

---

## 📝 Creating a New Test Class

### Step 1: Create the Test Class
```java
package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Your test description here
 */
public class YourNewTest extends BaseTest {
    
    private LoginPage loginPage;
    
    @BeforeMethod
    public void initializePageObjects() {
        loginPage = new LoginPage(driver);
    }
    
    @Test(priority = 1, description = "Test description")
    public void yourTestMethod() {
        // Your test code here
        // Use: driver, loginPage, BASE_URL
    }
}
```

### Step 2: Add to testng.xml
```xml
<test name="Your New Test - Chrome">
    <parameter name="browser" value="chrome"/>
    <classes>
        <class name="com.salesforce.tests.YourNewTest"/>
    </classes>
</test>
```

---

## 🌐 Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Class
```bash
mvn test -Dtest=ValidLoginTest
mvn test -Dtest=InvalidLoginTest
```

### Run with TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

---

## 🔧 Changing Browser

### Option 1: Edit testng.xml
```xml
<!-- Change the browser parameter value -->
<parameter name="browser" value="firefox"/>  <!-- or "edge" -->
```

### Option 2: Uncomment Browser-Specific Tests
In `testng.xml`, uncomment the Firefox or Edge test blocks:
```xml
<!-- Uncomment this section -->
<test name="Valid Login Tests - Firefox">
    <parameter name="browser" value="firefox"/>
    <classes>
        <class name="com.salesforce.tests.ValidLoginTest"/>
    </classes>
</test>
```

---

## 📊 Understanding Test Execution Flow

```
1. TestNG reads testng.xml
   ↓
2. BaseTest.setup() runs (@BeforeMethod)
   - Initializes WebDriver
   - Configures browser
   - Navigates to BASE_URL
   ↓
3. YourTest.initializePageObjects() runs (@BeforeMethod)
   - Creates LoginPage instance
   ↓
4. Test method executes (@Test)
   - Performs test actions
   - Verifies results
   ↓
5. BaseTest.tearDown() runs (@AfterMethod)
   - Quits driver
   - Cleans up resources
```

---

## 💡 Best Practices

### ✅ DO:
- Always extend BaseTest for new test classes
- Use @BeforeMethod for page object initialization
- Add descriptive test names and descriptions
- Use meaningful assertion messages
- Document your test methods with JavaDoc

### ❌ DON'T:
- Don't create your own WebDriver setup in test classes
- Don't use Thread.sleep() - use waits instead
- Don't hardcode URLs - use BASE_URL from BaseTest
- Don't forget to add tests to testng.xml

---

## 🔍 Common Scenarios

### Scenario 1: Navigate to Login Page During Test
```java
@Test
public void testSomething() {
    // Do something...
    
    // Need to go back to login page?
    navigateToBaseUrl();  // Helper method from BaseTest
    loginPage = new LoginPage(driver);  // Reinitialize page object
}
```

### Scenario 2: Access WebDriver Directly
```java
@Test
public void testSomething() {
    // Access driver directly when needed
    String currentUrl = driver.getCurrentUrl();
    String pageTitle = driver.getTitle();
}
```

### Scenario 3: Run Test on Multiple Browsers
In `testng.xml`:
```xml
<!-- Chrome -->
<test name="My Test - Chrome">
    <parameter name="browser" value="chrome"/>
    <classes>
        <class name="com.salesforce.tests.MyTest"/>
    </classes>
</test>

<!-- Firefox -->
<test name="My Test - Firefox">
    <parameter name="browser" value="firefox"/>
    <classes>
        <class name="com.salesforce.tests.MyTest"/>
    </classes>
</test>
```

---

## 🐛 Troubleshooting

### Issue: Tests fail with "driver is null"
**Solution**: Make sure your test class extends BaseTest

### Issue: Page elements not found
**Solution**: 
- Check if page has loaded (implicit wait is 10 seconds)
- Verify XPath locators in LoginPage.java
- Ensure navigateToBaseUrl() is called if needed

### Issue: Browser doesn't start
**Solution**:
- Check internet connection (WebDriverManager needs to download drivers)
- Verify browser is installed on your system
- Check browser parameter in testng.xml

---

## 📚 Additional Resources

- **README.md** - Comprehensive framework documentation
- **ARCHITECTURE.md** - Detailed architecture diagrams
- **REFACTORING_SUMMARY.md** - Details of refactoring changes

---

## 🎓 Example: Complete Test Class

```java
package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Example test class demonstrating best practices
 */
public class ExampleTest extends BaseTest {
    
    private LoginPage loginPage;
    
    /**
     * Initialize page objects before each test
     */
    @BeforeMethod
    public void initializePageObjects() {
        loginPage = new LoginPage(driver);
    }
    
    /**
     * Example test method with proper documentation
     */
    @Test(priority = 1, description = "Verify login page title")
    public void verifyLoginPageTitle() {
        String expectedTitle = "Login | Salesforce";
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Salesforce"), 
            "Page title should contain 'Salesforce'");
    }
    
    /**
     * Example test with page object interaction
     */
    @Test(priority = 2, description = "Verify login button is clickable")
    public void verifyLoginButtonClickable() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
            "Login button should be displayed and clickable");
    }
}
```

---

## ✨ Summary

**You now have**:
- ✅ A professional Selenium framework
- ✅ BaseTest class for code reusability
- ✅ Cross-browser support
- ✅ Page Object Model implementation
- ✅ Clean, maintainable code structure

**To create a new test**:
1. Create class extending BaseTest
2. Initialize page objects in @BeforeMethod
3. Write test methods with @Test
4. Add to testng.xml
5. Run with `mvn test`

**Happy Testing! 🚀**
