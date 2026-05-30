package com.example.demo.controller.adminController;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.enums.BookingStatus;
import com.example.demo.service.UserService;
import com.example.demo.service.impl.BookingServiceImpl;
import com.example.demo1.controller.admin.AdminBookingController;
import com.example.demo1.input.booking.BookingCreateForm;
import com.example.demo1.input.booking.BookingEditForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.booking.BookingCreateViewModel;
import com.example.demo1.viewModel.booking.BookingEditViewModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/booking")
public class AdminBookingControllerImpl implements AdminBookingController {

    private final BookingServiceImpl bookingServiceImpl;
    private final UserService userService;

    public AdminBookingControllerImpl(BookingServiceImpl bookingServiceImpl, UserService userService) {
        this.bookingServiceImpl = bookingServiceImpl;
        this.userService = userService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @GetMapping("/create")
    @Override
    public String createForm(Model model) {
        var viewModel = new BookingCreateViewModel(
                createBaseViewModel("Create booking"));
        List<UserDto> user = userService.findAll();

        model.addAttribute("model", viewModel);
        model.addAttribute("form", new BookingCreateForm("", String.valueOf(BookingStatus.Waiting)));
        model.addAttribute("users", user);
        return "booking/create";
    }

    @PostMapping("/create")
    @Override
    public String createBooking(@Valid @ModelAttribute("form") BookingCreateForm form, BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            List<UserDto> user = userService.findAll();
            var viewModel = new BookingCreateViewModel(
                    createBaseViewModel("Create booking")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            model.addAttribute("users", user);
            return "booking/create";
        }

        var id = bookingServiceImpl.create(Integer.parseInt(form.user()), BookingStatus.valueOf(form.status()));
        return "redirect:/booking/" + id;
    }

    @Override
    @GetMapping("/{id}/edit")
    public String editForm(int id, Model model) {
        var booking = bookingServiceImpl.find(id);
        var viewModel = new BookingEditViewModel(
                createBaseViewModel("Edit booking")
        );
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new BookingEditForm(booking.getId(), String.valueOf(booking.getUserId()), booking.getBookingStatus().name()));
        return "booking/edit";
    }

    @Override
    @PostMapping("/{id}/edit")
    public String editBooking(@PathVariable int id, @Valid @ModelAttribute("form") BookingEditForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new BookingEditViewModel(
                    createBaseViewModel("Update booking")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            return "booking/edit";
        }

        bookingServiceImpl.edit(form.id(), Integer.parseInt(form.user()), BookingStatus.valueOf(form.status()));
        return "redirect:/booking/" + id;
    }

    @Override
    @PostMapping("/{id}/delete")
    public String deleteBooking(@PathVariable int id) {
        bookingServiceImpl.deleteById(id);
        return "redirect:/booking/list";
    }
}