package com.example.demo1.controller.admin;

import com.example.demo1.input.schedule.ScheduleCreateForm;
import com.example.demo1.input.schedule.ScheduleEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/schedule")
public interface AdminScheduleController extends AdminBaseController {

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createSchedule(@Valid @ModelAttribute("form") ScheduleCreateForm form,
                          BindingResult bindingResult,
                          Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editSchedule(
            @PathVariable int id,
            @Valid @ModelAttribute("form") ScheduleEditForm form,
            BindingResult bindingResult,
            Model model
    );

    @PostMapping("/{id}/delete")
    String deleteSchedule(@PathVariable int id);
}
