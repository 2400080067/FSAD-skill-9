package com.example.springmvcdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.springmvcdemo.model.User;

@Controller
public class HomeController {

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "home";
    }

    @PostMapping("/submit")
    public String submitForm(@ModelAttribute User user, Model model) {

        model.addAttribute("name", user.getName());
        model.addAttribute("age", user.getAge());

        return "result";
    }
}	