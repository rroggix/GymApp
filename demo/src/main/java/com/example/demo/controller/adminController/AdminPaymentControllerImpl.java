package com.example.demo.controller.adminController;

import com.example.demo.model.dto.UserDto;
import com.example.demo.service.UserService;
import com.example.demo.service.impl.PaymentServiceImpl;
import com.example.demo1.controller.admin.AdminPaymentController;
import com.example.demo1.input.payment.PaymentCreateForm;
import com.example.demo1.input.payment.PaymentEditForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.payment.PaymentCreateViewModel;
import com.example.demo1.viewModel.payment.PaymentEditViewModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin/payment")
public class AdminPaymentControllerImpl implements AdminPaymentController {

    private final PaymentServiceImpl paymentServiceImpl;
    private final UserService userService;

    public AdminPaymentControllerImpl(PaymentServiceImpl paymentServiceImpl, UserService userService) {
        this.paymentServiceImpl = paymentServiceImpl;
        this.userService = userService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @GetMapping("/create")
    @Override
    public String createForm(Model model) {
        var viewModel = new PaymentCreateViewModel(
                createBaseViewModel("Create payment"));
        List<UserDto> user = userService.findAll();

        model.addAttribute("model", viewModel);
        model.addAttribute("form", new PaymentCreateForm(100, LocalDate.now()));
        model.addAttribute("users", user);
        return "payment/create";
    }

    @PostMapping("/create")
    @Override
    public String createPayment(@Valid @ModelAttribute("form") PaymentCreateForm form, BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            List<UserDto> user = userService.findAll();
            var viewModel = new PaymentCreateViewModel(
                    createBaseViewModel("Create payment")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            model.addAttribute("users", user);
            return "payment/create";
        }

        var id = paymentServiceImpl.create(form.amount(), form.date());
        return "redirect:/payment/" + id;
    }

    @Override
    @GetMapping("/{id}/edit")
    public String editForm(int id, Model model) {
        var payment = paymentServiceImpl.find(id);
        var viewModel = new PaymentEditViewModel(
                createBaseViewModel("Edit payment")
        );
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new PaymentEditForm(payment.getId(), payment.getAmount(), payment.getDate()));
        return "payment/edit";
    }

    @Override
    @PostMapping("/{id}/edit")
    public String editPayment(@PathVariable int id, @Valid @ModelAttribute("form") PaymentEditForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new PaymentEditViewModel(
                    createBaseViewModel("Update payment")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            return "payment/edit";
        }

        paymentServiceImpl.edit(form.id(), form.amount(), form.date());
        return "redirect:/payment/" + id;
    }
}
