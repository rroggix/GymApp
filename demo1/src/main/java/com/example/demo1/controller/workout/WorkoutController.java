package com.example.demo1.controller.workout;

import com.example.demo1.controller.BaseController;
import com.example.demo1.input.workout.WorkoutSearchForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/workouts")
public interface WorkoutController extends BaseController {

    @GetMapping
    String listWorkouts(
            @ModelAttribute("form") WorkoutSearchForm form,
            Model model
    );

    @GetMapping("/{id}")
    String details(
            @PathVariable int id,
            Model model
    );
}
