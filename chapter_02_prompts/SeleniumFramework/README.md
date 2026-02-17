# Selenium Framework - Salesforce Login Automation

## Overview
This is a professional Selenium automation framework for testing Salesforce login functionality. The framework follows industry best practices and implements the Page Object Model (POM) design pattern with PageFactory.

## Framework Structure

```
SeleniumFramework/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/salesforce/
│   │           └── pages/
│   │               └── LoginPage.java          # Page Object for Login Page
│   └── test/
│       └── java/
│           └── com/salesforce/
│               ├── base/
│               │   └── BaseTest.java           # Base class for all tests
│               └── tests/
│                   ├── ValidLoginTest.java     # Valid login test scenarios
│                   └── InvalidLoginTest.java   # Invalid login test scenarios
├── pom.xml                                      # Maven dependencies
└── testng.xml                                   # TestNG suite configuration
```

## Key Features

### 1. **BaseTest Class**
- Centralized WebDriver initialization and teardown
- Cross-browser support (Chrome, Firefox, Edge)
- Configurable browser selection via TestNG parameters
- Standardized browser options and timeouts
- Automatic cleanup after each test method
- Reusable helper methods

### 2. **Page Object Model (POM)**
- Separation of test logic from page elements
- PageFactory for element initialization
- XPath-based element locators
- Reusable page methods

### 3. **Professional Test Structure**
- Tests extend BaseTest for inheritance
- Comprehensive JavaDoc documentation
- Descriptive test method names
- Clear test priorities
- Detailed assertions with meaningful messages

### 4. **Cross-Browser Testing**
- Support for Chrome, Firefox, and Edge browsers
- Easy browser switching via testng.xml parameters
- Consistent behavior across browsers

## Test Coverage

### Valid Login Tests
1. **verifyLoginPageLoaded** - Verifies login page loads with required elements
2. **verifyValidLoginWithCredentials** - Tests successful login with valid credentials
3. **verifyValidLoginWithRememberMe** - Tests login with "Remember Me" option

### Invalid Login Tests
1. **verifyInvalidUsernameValidPassword** - Tests invalid username scenario
2. **verifyValidUsernameInvalidPassword** - Tests invalid password scenario
3. **verifyEmptyUsernameAndPassword** - Tests empty credentials scenario
4. **verifyEmptyUsername** - Tests empty username scenario
5. **verifyEmptyPassword** - Tests empty password scenario
6. **verifyInvalidCredentialsWithRememberMe** - Tests invalid credentials with "Remember Me"

## Running Tests

### Run all tests with Chrome (default)
```bash
mvn clean test
```

### Run tests with specific browser
To run tests with Firefox or Edge, uncomment the respective test blocks in `testng.xml`.

### Run specific test class
```bash
mvn test -Dtest=ValidLoginTest
mvn test -Dtest=InvalidLoginTest
```

## Configuration

### Browser Configuration
The framework supports three browsers:
- **Chrome** (default)
- **Firefox**
- **Edge**

Browser selection is configured in `testng.xml` using the `browser` parameter.

### Timeouts
- **Implicit Wait**: 10 seconds
- **Page Load Timeout**: 30 seconds

These can be modified in the `BaseTest.java` class.

## Best Practices Implemented

1. ✅ **No Thread.sleep()** - Uses implicit waits instead
2. ✅ **XPath Selectors** - All locators use XPath
3. ✅ **Page Object Model** - Separation of concerns
4. ✅ **PageFactory** - Element initialization
5. ✅ **BaseTest Pattern** - Code reusability
6. ✅ **Comprehensive Documentation** - JavaDoc for all classes and methods
7. ✅ **Proper Resource Cleanup** - Driver quit in @AfterMethod
8. ✅ **Descriptive Test Names** - Clear test method naming
9. ✅ **Test Descriptions** - @Test annotation includes descriptions
10. ✅ **Cross-Browser Support** - Flexible browser configuration

## Framework Improvements

### Before (Issues)
- ❌ Duplicate WebDriver setup code in each test class
- ❌ Duplicate teardown code
- ❌ Hard-coded browser configuration
- ❌ No cross-browser support
- ❌ Limited documentation
- ❌ Code duplication

### After (Improvements)
- ✅ Centralized WebDriver management in BaseTest
- ✅ Single point of configuration
- ✅ Cross-browser support with easy switching
- ✅ Comprehensive JavaDoc documentation
- ✅ DRY (Don't Repeat Yourself) principle
- ✅ Professional framework structure
- ✅ Easy to maintain and extend

## Dependencies

- **Selenium WebDriver**: 4.x
- **TestNG**: 7.x
- **WebDriverManager**: 5.x (Automatic driver management)

## Future Enhancements

- Add support for parallel test execution
- Implement ExtentReports for test reporting
- Add screenshot capture on test failure
- Implement data-driven testing with DataProvider
- Add logging framework (Log4j/SLF4J)
- Implement retry logic for flaky tests
- Add CI/CD integration (Jenkins/GitHub Actions)

## Author
Selenium Framework Team

## Version
1.0
