package com.example.demo1.controller.payment;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.payment.PaymentSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/payments")
public interface PaymentController extends BaseController {

    @GetMapping
    String listPayments(
            @ModelAttribute("form") PaymentSearchForm form,
            Model model
    );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}