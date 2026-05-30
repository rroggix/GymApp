package com.example.demo.controller;

import com.example.demo.model.dto.ScheduleDto;
import com.example.demo.service.ScheduleService;
import com.example.demo1.controller.schedule.ScheduleController;
import com.example.demo1.input.schedule.ScheduleSearchForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.schedule.ScheduleDetailsViewModel;
import com.example.demo1.viewModel.schedule.ScheduleListViewModel;
import com.example.demo1.viewModel.schedule.ScheduleViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/schedule")
public class ScheduleControllerImpl implements ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleControllerImpl(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    public String listSchedules(@ModelAttribute("form") ScheduleSearchForm form, Model model) {
        var searchTerm = form.searchTerm() != null ? form.searchTerm() : "";
        var page =form.page() != null ? form.page() :1;
        var size = form.size() != null ? form.size() :3;
        form = new ScheduleSearchForm(searchTerm, page, size);

        List<ScheduleDto> allSchedule = scheduleService.findAll();
        List<ScheduleDto> filteredSchedule =allSchedule.stream().
                filter(r -> r.getDateAndTime().isAfter(LocalDateTime.now())).collect(Collectors.toList());

        int totalSchedule = filteredSchedule.size();
        int start = (page-1) * size;
        int end  = Math.min(start + size, totalSchedule);
        List<ScheduleDto> paginatedSchedule = filteredSchedule.subList(start, end);

        var scheduleViewModels = paginatedSchedule.stream().map(f -> new
                ScheduleViewModel(f.getId(), f.getDateAndTime(), String.valueOf(f.getTrainerId()), String.valueOf(f.getWorkoutId()))).toList();

        var viewModel = new ScheduleListViewModel(
                createBaseViewModel("List schedule"),
                scheduleViewModels,
                (int) Math.ceil((double) totalSchedule / size)
        );

        model.addAttribute("model", viewModel);
        model.addAttribute("form", form);
        return "schedule/list";
    }



    @Override
    @GetMapping("/{id}")
    public String details(int id, Model model) {
        var schedule = scheduleService.find(id);
        var viewModel = new ScheduleDetailsViewModel(
                createBaseViewModel("Details schedule"),
                new ScheduleViewModel(schedule.getId(),
                        schedule.getDateAndTime(),
                        String.valueOf(schedule.getTrainerId()),
                        String.valueOf(schedule.getWorkoutId())
        ));
        model.addAttribute("model", viewModel);
        return "schedule/details";
    }
}
