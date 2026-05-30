package com.example.demo1.controller;

import com.example.demo1.input.SignInInputModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/login")
public interface LoginController extends BaseController{

    @GetMapping()
    String getSignInPage();

    @PostMapping()
    String signIn(SignInInputModel inInputModel);
}
