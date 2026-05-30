package com.example.demo1.controller.user;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.user.UserSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/users")
public interface UserController extends BaseController {

    @GetMapping
    String listUsers(
            @ModelAttribute("form") UserSearchForm form,
            Model model
    );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}