package com.example.demo.controller;

import com.example.demo.service.PlayerService;
import com.example.demo.service.TrainingService;
import com.example.demo.service.VenueService;
import com.example.demo.team.Training;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/trainings")
public class TrainingWebController {

    private final TrainingService trainingService;
    private final VenueService venueService;
    private final PlayerService playerService;

    public TrainingWebController(TrainingService trainingService,
                                 VenueService venueService,
                                 PlayerService playerService) {
        this.trainingService = trainingService;
        this.venueService = venueService;
        this.playerService = playerService;
    }

    @GetMapping
    public String showTrainingList(Model model) {
        model.addAttribute("trainings", trainingService.getAll());
        return "trainings";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("training", new Training());
        model.addAttribute("venues", venueService.getByType("TRAINING"));
        model.addAttribute("players", playerService.getAll());
        return "add-training";
    }

    @PostMapping("/save")
    public String saveTraining(@ModelAttribute("training") Training training) {
        trainingService.create(training);
        return "redirect:/ui/trainings";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("training", trainingService.getById(id));
        model.addAttribute("venues", venueService.getByType("TRAINING"));
        model.addAttribute("players", playerService.getAll());
        return "edit-training";
    }

    @PostMapping("/update/{id}")
    public String updateTraining(@PathVariable("id") Long id,
                                 @ModelAttribute("training") Training training) {
        trainingService.update(id, training);
        return "redirect:/ui/trainings";
    }

    @GetMapping("/delete/{id}")
    public String deleteTraining(@PathVariable("id") Long id) {
        trainingService.delete(id);
        return "redirect:/ui/trainings";
    }
}