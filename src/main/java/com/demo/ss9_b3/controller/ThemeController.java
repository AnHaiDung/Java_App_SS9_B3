package com.demo.ss9_b3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Scanner;

public class ThemeController {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("theme", theme);
        themeCookie.setMaxAge(30 * 24 * 60 * 60);
        themeCookie.setHttpOnly(true);
        response.addCookie(themeCookie);
        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(@CookieValue(value = "theme", defaultValue = "light") String theme, Model model) {
        model.addAttribute("theme", theme);
        return "home-page";
    }
}
