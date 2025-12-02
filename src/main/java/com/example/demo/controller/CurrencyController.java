package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;
import java.util.LinkedHashMap;

@Controller
public class CurrencyController {

    private final Map<String, Double> exchangeRates = new LinkedHashMap<>();
    private final Map<String, String> currencyNames = new LinkedHashMap<>();

    public CurrencyController() {
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("GBP", 0.73);
        exchangeRates.put("JPY", 110.0);
        exchangeRates.put("RUB", 75.0);
        exchangeRates.put("CNY", 6.45);

        currencyNames.put("USD", "Доллар США");
        currencyNames.put("EUR", "Евро");
        currencyNames.put("GBP", "Фунт стерлингов");
        currencyNames.put("JPY", "Японская иена");
        currencyNames.put("RUB", "Российский рубль");
        currencyNames.put("CNY", "Китайский юань");
    }

    @GetMapping("/currency")
    public String showCurrencyConverter(Model model) {
        model.addAttribute("currencies", currencyNames);
        return "currency";
    }

    @PostMapping("/convert")
    public String convertCurrency(
            @RequestParam("amount") double amount,
            @RequestParam("fromCurrency") String fromCurrency,
            @RequestParam("toCurrency") String toCurrency,
            Model model) {

        double result = 0;
        String error = null;

        try {
            double amountInUSD = amount / exchangeRates.get(fromCurrency);
            result = amountInUSD * exchangeRates.get(toCurrency);
            result = Math.round(result * 100.0) / 100.0;

        } catch (Exception e) {
            error = "Ошибка при конвертации: " + e.getMessage();
        }

        String fromCurrencyName = currencyNames.get(fromCurrency);
        String toCurrencyName = currencyNames.get(toCurrency);

        model.addAttribute("amount", amount);
        model.addAttribute("fromCurrency", fromCurrency);
        model.addAttribute("toCurrency", toCurrency);
        model.addAttribute("fromCurrencyName", fromCurrencyName);
        model.addAttribute("toCurrencyName", toCurrencyName);
        model.addAttribute("result", result);
        model.addAttribute("error", error);
        model.addAttribute("currencies", currencyNames);

        return "currency";
    }
}