package com.example.demo.controller;

import com.example.demo.model.dto.UserDto;
import com.example.demo.service.UserService;
import com.example.demo1.controller.user.UserController;
import com.example.demo1.input.user.UserSearchForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.user.UserDetailsViewModel;
import com.example.demo1.viewModel.user.UserListViewModel;
import com.example.demo1.viewModel.user.UserViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/users")
public class UserControllerImpl implements UserController {

    private final UserService userService;

    public UserControllerImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    @GetMapping("/list")
    public String listUsers(@ModelAttribute("form") UserSearchForm form, Model model) {
        var searchTerm = form.searchTerm() != null ? form.searchTerm() : "";
        var page = form.page() != null ? form.page() : 1;
        var size = form.size() != null ? form.size() : 3;
        form = new UserSearchForm(searchTerm, page, size);

        List<UserDto> allUsers = userService.findAll();
        List<UserDto> filteredUsers = allUsers.stream()
                .filter(r -> r.getName().toLowerCase().contains(searchTerm.toLowerCase()))
                .collect(Collectors.toList());
        int totalUsers = filteredUsers.size();
        int start = (page - 1) * size;
        int end = Math.min(start + size, totalUsers);
        List<UserDto> paginatedUsers = filteredUsers.subList(start, end);

        var userViewModels = paginatedUsers.stream().map(f -> new
                UserViewModel(f.getId(), f.getName(), f.getSurname(), f.getEmail())).toList();

        var viewModel = new UserListViewModel(
                createBaseViewModel("List users"),
                userViewModels,
                (int) Math.ceil((double) totalUsers / size)
        );
        model.addAttribute("model", viewModel);
        model.addAttribute("form", form);
        return "user/list";
    }

    @Override
    @GetMapping("/{id}")
    public String details(int id, Model model) {
        var user = userService.find(id);
        var viewModel = new UserDetailsViewModel(
                createBaseViewModel("Details user"),
                new UserViewModel(user.getId(),
                        user.getName(),
                        user.getSurname(),
                        user.getEmail())
        );
        model.addAttribute("model", viewModel);
        return "user/details";
    }
}
