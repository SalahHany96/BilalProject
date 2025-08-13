package com.propertyturkey.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.List;

public class DashboardPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Page locators
    @FindBy(xpath = "//div[@class=\" card scale\"]")
    private WebElement cardScaleElement;
    
    @FindBy(xpath = "//a[@href=\"/en/admin/properties\"]")
    private WebElement propertiesLink;
    

    @FindBy( xpath = "//*[contains(text(),\"continue\")]")
    private WebElement continueButton;
    
    // Method to get all continue buttons
    public List<WebElement> getAllContinueButtons() {
        return driver.findElements(By.xpath("//span[contains(@class, 'hideMob') and contains(normalize-space(.), 'continue')]\n"));
    }
    
    // Method to get all translate buttons
    public List<WebElement> getAllTranslateButtons() {
        return driver.findElements(By.xpath("//*[contains(@class, 'hideMob') and contains(normalize-space(.), 'translate')]"));
    }


    @FindBy(id = "2")
    private WebElement englishtextArea;
    @FindBy(id = "1")
    private WebElement arabictextArea;
    @FindBy(xpath = "//button[@id=\"properties_preloader\"]")
    private WebElement saveButton;
    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    // Page methods
    public void clickCardScaleElement() {
        wait.until(ExpectedConditions.elementToBeClickable(cardScaleElement));
        cardScaleElement.click();
    }
    
    public void clickPropertiesLink() {
        wait.until(ExpectedConditions.elementToBeClickable(propertiesLink));
        propertiesLink.click();
    }
    
    public boolean isDashboardPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(cardScaleElement)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isPropertiesPageDisplayed() {
        try {
            // Wait for URL to change to properties page
            wait.until(ExpectedConditions.urlContains("/en/admin/properties"));
            return driver.getCurrentUrl().contains("/en/admin/properties");
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    public void clickTranslateButton() throws InterruptedException {
        Thread.sleep(5000);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        Thread.sleep(3000);
        continueButton.click();
    }
    
    public void clickContinueButtonByIndex(int index) throws InterruptedException {
        List<WebElement> continueButtons = getAllContinueButtons();
        System.out.println("Found " + continueButtons.size() + " continue buttons on the page");
        
        if (index < continueButtons.size()) {
            WebElement button = continueButtons.get(index);
            System.out.println("Attempting to click continue button at index: " + index);
            System.out.println("Button text: " + button.getText());
            System.out.println("Button is displayed: " + button.isDisplayed());
            System.out.println("Button is enabled: " + button.isEnabled());
            
            // Wait longer and try multiple approaches
            Thread.sleep(5000);
            
            try {
                // First try: wait for element to be clickable
                wait.until(ExpectedConditions.elementToBeClickable(button));
                button.click();
                System.out.println("Successfully clicked continue button at index: " + index);
            } catch (Exception e) {
                System.out.println("First attempt failed, trying JavaScript click: " + e.getMessage());
                try {
                    // Second try: JavaScript click
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
                    System.out.println("Successfully clicked continue button at index: " + index + " using JavaScript");
                } catch (Exception e2) {
                    System.out.println("JavaScript click also failed: " + e2.getMessage());
                    // Third try: scroll into view and click
                    try {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
                        Thread.sleep(2000);
                        button.click();
                        System.out.println("Successfully clicked continue button at index: " + index + " after scrolling");
                    } catch (Exception e3) {
                        System.out.println("All click attempts failed for button at index: " + index);
                        throw e3;
                    }
                }
            }
        } else {
            System.out.println("Continue button at index " + index + " not found. Total buttons: " + continueButtons.size());
        }
    }
    
    public int getContinueButtonCount() {
        return getAllContinueButtons().size();
    }
    
    public void clickTranslateButtonByIndex(int index) throws InterruptedException {
        List<WebElement> translateButtons = getAllTranslateButtons();
        if (index < translateButtons.size()) {
            Thread.sleep(3000);
            wait.until(ExpectedConditions.elementToBeClickable(translateButtons.get(index)));
            translateButtons.get(index).click();
            System.out.println("Clicked translate button at index: " + index);
        } else {
            System.out.println("Translate button at index " + index + " not found. Total buttons: " + translateButtons.size());
        }
    }
    
    public int getTranslateButtonCount() {
        return getAllTranslateButtons().size();
    }
    
    public String getCurrentPageNumber() {
        try {
            WebElement pageElement = driver.findElement(By.xpath("//span[@class='ng-binding' and contains(text(), '')]"));
            String pageText = pageElement.getText();
            System.out.println("Current page text: " + pageText);
            return pageText;
        } catch (Exception e) {
            System.out.println("Could not find current page number: " + e.getMessage());
            return "1";
        }
    }
    
    public boolean isTargetPageReached(String targetPage) {
        String currentPage = getCurrentPageNumber();
        System.out.println("Current page: " + currentPage + ", Target page: " + targetPage);
        return currentPage.equals(targetPage);
    }
    
    public void goToPageNumber(String pageNumber) throws InterruptedException {
        try {
            WebElement pageButton = driver.findElement(By.xpath("//span[@class='ng-binding' and text()='" + pageNumber + "']"));
            wait.until(ExpectedConditions.elementToBeClickable(pageButton));
            pageButton.click();
            System.out.println("Clicked page number button: " + pageNumber);
            Thread.sleep(3000); // Wait for page to load
        } catch (Exception e) {
            System.out.println("Could not find or click page number button " + pageNumber + ": " + e.getMessage());
            throw e;
        }
    }
    
    public boolean isPageNumberAvailable(String pageNumber) {
        try {
            WebElement pageButton = driver.findElement(By.xpath("//span[@class='ng-binding' and text()='" + pageNumber + "']"));
            return pageButton.isDisplayed() && pageButton.isEnabled();
        } catch (Exception e) {
            System.out.println("Page number " + pageNumber + " not available: " + e.getMessage());
            return false;
        }
    }
    
    public void clickOkButton() throws InterruptedException {
        WebElement okButton = driver.findElement(By.xpath("//*[contains(text(), 'OK')]"));
        wait.until(ExpectedConditions.elementToBeClickable(okButton));
        okButton.click();
        System.out.println("Clicked OK button");
        Thread.sleep(2000);
    }
    
    public void goBackToPreviousPage() throws InterruptedException {
        driver.navigate().back();
        System.out.println("Navigated back to previous page");
        Thread.sleep(2000);
    }
    
    public String extractTextFromTextArea() throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(englishtextArea));
        Thread.sleep(3000);
        return englishtextArea.getAttribute("value");
    }
    public void addTextToTextAsre(String text){
        arabictextArea.clear();
        arabictextArea.sendKeys(text);
        saveButton.click();
    }
} 