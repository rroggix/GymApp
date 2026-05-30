package com.example.demo.controller;

import com.example.demo.service.AuthUserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class ProfileController {

    private final AuthUserService authUserService;

    public ProfileController(AuthUserService authUserService) {
        this.authUserService = authUserService;
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("userSecurity", authUserService.getUser(userDetails.getUsername()));
        return "reg/profile";
    }
}
