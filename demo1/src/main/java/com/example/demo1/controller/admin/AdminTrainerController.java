package com.example.demo1.controller.admin;

import com.example.demo1.input.trainer.TrainerCreateForm;
import com.example.demo1.input.trainer.TrainerEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/trainer")
public interface AdminTrainerController extends AdminBaseController {

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createTrainer(@Valid @ModelAttribute("form") TrainerCreateForm form,
                         BindingResult bindingResult,
                         Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editTrainer(
            @PathVariable int id,
            @Valid @ModelAttribute("form") TrainerEditForm form,
            BindingResult bindingResult,
            Model model
    );

    @PostMapping("/{id}/delete")
    String deleteTrainer(@PathVariable int id);
}
