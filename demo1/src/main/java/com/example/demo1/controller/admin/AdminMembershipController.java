package com.example.demo1.controller.admin;

import com.example.demo1.input.membership.MembershipCreateForm;
import com.example.demo1.input.membership.MembershipEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/membership")
public interface AdminMembershipController extends AdminBaseController {

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createMembership(@Valid @ModelAttribute("form") MembershipCreateForm form,
                            BindingResult bindingResult,
                            Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editMembership(
            @PathVariable int id,
            @Valid @ModelAttribute("form") MembershipEditForm form,
            BindingResult bindingResult,
            Model model
    );
}
