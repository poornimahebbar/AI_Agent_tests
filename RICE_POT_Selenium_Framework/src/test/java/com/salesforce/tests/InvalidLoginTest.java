package com.salesforce.tests;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class InvalidLoginTest {
  private WebDriver driver;
  private LoginPage loginPage;

  @BeforeTest
  public void setUp() {
    try {
      WebDriverManager.chromedriver().setup();
      driver = new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.manage().window().maximize();
      driver.get("https://login.salesforce.com/?locale=in");
      loginPage = new LoginPage(driver);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  @Test
  public void invalidLogin() {
    try {
      loginPage.enterUsername("invalid.user@example.com");
      loginPage.enterPassword("WrongPassword123");
      loginPage.clickLogin();
      Assert.assertTrue(loginPage.isErrorVisible());
      Assert.assertFalse(loginPage.isLoginSuccessful());
    } catch (Exception e) {
      Assert.fail(e.getMessage());
    }
  }

  @AfterTest
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }
}
