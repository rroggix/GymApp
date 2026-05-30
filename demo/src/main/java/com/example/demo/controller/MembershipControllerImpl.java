package com.example.demo.controller;

import com.example.demo.model.dto.MembershipDto;
import com.example.demo.service.MembershipService;
import com.example.demo1.controller.membership.MembershipController;
import com.example.demo1.input.membership.MembershipSearchForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.membership.MembershipDetailsViewModel;
import com.example.demo1.viewModel.membership.MembershipListViewModel;
import com.example.demo1.viewModel.membership.MembershipViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/membership")
public class MembershipControllerImpl implements MembershipController {

    private final MembershipService membershipService;

    public MembershipControllerImpl(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    @GetMapping("/list")
    public String listMemberships(@ModelAttribute("form") MembershipSearchForm form, Model model) {
        var searchTerm = form.searchTerm() != null ? form.searchTerm() : "";
        var page = form.page() != null ? form.page() : 1;
        var size = form.size() != null ? form.size() : 3;
        form = new MembershipSearchForm(searchTerm, page, size);

        List<MembershipDto> allMemberships = membershipService.findAll();
        List<MembershipDto> filteredMembership = allMemberships.stream()
                .filter(r -> r.getStartDate().isAfter(LocalDateTime.now())).toList();

        int totalMemberships = filteredMembership.size();
        int start = (page - 1) * size;
        int end = Math.min(start + size, totalMemberships);
        List<MembershipDto> paginatedMemberships = filteredMembership.subList(start, end);

        var membershipViewModels = paginatedMemberships.stream()
                .map(f -> new MembershipViewModel(f.getId(), String.valueOf(f.getUserId()), f.getMembershipStatus().name(), f.getStartDate(),
                        f.getEndTime(), String.valueOf(f.getPaymentId()))).toList();

        var viewModel = new MembershipListViewModel(
                createBaseViewModel("List membership"),
                membershipViewModels,
                (int) Math.ceil((double) totalMemberships / size
                ));
        model.addAttribute("model", viewModel);
        model.addAttribute("form", form);
        return "membership/list";
    }

    @Override
    @GetMapping("/{id}")
    public String details(int id, Model model) {
        var membership = membershipService.find(id);
        var viewModel = new MembershipDetailsViewModel(
                createBaseViewModel("Details membership"),
                new MembershipViewModel(membership.getId(),
                        String.valueOf(membership.getUserId()),
                        membership.getMembershipStatus().name(),
                        membership.getStartDate(),
                        membership.getEndTime(),
                        String.valueOf(membership.getPaymentId())
        ));
                model.addAttribute("model", viewModel);
        return "membership/details";
    }
}
