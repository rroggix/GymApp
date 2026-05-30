package com.example.demo1.controller.admin;

import com.example.demo1.input.booking.BookingCreateForm;
import com.example.demo1.input.booking.BookingEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/booking")
public interface AdminBookingController extends AdminBaseController{

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createBooking(@Valid @ModelAttribute("form") BookingCreateForm form,
                         BindingResult bindingResult,
                         Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editBooking(
            @PathVariable int id,
            @Valid @ModelAttribute("form") BookingEditForm form,
            BindingResult bindingResult,
            Model model
            );

    @PostMapping("/{id}/delete")
    String deleteBooking(@PathVariable int id);
}
