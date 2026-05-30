package com.example.demo.controller;

import com.example.demo.model.dto.TrainerDto;
import com.example.demo.service.TrainerService;
import com.example.demo1.controller.trainer.TrainerController;
import com.example.demo1.input.trainer.TrainerSearchForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.trainer.TrainerDetailsViewModel;
import com.example.demo1.viewModel.trainer.TrainerListViewModel;
import com.example.demo1.viewModel.trainer.TrainerViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/trainer")
public class TrainerControllerImpl implements TrainerController {

    private final TrainerService trainerService;

    public TrainerControllerImpl(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @Override
    public String listTrainers(TrainerSearchForm form, Model model) {
        var searchTerm = form.searchTerm() != null ? form.searchTerm() : "";
        var page = form.page() != null ? form.page() : 1;
        var size = form.size() != null ? form.size() : 3;
        form = new TrainerSearchForm(searchTerm, page, size);

        List<TrainerDto> allTrainer = trainerService.findAll();
        List<TrainerDto> filteredTrainer = allTrainer.stream().
                filter(r -> r.getName().toLowerCase().contains(searchTerm.toLowerCase())).toList();

        int totalTrainer = filteredTrainer.size();
        int start = (page - 1) * size;
        int end = Math.min(start + size, totalTrainer);
        List<TrainerDto> paginatedTrainer = filteredTrainer.subList(start, end);

        var trainerViewModels = paginatedTrainer.stream().map(f -> new TrainerViewModel(
                f.getId(), f.getName(), f.getTrainerSpecialization().name())).toList();

        var viewModel = new TrainerListViewModel(
                createBaseViewModel("List trainer"),
                trainerViewModels,
                (int) Math.ceil((double) totalTrainer / size));

        model.addAttribute("model", viewModel);
        model.addAttribute("form", form);
        return "trainer/list";
    }

    @Override
    @GetMapping("/{id}")
    public String details(int id, Model model) {
        var trainer = trainerService.find(id);
        var viewModel = new TrainerDetailsViewModel(
                createBaseViewModel("Details trainer"),
                new TrainerViewModel(trainer.getId(),
                        trainer.getName(),
                        trainer.getTrainerSpecialization().name())
        );
        model.addAttribute("model", viewModel);
        return "trainer/details";
    }
}
