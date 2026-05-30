package com.example.demo.controller;

import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.service.AuthUserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/userSecurity")
public class UserSecurityController {

    private final AuthUserService authUserService;

    public UserSecurityController(AuthUserService authUserService) {
        this.authUserService = authUserService;
    }

    @GetMapping("/login")
    public String login(@RequestParam(required = false) Boolean registered,
                        @RequestParam(required = false) Boolean logout,
                        Model model) {
        model.addAttribute("registered", Boolean.TRUE.equals(registered));
        model.addAttribute("loggedOut", Boolean.TRUE.equals(logout));
        return "reg/login";
    }

    @GetMapping("/login-error")
    public String loginError(Model model) {
        model.addAttribute("badCredentials", true);
        return "reg/login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        if (!model.containsAttribute("userSecurityRegistrationDto")) {
            model.addAttribute("userSecurityRegistrationDto", new UserRegistrationDto());
        }
        return "reg/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("userSecurityRegistrationDto") UserRegistrationDto registrationDto,
                           BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "reg/register";
        }

        try {
            authUserService.register(registrationDto);
        } catch (RuntimeException exception) {
            switch (exception.getMessage()) {
                case "login.used" ->
                        bindingResult.rejectValue("login", "login.used", "This login is already taken");
                case "email.used" ->
                        bindingResult.rejectValue("email", "email.used", "This email is already in use");
                case "passwords.match" ->
                        bindingResult.rejectValue("confirmPassword", "passwords.match", "Passwords do not match");
                default -> bindingResult.reject("registration.error", "Registration failed");
            }
            return "reg/register";
        }

        return "redirect:/userSecurity/login?registered=true";
    }
}
