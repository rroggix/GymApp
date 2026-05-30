package com.example.demo1.controller.admin;

import com.example.demo1.input.membership.MembershipCreateForm;
import com.example.demo1.input.membership.MembershipEditForm;
import com.example.demo1.input.user.UserCreateForm;
import com.example.demo1.input.user.UserEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/user")
public interface AdminUserController {

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createUser(@Valid @ModelAttribute("form") UserCreateForm form,
                      BindingResult bindingResult,
                      Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editUser(
            @PathVariable int id,
            @Valid @ModelAttribute("form") UserEditForm form,
            BindingResult bindingResult,
            Model model
    );

    @PostMapping("/{id}/delete")
    String deleteUser(@PathVariable int id);
}
