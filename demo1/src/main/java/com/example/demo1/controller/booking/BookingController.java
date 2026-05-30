package com.example.demo1.controller.booking;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.booking.BookingSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/bookings")
public interface BookingController extends BaseController {

    @GetMapping
    String listBookings(
            @ModelAttribute("form") BookingSearchForm form,
            Model model
    );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}