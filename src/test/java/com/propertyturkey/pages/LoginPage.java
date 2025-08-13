package com.propertyturkey.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    @FindBy(xpath = "//div[@class=\" card scale\"]")
    private WebElement cardScaleElement;
    // Page locators
    @FindBy(id = "email")
    private WebElement emailField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "login_btn")
    private WebElement loginButton;
    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    // Page methods
    public void navigateToLoginPage() {
        driver.get("https://pms.propertyturkey.com/");
    }
    
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailField));
        emailField.clear();
        emailField.sendKeys(email);
    }
    
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }
    
    public void login(String email, String password) {
        try{
            enterEmail(email);
            enterPassword(password);
            clickLoginButton();
            Assert.assertTrue(cardScaleElement.isDisplayed());
            System.out.println("success");
        }
        catch (Exception e){
            enterEmail(email);
            enterPassword(password);
            clickLoginButton();
            Assert.assertTrue(cardScaleElement.isDisplayed());
        }

    }
    
    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(emailField)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
