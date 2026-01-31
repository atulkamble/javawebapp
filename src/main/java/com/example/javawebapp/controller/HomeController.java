package com.example.javawebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Welcome to Java Web App!");
        model.addAttribute("description", "This is a Spring Boot web application deployed to Azure.");
        return "home";
    }
}
