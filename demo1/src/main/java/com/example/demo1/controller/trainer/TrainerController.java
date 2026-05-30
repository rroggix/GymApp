package com.example.demo1.controller.trainer;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.trainer.TrainerSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/trainers")
public interface TrainerController extends BaseController {

    @GetMapping
    String listTrainers(
            @ModelAttribute("form") TrainerSearchForm form,
            Model model
            );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}
