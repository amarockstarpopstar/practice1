package com.example.practice_1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    // Calculator operations
    @GetMapping("/calculator")
    public String showCalculator(Model model) {
        model.addAttribute("result", "");
        return "calculator";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam double num1, 
                           @RequestParam double num2, 
                           @RequestParam String operation, 
                           Model model) {
        double result = 0;
        String operator = "";
        
        switch (operation) {
            case "add":
                result = num1 + num2;
                operator = "+";
                break;
            case "subtract":
                result = num1 - num2;
                operator = "-";
                break;
            case "multiply":
                result = num1 * num2;
                operator = "*";
                break;
            case "divide":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    model.addAttribute("error", "Деление на ноль невозможно!");
                    model.addAttribute("result", "");
                    model.addAttribute("num1", num1);
                    model.addAttribute("num2", num2);
                    model.addAttribute("operation", operation);
                    return "calculator";
                }
                operator = "/";
                break;
        }
        
        model.addAttribute("result", result);
        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operator", operator);
        return "calculator";
    }

    // Currency converter
    @GetMapping("/currency")
    public String showCurrencyConverter(Model model) {
        model.addAttribute("result", "");
        return "currency";
    }

    @PostMapping("/convert")
    public String convertCurrency(@RequestParam double amount, 
                                 @RequestParam String currency, 
                                 Model model) {
        // Exchange rates (as of Nov 14, 2025) - hypothetical rates
        double rate = 1.0; // RUB to RUB
        
        if ("USD".equals(currency)) {
            rate = 0.011; // 1 RUB = 0.011 USD
        } else if ("EUR".equals(currency)) {
            rate = 0.010; // 1 RUB = 0.010 EUR
        } else if ("GBP".equals(currency)) {
            rate = 0.0085; // 1 RUB = 0.0085 GBP
        } else if ("CNY".equals(currency)) {
            rate = 0.080; // 1 RUB = 0.080 CNY
        }
        
        double result = amount * rate;
        model.addAttribute("result", String.format("%.2f", result));
        model.addAttribute("amount", amount);
        model.addAttribute("currency", currency);
        return "currency";
    }
}