package com.example.demo.controller;

import com.example.demo.service.PlayerService;
import com.example.demo.service.VolleyballTeamService;
import com.example.demo.team.Player;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/players")
public class PlayerWebController {

    private final PlayerService playerService;
    private final VolleyballTeamService teamService;

    public PlayerWebController(PlayerService playerService,
                               VolleyballTeamService teamService) {
        this.playerService = playerService;
        this.teamService = teamService;
    }

    @GetMapping
    public String showPlayerList(Model model) {
        model.addAttribute("players", playerService.getAll());
        return "players";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("player", new Player());
        model.addAttribute("teams", teamService.getAll());
        return "add-player";
    }

    @PostMapping("/save")
    public String savePlayer(@ModelAttribute("player") Player player) {
        playerService.create(player);
        return "redirect:/ui/players";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("player", playerService.getById(id));
        model.addAttribute("teams", teamService.getAll());
        return "edit-player";
    }

    @PostMapping("/update/{id}")
    public String updatePlayer(@PathVariable("id") Long id,
                               @ModelAttribute("player") Player player) {
        playerService.update(id, player);
        return "redirect:/ui/players";
    }

    @GetMapping("/delete/{id}")
    public String deletePlayer(@PathVariable("id") Long id) {
        playerService.delete(id);
        return "redirect:/ui/players";
    }
}