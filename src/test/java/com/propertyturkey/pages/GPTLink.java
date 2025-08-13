package com.propertyturkey.pages;
import okhttp3.*;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class GPTLink {
    private static final String API_KEY = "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";
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";

    public static String translateToArabic(String inputText) throws Exception {
        OkHttpClient client = new OkHttpClient();

        JSONObject message = new JSONObject();
        message.put("role", "user");
        message.put("content", "Translate this to Arabic: " + inputText);

        JSONObject payload = new JSONObject();
        payload.put("model", "gpt-3.5-turbo");
        payload.put("messages", new org.json.JSONArray().put(message));

        RequestBody body = RequestBody.create(payload.toString(), MediaType.parse("application/json"));
        Request request = new Request.Builder()
                .url(API_URL)
                .addHeader("Authorization", "Bearer " + API_KEY)
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        String responseString = response.body().string();
        System.out.println(responseString);
        
        JSONObject responseBody = new JSONObject(responseString);

        return responseBody
                .getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content");
    }
    
    public static String translateToArabicViaBrowser(WebDriver driver, String inputText) throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        // Navigate to ChatGPT
        driver.get("https://chat.openai.com/");
        
        // Wait for and click the login button
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[@id=\"conversation-header-actions\"]/div/div/button[1]")));
        loginButton.click();
        
        // Wait for email field and enter email
        WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[@id=\"react-aria9505591655-:r4:\"]/div")));
        emailField.clear();
        emailField.sendKeys("basmahassanhamed2010@gmail.com");
        
        // Click continue button
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@type='submit']")));
        continueButton.click();
        
        // Wait for password field and enter password
        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(
            By.id("password")));
        passwordField.clear();
        passwordField.sendKeys("Basmahassan@2010");
        
        // Click continue button again
        WebElement continueButton2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@type='submit']")));
        continueButton2.click();
        
        // Wait for ChatGPT to load and find the input field
        WebElement chatInput = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("textarea[placeholder*='Message']")));
        
        // Enter the translation prompt with the extracted text
        String prompt = "translate to arabic: " + inputText;
        chatInput.clear();
        chatInput.sendKeys(prompt);
        
        // Click send button
        WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("button[data-testid='send-button']")));
        sendButton.click();
        
        // Wait for response and extract it
        WebElement responseElement = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".markdown")));
        
        String translatedText = responseElement.getText();
        System.out.println("Translated text from browser: " + translatedText);
        
        return translatedText;
    }
}


