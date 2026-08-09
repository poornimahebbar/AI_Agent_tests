package com.salesforce.tests;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
  private final WebDriver driver;
  private final WebDriverWait wait;

  @FindBy(xpath = "//input[@id='username']")
  private WebElement username;

  @FindBy(xpath = "//input[@id='password']")
  private WebElement password;

  @FindBy(xpath = "//input[@id='Login']")
  private WebElement loginButton;

  @FindBy(xpath = "//input[@id='rememberUn']")
  private WebElement rememberMeCheckbox;

  @FindBy(xpath = "//div[@id='error']")
  private WebElement errorContainer;

  @FindBy(xpath = "//span[@id='userNavLabel']")
  private WebElement userNavLabel;

  public LoginPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    PageFactory.initElements(driver, this);
  }

  public void enterUsername(String user) throws Exception {
    try {
      wait.until(ExpectedConditions.visibilityOf(username)).clear();
      username.sendKeys(user);
    } catch (Exception e) {
      throw new Exception("Unable to enter username", e);
    }
  }

  public void enterPassword(String pass) throws Exception {
    try {
      wait.until(ExpectedConditions.visibilityOf(password)).clear();
      password.sendKeys(pass);
    } catch (Exception e) {
      throw new Exception("Unable to enter password", e);
    }
  }

  public void clickRememberMe() throws Exception {
    try {
      if (!rememberMeCheckbox.isSelected()) {
        wait.until(ExpectedConditions.elementToBeClickable(rememberMeCheckbox)).click();
      }
    } catch (Exception e) {
      throw new Exception("Unable to toggle remember me", e);
    }
  }

  public void clickLogin() throws Exception {
    try {
      wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    } catch (Exception e) {
      throw new Exception("Unable to click login", e);
    }
  }

  public boolean isErrorVisible() {
    try {
      return wait.until(ExpectedConditions.visibilityOf(errorContainer)).isDisplayed();
    } catch (Exception e) {
      return false;
    }
  }

  public String getErrorMessage() {
    try {
      return wait.until(ExpectedConditions.visibilityOf(errorContainer)).getText();
    } catch (Exception e) {
      return "";
    }
  }

  public boolean isLoginSuccessful() {
    try {
      return wait.until(ExpectedConditions.visibilityOf(userNavLabel)).isDisplayed();
    } catch (Exception e) {
      return false;
    }
  }
}
