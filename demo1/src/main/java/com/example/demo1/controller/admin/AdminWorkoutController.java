package com.example.demo1.controller.admin;

import com.example.demo1.input.workout.WorkoutCreateForm;
import com.example.demo1.input.workout.WorkoutEditForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/workout")
public interface AdminWorkoutController extends AdminBaseController {

    @GetMapping("/create")
    String createForm(Model model);

    @PostMapping("/create")
    String createWorkout(@Valid @ModelAttribute("form") WorkoutCreateForm form,
                         BindingResult bindingResult,
                         Model model);

    @GetMapping("/{id}/edit")
    String editForm(
            @PathVariable int id,
            Model model
    );

    @PostMapping("/{id}/edit")
    String editWorkout(
            @PathVariable int id,
            @Valid @ModelAttribute("form") WorkoutEditForm form,
            BindingResult bindingResult,
            Model model
    );
}
