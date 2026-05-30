package com.example.demo.controller;

import com.example.demo.model.dto.PaymentDto;
import com.example.demo.service.PaymentService;
import com.example.demo1.controller.payment.PaymentController;
import com.example.demo1.input.payment.PaymentSearchForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.payment.PaymentDetailsViewModel;
import com.example.demo1.viewModel.payment.PaymentListViewModel;
import com.example.demo1.viewModel.payment.PaymentViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/payment")
public class PaymentControllerImpl implements PaymentController {

    private final PaymentService paymentService;

    public PaymentControllerImpl(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    @GetMapping("/list")
    public String listPayments(@ModelAttribute("form") PaymentSearchForm form, Model model) {
        var searchTerm = form.searchTerm() != null ? form.searchTerm() : "";
        var page =form.page() != null ? form.page() :1;
        var size = form.size() != null ? form.size() :3;
        form = new PaymentSearchForm(searchTerm, page, size);

        List<PaymentDto> allPayments = paymentService.findAll();
        List<PaymentDto> filteredPayments =allPayments.stream().
                filter(r -> r.getDate().isAfter(LocalDate.now())).toList();

        int totalPayments = filteredPayments.size();
        int start = (page-1) * size;
        int end  = Math.min(start + size, totalPayments);
        List<PaymentDto> paginatedPayments = filteredPayments.subList(start, end);

        var paymentViewModels = paginatedPayments.stream()
                .map(f -> new PaymentViewModel(f.getId(), f.getAmount(), f.getDate())).toList();

        var viewModel = new PaymentListViewModel(
                createBaseViewModel("List payments"),
                paymentViewModels,
                (int) Math.ceil((double) totalPayments) / size
        );
        model.addAttribute("model", viewModel);
        model.addAttribute("form", form);
        return "payment/list";
    }

    @Override
    @GetMapping("/{id}")
    public String details(int id, Model model) {
        var payment = paymentService.find(id);
        var viewModel = new PaymentDetailsViewModel(
                createBaseViewModel("Details payment"),
                new PaymentViewModel(payment.getId(),
                        payment.getAmount(),
                        payment.getDate())
        );
        model.addAttribute("model", viewModel);
        return "payment/details";
    }
}
