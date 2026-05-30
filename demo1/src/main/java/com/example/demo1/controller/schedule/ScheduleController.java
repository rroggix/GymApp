package com.example.demo1.controller.schedule;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.schedule.ScheduleSearchForm;
import com.example.demo1.input.trainer.TrainerSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/schedules")
public interface ScheduleController extends BaseController {

    @GetMapping
    String listSchedules(
            @ModelAttribute("form") ScheduleSearchForm form,
            Model model
    );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}
