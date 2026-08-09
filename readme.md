# AIAgent Selenium Framework

Enterprise-grade Selenium automation for Salesforce login using Java, Maven, TestNG, Page Object Model, and PageFactory.

## Structure

- `pom.xml` - Maven dependencies and build configuration
- `testng.xml` - TestNG suite definition
- `RICE_POT_Selenium_Framework/src/main/java/com/salesforce/tests/LoginPage.java` - Page Object Model implementation
- `RICE_POT_Selenium_Framework/src/test/java/com/salesforce/tests/ValidLoginTest.java` - Valid login verification
- `RICE_POT_Selenium_Framework/src/test/java/com/salesforce/tests/InvalidLoginTest.java` - Invalid login verification

## Run Tests

```bash
mvn test
```

## Notes

- Uses only XPath locators
- No `Thread.sleep()` usage
- Uses `WebDriverWait` and exception handling
- Replace placeholder credentials in test classes before executing against a real environment
