package com.example.demo.controller;

import com.example.demo.model.dto.BookingDto;
import com.example.demo.service.BookingService;
import com.example.demo1.controller.booking.BookingController;
import com.example.demo1.input.booking.BookingSearchForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.booking.BookingDetailsViewModel;
import com.example.demo1.viewModel.booking.BookingListViewModel;
import com.example.demo1.viewModel.booking.BookingViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/booking")
public class BookingControllerImpl implements BookingController {

    private final BookingService bookingService;

    public BookingControllerImpl(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    @GetMapping("/list")
    public String listBookings(@ModelAttribute("form") BookingSearchForm form, Model model) {
        var searchTerm = form.searchTerm() != null ? form.searchTerm() : "";
        var page = form.page() != null ? form.page() : 1;
        var size = form.size() != null ? form.size() : 3;
        form = new BookingSearchForm(searchTerm, page, size);

        List<BookingDto> allBookings = bookingService.findAll();
        List<BookingDto> filteredBooking = allBookings.stream()
                .filter(r -> r.getBookingStatus().name().toLowerCase().contains(searchTerm.toLowerCase())).toList();

        int totalBooking = filteredBooking.size();
        int start = (page - 1) * size;
        int end = Math.min(start + size, totalBooking);
        List<BookingDto> paginatedBooking = filteredBooking.subList(start, end);

        var bookingViewModels = paginatedBooking.stream()
                .map(f -> new BookingViewModel(f.getId(), String.valueOf(f.getUserId()), f.getBookingStatus().name())).toList();
        var viewModel = new BookingListViewModel(
                createBaseViewModel("List bookings"),
                bookingViewModels,
                (int) Math.ceil((double) totalBooking / size)
        );

        model.addAttribute("model", viewModel);
        model.addAttribute("form", form);
        return "booking/list";
    }

    @GetMapping("/{id}")
    @Override
    public String details(int id, Model model) {
        var booking = bookingService.find(id);
        var viewModel = new BookingDetailsViewModel(
                createBaseViewModel("Details Bookingd"),
                new BookingViewModel(booking.getId(),
                        String.valueOf(booking.getUserId()),
                        booking.getBookingStatus().name()));
        model.addAttribute("model", viewModel);
        return "booking/details";
    }
}
