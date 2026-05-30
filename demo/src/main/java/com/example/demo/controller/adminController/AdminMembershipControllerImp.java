package com.example.demo.controller.adminController;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.enums.MembershipStatus;
import com.example.demo.service.UserService;
import com.example.demo.service.impl.MembershipServiceImpl;
import com.example.demo1.controller.admin.AdminMembershipController;
import com.example.demo1.input.membership.MembershipCreateForm;
import com.example.demo1.input.membership.MembershipEditForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.membership.MembershipCreateViewModel;
import com.example.demo1.viewModel.membership.MembershipEditViewModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin/membership")
public class AdminMembershipControllerImp implements AdminMembershipController {

    private final MembershipServiceImpl membershipService;
    private final UserService userService;

    public AdminMembershipControllerImp(MembershipServiceImpl membershipService, UserService userService) {
        this.membershipService = membershipService;
        this.userService = userService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @GetMapping("/create")
    @Override
    public String createForm(Model model) {
        var viewModel = new MembershipCreateViewModel(createBaseViewModel("Create membership"));
        List<UserDto> users = userService.findAll();

        model.addAttribute("model", viewModel);
        model.addAttribute("form", new MembershipCreateForm("", "", LocalDateTime.now(), LocalDateTime.now().plusDays(30), ""));
        model.addAttribute("users", users);
        return "membership/create";
    }

    @PostMapping("/create")
    @Override
    public String createMembership(@Valid @ModelAttribute("form") MembershipCreateForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()){
            List<UserDto> users = userService.findAll();
            var viewModel = new MembershipCreateViewModel(createBaseViewModel("Create membership"));
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            model.addAttribute("users", users);
            return "membership/create";
        }
        var id = membershipService.create(Integer.parseInt(form.user()), MembershipStatus.valueOf(form.membershipStatus()), form.startDate(), form.endDate(), Integer.parseInt(form.payment()));
        return "redirect:/membership/" + id;
    }

    @GetMapping("/{id}/edit")
    @Override
    public String editForm(int id, Model model) {
        var membership = membershipService.find(id);
        var viewModel = new MembershipEditViewModel(createBaseViewModel("Edit membership"));
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new MembershipEditForm(membership.getId(), String.valueOf(membership.getUserId()), membership.getMembershipStatus().name(), membership.getStartDate(), membership.getEndTime(), String.valueOf(membership.getPaymentId())));
        return "membership/edit";
    }

    @Override
    @PostMapping("/{id}/edit")
    public String editMembership(@PathVariable int id, @Valid @ModelAttribute("form") MembershipEditForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new MembershipEditViewModel(createBaseViewModel("Create membership"));
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            return "membership/edit";
        }
        membershipService.edit(form.id(), Integer.parseInt(form.user()), MembershipStatus.valueOf(form.membershipStatus()), form.startDate(), form.endDate(), Integer.parseInt(form.payment()));
        return "redirect:/membership/" + id;
    }
}
