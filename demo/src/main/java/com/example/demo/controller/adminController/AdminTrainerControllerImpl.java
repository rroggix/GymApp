package com.example.demo.controller.adminController;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.enums.TrainerSpecialization;
import com.example.demo.service.UserService;
import com.example.demo.service.impl.TrainerServiceImpl;
import com.example.demo1.controller.admin.AdminTrainerController;
import com.example.demo1.input.trainer.TrainerCreateForm;
import com.example.demo1.input.trainer.TrainerEditForm;
import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.trainer.TrainerCreateViewModel;
import com.example.demo1.viewModel.trainer.TrainerEditViewModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/trainer")
public class AdminTrainerControllerImpl implements AdminTrainerController {

    private final TrainerServiceImpl trainerServiceImpl;
    private final UserService userService;

    public AdminTrainerControllerImpl(TrainerServiceImpl trainerServiceImpl, UserService userService) {
        this.trainerServiceImpl = trainerServiceImpl;
        this.userService = userService;
    }

    @Override
    public BaseViewModel createBaseViewModel(String title) {
        return new BaseViewModel(title);
    }

    @GetMapping("/create")
    @Override
    public String createForm(Model model) {
        var viewModel = new TrainerCreateViewModel(
                createBaseViewModel("Create trainer"));
        List<UserDto> user = userService.findAll();

        model.addAttribute("model", viewModel);
        model.addAttribute("form", new TrainerCreateForm("", ""));
        model.addAttribute("users", user);
        return "trainer/create";
    }

    @PostMapping("/create")
    @Override
    public String createTrainer(@Valid @ModelAttribute("form") TrainerCreateForm form, BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            List<UserDto> user = userService.findAll();
            var viewModel = new TrainerCreateViewModel(
                    createBaseViewModel("Create trainer")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            model.addAttribute("users", user);
            return "trainer/create";
        }

        var id = trainerServiceImpl.create(form.name(), TrainerSpecialization.valueOf(form.specialization()));
        return "redirect:/trainer/" + id;
    }

    @Override
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        var trainer = trainerServiceImpl.find(id);
        var viewModel = new TrainerEditViewModel(
                createBaseViewModel("Edit trainer")
        );
        model.addAttribute("model", viewModel);
        model.addAttribute("form", new TrainerEditForm(trainer.getId(), trainer.getName(), trainer.getTrainerSpecialization().name()));
        return "trainer/edit";
    }

    @Override
    @PostMapping("/{id}/edit")
    public String editTrainer(@PathVariable int id, @Valid @ModelAttribute("form") TrainerEditForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            var viewModel = new TrainerEditViewModel(
                    createBaseViewModel("Update trainer")
            );
            model.addAttribute("model", viewModel);
            model.addAttribute("form", form);
            return "trainer/edit";
        }

        trainerServiceImpl.edit(form.id(), form.name(), TrainerSpecialization.valueOf(form.specialization()));
        return "redirect:/trainer/" + id;
    }

    @Override
    @PostMapping("/{id}/delete")
    public String deleteTrainer(@PathVariable int id) {
        trainerServiceImpl.deleteById(id);
        return "redirect:/trainer";
    }
}
