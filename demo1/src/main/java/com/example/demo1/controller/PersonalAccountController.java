package com.example.demo1.controller;

import com.example.demo1.input.UpdateUserAccountInputModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/account")
public interface PersonalAccountController {

    @GetMapping()
    String getAccount();

    @PatchMapping("/update")
    String updateAccount(UpdateUserAccountInputModel updateUserAccount);


}
