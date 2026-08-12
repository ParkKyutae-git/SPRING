package com.global.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.global.test.service.CalculatorService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class CalculatorController {

    private CalculatorService calculatorService;

    @GetMapping("/calculate/add")
    public String add(@RequestParam("a") int a, @RequestParam("b") int b, Model model) {
        int result = calculatorService.add(a, b);
        model.addAttribute("result", result);
        return "calculator/result";
    }
}