package com.example.demo.controller.adminController;

import com.example.demo.model.dto.UserDto;
import com.example.demo.service.UserService;
import com.example.demo.service.impl.ScheduleServiceImpl;
import com.example.demo1.controller.admin.AdminScheduleController;
import com.example.demo1.input.schedule.ScheduleCreateForm;
import com.example.demo1.input.schedule.ScheduleEditForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.schedule.ScheduleCreateViewModel;
import com.example.demo1.viewModel.schedule.ScheduleEditViewModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin/schedule")
public class AdminScheduleControllerImpl implements AdminScheduleController {

    private final ScheduleServiceImpl scheduleServiceImpl;
    private final UserService userService;

    public AdminScheduleControllerImpl(ScheduleServiceImpl scheduleServiceImpl, UserService userService) {
        this.scheduleServiceImpl = scheduleServiceImpl;
        this.userService = userService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @GetMapping("/create")
    @Override
    public String createForm(Model model) {
        var viewModel = new ScheduleCreateViewModel(
                createBaseViewModel("Create schedule"));
        List<UserDto> user = userService.findAll();

        model.addAttribute("model", viewModel);
        model.addAttribute("form", new ScheduleCreateForm(LocalDateTime.now(), "", ""));
        model.addAttribute("users", user);
        return "schedule/create";
    }

    @PostMapping("/create")
    @Override
    public String createSchedule(@Valid @ModelAttribute("form") ScheduleCreateForm form, BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            List<UserDto> user = userService.findAll();
            var viewModel = new ScheduleCreateViewModel(
                    createBaseViewModel("Create schedule")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            model.addAttribute("users", user);
            return "schedule/create";
        }

        var id = scheduleServiceImpl.create(form.dateAndTime(), Integer.parseInt(form.trainer()), Integer.parseInt(form.workout()));
        return "redirect:/schedule/" + id;
    }

    @Override
    @GetMapping("/{id}/edit")
    public String editForm(int id, Model model) {
        var schedule = scheduleServiceImpl.find(id);
        var viewModel = new ScheduleEditViewModel(
                createBaseViewModel("Edit schedule")
        );
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new ScheduleEditForm(schedule.getId(), schedule.getDateAndTime(), String.valueOf(schedule.getTrainerId()), String.valueOf(schedule.getWorkoutId())));
        return "schedule/edit";
    }

    @Override
    @PostMapping("/{id}/edit")
    public String editSchedule(@PathVariable int id, @Valid @ModelAttribute("form") ScheduleEditForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new ScheduleEditViewModel(
                    createBaseViewModel("Update schedule")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            return "schedule/edit";
        }

        scheduleServiceImpl.edit(form.id(), form.dateAndTime(), Integer.parseInt(form.trainer()), Integer.parseInt(form.workout()));
        return "redirect:/schedule/" + id;
    }

    @Override
    @PostMapping("/{id}/delete")
    public String deleteSchedule(@PathVariable int id) {
        scheduleServiceImpl.deleteById(id);
        return "redirect:/schedule";
    }
}
