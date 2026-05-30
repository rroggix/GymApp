package com.example.demo.controller.adminController;

import com.example.demo.service.UserService;
import com.example.demo1.controller.admin.AdminUserController;
import com.example.demo1.input.user.UserCreateForm;
import com.example.demo1.input.user.UserEditForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.user.UserCreateViewModel;
import com.example.demo1.viewModel.user.UserEditViewModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/user")
public class AdminUserControllerImpl implements AdminUserController {

    private final UserService userService;

    public AdminUserControllerImpl(UserService userService) {
        this.userService = userService;
    }

    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    @GetMapping("/create")
    public String createForm(Model model) {
        var viewModel = new UserCreateViewModel(createBaseViewModel("Create User"));
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new UserCreateForm("", "", ""));
        return "user/create";
    }

    @Override
    @PostMapping("/create")
    public String createUser(@Valid @ModelAttribute("form") UserCreateForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new UserCreateViewModel(createBaseViewModel("Create User"));
            model.addAttribute("model", viewModel);
            return "user/create";
        }
        var id = userService.create(form.name(), form.surname(), form.email());
        return "redirect:/users/" + id;
    }

    @Override
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        var user = userService.find(id);
        var viewModel = new UserEditViewModel(createBaseViewModel("Edit User"));
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new UserEditForm(user.getId(), user.getName(), user.getSurname(), user.getEmail()));
        return "user/edit";
    }

    @Override
    @PostMapping("/{id}/edit")
    public String editUser(@PathVariable int id, @Valid @ModelAttribute("form") UserEditForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new UserEditViewModel(createBaseViewModel("Edit User"));
            model.addAttribute("model", viewModel);
            return "user/edit";
        }
        userService.edit(id, form.name(), form.surname(), form.email());
        return "redirect:/users/" + id;
    }

    @Override
    @PostMapping("/{id}/delete")
    public String deleteUser(@PathVariable int id) {
        userService.deleteById(id);
        return "redirect:/users/list";
    }
}
