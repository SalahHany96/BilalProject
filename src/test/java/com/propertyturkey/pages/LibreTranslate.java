package com.propertyturkey.pages;

import okhttp3.*;
import org.json.JSONObject;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class LibreTranslate {
    
    public static String translateToArabic(String inputText) throws IOException {
        // Use a simple translation service that's more reliable
        String translatedText = translateUsingMyMemoryAPI(inputText);
        if (translatedText != null && !translatedText.isEmpty()) {
            return translatedText;
        }
        
        // Fallback to a simple mapping for common property terms
        return translateUsingSimpleMapping(inputText);
    }
    
    private static String translateUsingMyMemoryAPI(String inputText) {
        try {
            OkHttpClient client = new OkHttpClient();
            
            // Encode the text for URL
            String encodedText = URLEncoder.encode(inputText, StandardCharsets.UTF_8.toString());
            String url = "https://api.mymemory.translated.net/get?q=" + encodedText + "&langpair=en|ar";
            
            Request request = new Request.Builder()
                    .url(url)
                    .get()
                    .build();
            
            try (Response response = client.newCall(request).execute()) {
                if (response.isSuccessful()) {
                    String responseString = response.body().string();
                    System.out.println("MyMemory API response: " + responseString);
                    
                    JSONObject responseJson = new JSONObject(responseString);
                    JSONObject responseData = responseJson.getJSONObject("responseData");
                    String translatedText = responseData.getString("translatedText");
                    
                    System.out.println("Translated text: " + translatedText);
                    return translatedText;
                }
            }
        } catch (Exception e) {
            System.out.println("MyMemory API failed: " + e.getMessage());
        }
        return null;
    }
    
    private static String translateUsingSimpleMapping(String inputText) {
        // Simple mapping for common property terms
        String lowerText = inputText.toLowerCase();
        
        if (lowerText.contains("fully furnished")) {
            return "مفروشة بالكامل";
        } else if (lowerText.contains("turnkey")) {
            return "جاهزة للاستخدام";
        } else if (lowerText.contains("hotel")) {
            return "فندق";
        } else if (lowerText.contains("villa")) {
            return "فيلا";
        } else if (lowerText.contains("apartment")) {
            return "شقة";
        } else if (lowerText.contains("house")) {
            return "منزل";
        } else if (lowerText.contains("for sale")) {
            return "للبيع";
        } else if (lowerText.contains("for rent")) {
            return "للإيجار";
        } else if (lowerText.contains("luxury")) {
            return "فاخرة";
        } else if (lowerText.contains("sea view")) {
            return "إطلالة على البحر";
        } else if (lowerText.contains("mountain view")) {
            return "إطلالة على الجبل";
        } else if (lowerText.contains("island")) {
            return "جزيرة";
        }
        
        // If no specific mapping, return a generic translation
        return "عقار " + inputText;
    }
} 