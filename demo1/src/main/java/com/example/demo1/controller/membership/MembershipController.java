package com.example.demo1.controller.membership;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.membership.MembershipSearchForm;
import com.example.demo1.input.trainer.TrainerSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/memberships")
public interface MembershipController extends BaseController {

    @GetMapping
    String listMemberships(
            @ModelAttribute("form") MembershipSearchForm form,
            Model model
    );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}