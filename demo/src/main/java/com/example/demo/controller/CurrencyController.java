package com.example.demo.controller;

import com.example.demo.service.CurrencyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/api/currencies")
    public Map<String, String> getCurrencies() {
        return currencyService.getCurrencyMap();
    }
}
