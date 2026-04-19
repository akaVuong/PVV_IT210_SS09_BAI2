package com.restaurant.ex2.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            @CookieValue(name = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model) {

        if ("Khách lạ".equals(guestName)) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }
        return "home-page";
    }
}