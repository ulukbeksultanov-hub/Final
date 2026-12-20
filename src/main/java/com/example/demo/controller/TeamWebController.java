package com.example.demo.controller;

import com.example.demo.service.VolleyballTeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ui/teams")
public class TeamWebController {

    private final VolleyballTeamService teamService;

    public TeamWebController(VolleyballTeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public String showTeamList(Model model) {
        model.addAttribute("teams", teamService.getAll());
        return "teams";
    }
}
