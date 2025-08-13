package com.propertyturkey.stepdefinitions;

import com.propertyturkey.pages.DashboardPage;
import com.propertyturkey.pages.GPTLink;
import com.propertyturkey.pages.LoginPage;
import com.propertyturkey.pages.LibreTranslate;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginStepDefinitions {
    
    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private GPTLink GPTLink;
    public String extractedText;
    public String translatedText;
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        GPTLink = new GPTLink();

    }
    
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    @Given("I navigate to the Property Turkey login page")
    public void i_navigate_to_the_property_turkey_login_page() {
        loginPage.navigateToLoginPage();
        Assert.assertTrue("Login page should be displayed", loginPage.isLoginPageDisplayed());
    }
    
    @When("I log in with email {string} and password {string}")
    public void i_log_in_with_email_and_password(String email, String password) {
        loginPage.login(email, password);
    }
    
    @When("I click on the card scale element")
    public void i_click_on_the_card_scale_element() {
        Assert.assertTrue("Dashboard page should be displayed after login", 
                         dashboardPage.isDashboardPageDisplayed());
        dashboardPage.clickCardScaleElement();
    }
    
    @When("I click on the properties link")
    public void i_click_on_the_properties_link() {
        dashboardPage.clickPropertiesLink();
    }
    
    @Then("I should be navigated to the properties page")
    public void i_should_be_navigated_to_the_properties_page() {
        Assert.assertTrue("User should be navigated to properties page", 
                         dashboardPage.isPropertiesPageDisplayed());
        String currentUrl = dashboardPage.getCurrentUrl();
        Assert.assertTrue("URL should contain /en/admin/properties", 
                         currentUrl.contains("/en/admin/properties"));
    }
    
    @When("I click on the translate button")
    public void i_click_on_the_translate_button() throws InterruptedException {
        dashboardPage.clickTranslateButton();
    }
    
    @When("I process all continue buttons until page {string}")
    public void i_process_all_continue_buttons_until_page(String targetPage) throws Exception {
        System.out.println("Starting to process continue buttons until page: " + targetPage);
        
        // Convert target page to integer for looping
        int targetPageNum = Integer.parseInt(targetPage);
        int currentPageNum = 1;
        
        do {
            String currentPage = String.valueOf(currentPageNum);
            System.out.println("=== Processing page: " + currentPage + " ===");
            
            // Only navigate to page if it's not the first page
            if (currentPageNum > 1) {
                // Check if the page number is available to click
                if (dashboardPage.isPageNumberAvailable(currentPage)) {
                    // Click on the page number
                    dashboardPage.goToPageNumber(currentPage);
                    Thread.sleep(2000); // Wait for page to load
                } else {
                    System.out.println("Page " + currentPage + " not available, skipping...");
                    currentPageNum++;
                    continue;
                }
            }
            
            // Process all continue buttons on current page
            int totalButtons = dashboardPage.getContinueButtonCount();
            System.out.println("Found " + totalButtons + " continue buttons to process on page " + currentPage);
            
            for (int i = 0; i < totalButtons; i++) {
                try {
                    System.out.println("Processing continue button " + (i + 1) + " of " + totalButtons + " on page " + currentPage);
                    
                    // Click the continue button
                    dashboardPage.clickContinueButtonByIndex(i);
                    Thread.sleep(3000);
                    
                    // Extract text from text area
                    String extractedText = dashboardPage.extractTextFromTextArea();
                    System.out.println("Extracted text from button " + (i + 1) + ": " + extractedText);
                    
                    // Translate text to Arabic
                    String translatedText = LibreTranslate.translateToArabic(extractedText);
                    System.out.println("Translated text for button " + (i + 1) + ": " + translatedText);
                    
                    // Add translated text to Arabic textarea
                    dashboardPage.addTextToTextAsre(translatedText);
                    Thread.sleep(2000);
                    
                    // Click OK button
                    dashboardPage.clickOkButton();
                    
                    // Go back to previous page
                    dashboardPage.goBackToPreviousPage();
                    
                    System.out.println("Completed processing for continue button " + (i + 1) + " on page " + currentPage);
                    
                } catch (Exception e) {
                    System.out.println("Error processing continue button " + (i + 1) + " on page " + currentPage + ": " + e.getMessage());
                    System.out.println("Continuing with next button...");
                }
            }
            
            // Increment page number for next iteration
            currentPageNum++;
            
        } while (currentPageNum <= targetPageNum);
        
        System.out.println("Finished processing continue buttons across all pages until page " + targetPage);
    }
    
    @When("I process all translate buttons until page {string}")
    public void i_process_all_translate_buttons_until_page(String targetPage) throws Exception {
        System.out.println("Starting to process translate buttons until page: " + targetPage);
        
        // Convert target page to integer for looping
        int targetPageNum = Integer.parseInt(targetPage);
        int currentPageNum = 1;
        
        do {
            String currentPage = String.valueOf(currentPageNum);
            System.out.println("=== Processing page: " + currentPage + " ===");
            
            // Only navigate to page if it's not the first page
            if (currentPageNum > 1) {
                // Check if the page number is available to click
                if (dashboardPage.isPageNumberAvailable(currentPage)) {
                    // Click on the page number
                    dashboardPage.goToPageNumber(currentPage);
                    Thread.sleep(2000); // Wait for page to load
                } else {
                    System.out.println("Page " + currentPage + " not available, skipping...");
                    currentPageNum++;
                    continue;
                }
            }
            
            // Process all translate buttons on current page
            int totalButtons = dashboardPage.getTranslateButtonCount();
            System.out.println("Found " + totalButtons + " translate buttons to process on page " + currentPage);
            
            for (int i = 0; i < totalButtons; i++) {
                try {
                    System.out.println("Processing translate button " + (i + 1) + " of " + totalButtons + " on page " + currentPage);
                    
                    // Click the translate button
                    dashboardPage.clickTranslateButtonByIndex(i);
                    Thread.sleep(3000);
                    
                    // Extract text from text area
                    String extractedText = dashboardPage.extractTextFromTextArea();
                    System.out.println("Extracted text from translate button " + (i + 1) + ": " + extractedText);
                    
                    // Translate text to Arabic
                    String translatedText = LibreTranslate.translateToArabic(extractedText);
                    System.out.println("Translated text for translate button " + (i + 1) + ": " + translatedText);
                    
                    // Add translated text to Arabic textarea
                    dashboardPage.addTextToTextAsre(translatedText);
                    Thread.sleep(2000);
                    
                    // Click OK button
                    dashboardPage.clickOkButton();
                    
                    // Go back to previous page
                    dashboardPage.goBackToPreviousPage();
                    
                    System.out.println("Completed processing for translate button " + (i + 1) + " on page " + currentPage);
                    
                } catch (Exception e) {
                    System.out.println("Error processing translate button " + (i + 1) + " on page " + currentPage + ": " + e.getMessage());
                    System.out.println("Continuing with next button...");
                }
            }
            
            // Increment page number for next iteration
            currentPageNum++;
            
        } while (currentPageNum <= targetPageNum);
        
        System.out.println("Finished processing translate buttons across all pages until page " + targetPage);
    }
    
    @When("I extract text from text area and save to a variable")
    public void i_extract_text_from_text_area_and_save_to_a_variable() throws InterruptedException {
        extractedText = dashboardPage.extractTextFromTextArea();
        // You can store this in a class variable or use it as needed
        System.out.println("Extracted text: " + extractedText);
    }

    @And("I translate text to arabic")
    public void iTranslateTextToArabic() throws Exception {
        translatedText = com.propertyturkey.pages.GPTLink.translateToArabic(extractedText);
        System.out.println(translatedText);
    }

    @And("I add to textare")
    public void iAddToTextare() throws InterruptedException {
        dashboardPage.addTextToTextAsre(translatedText);
        Thread.sleep(3000);
    }
    
    @And("I translate text to arabic via browser")
    public void iTranslateTextToArabicViaBrowser() throws Exception {
        translatedText = GPTLink.translateToArabicViaBrowser(driver, extractedText);
        System.out.println("Browser translated text: " + translatedText);
    }
    
    @And("I translate text to arabic using LibreTranslate")
    public void iTranslateTextToArabicUsingLibreTranslate() throws Exception {
        translatedText = LibreTranslate.translateToArabic(extractedText);
        System.out.println("LibreTranslate translated text: " + translatedText);
    }
}