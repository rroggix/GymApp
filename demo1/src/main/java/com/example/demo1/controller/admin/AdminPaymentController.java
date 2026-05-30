package com.example.demo1.controller.admin;

import com.example.demo1.input.payment.PaymentCreateForm;
import com.example.demo1.input.payment.PaymentEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/payment")
public interface AdminPaymentController extends AdminBaseController {

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createPayment(@Valid @ModelAttribute("form") PaymentCreateForm form,
                            BindingResult bindingResult,
                            Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editPayment(
            @PathVariable int id,
            @Valid @ModelAttribute("form") PaymentEditForm form,
            BindingResult bindingResult,
            Model model
    );
}
