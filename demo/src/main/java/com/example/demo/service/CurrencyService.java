package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class CurrencyService {

    public Map<String, String> getCurrencyMap() {

        Map<String, String> currencyMap = new LinkedHashMap<>();

        currencyMap.put("USD", "United States");
        currencyMap.put("EUR", "European Union");
        currencyMap.put("GBP", "United Kingdom");
        currencyMap.put("INR", "India");
        currencyMap.put("JPY", "Japan");
        currencyMap.put("CNY", "China");
        currencyMap.put("AUD", "Australia");
        currencyMap.put("CAD", "Canada");
        currencyMap.put("CHF", "Switzerland");
        currencyMap.put("NZD", "New Zealand");
        currencyMap.put("SGD", "Singapore");
        currencyMap.put("HKD", "Hong Kong");
        currencyMap.put("AED", "United Arab Emirates");
        currencyMap.put("SAR", "Saudi Arabia");
        currencyMap.put("ZAR", "South Africa");
        
        
        
     // StringBuilder to construct response
        StringBuilder sb = new StringBuilder("World Currency List:\n\n");

        currencyMap.forEach((code, country) ->
                sb.append(code).append(" = ").append(country).append("\n"));
         System.out.println("String builder data = " +  sb.toString());
         System.out.println("END...................................................................");
         
         
         StringBuffer buffer = new StringBuffer();
         buffer.append("World Currencies:\n");

         currencyMap.forEach((currency, country) ->
                 buffer.append(currency).append(" = ").append(country).append("\n")
         );

         System.out.println("String Buffer data = " + buffer.toString());
         System.out.println("END...................................................................");
         
         

        return currencyMap;
    }
}
