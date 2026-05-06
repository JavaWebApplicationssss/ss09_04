package com.example.ss09_04.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {

    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String theme,
            HttpServletResponse response
    ){
        // validate dữ liệu
        if(!theme.equals("light") && !theme.equals("dark")){
            theme="light";
        }

        Cookie cookie = new Cookie("theme",theme);

        // 30 ngày
        cookie.setMaxAge(60*60*24*30);
        // chống XSS
        cookie.setHttpOnly(true);
        // nếu dùng https
        cookie.setSecure(true);
        // thêm SameSite để chống CSRF
        cookie.setPath("/");
        response.addCookie(cookie);

        return "redirect:/";
    }
    @GetMapping("/")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {

        // Validate lại lần nữa (double check)
        if (!theme.equals("light") && !theme.equals("dark")) {
            theme = "light";
        }

        model.addAttribute("theme", theme);

        return "home";
    }
}


