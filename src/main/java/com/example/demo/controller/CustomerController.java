package com.example.demo.controller;

import com.example.demo.service.MatchGameService;
import com.example.demo.service.PlayerService;
import com.example.demo.service.TrainingService;
import com.example.demo.service.VolleyballTeamService;
import com.example.demo.team.VolleyballTeam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CustomerController {

    private final VolleyballTeamService teamService;
    private final PlayerService playerService;
    private final MatchGameService matchService;
    private final TrainingService trainingService;

    public CustomerController(VolleyballTeamService teamService,
                              PlayerService playerService,
                              MatchGameService matchService,
                              TrainingService trainingService) {
        this.teamService = teamService;
        this.playerService = playerService;
        this.matchService = matchService;
        this.trainingService = trainingService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<VolleyballTeam> teams = teamService.getAll();
        model.addAttribute("team", teams.isEmpty() ? null : teams.get(0));
        model.addAttribute("players", playerService.getAll());
        model.addAttribute("matches", matchService.getAll());
        model.addAttribute("trainings", trainingService.getAll());
        return "home";
    }
}