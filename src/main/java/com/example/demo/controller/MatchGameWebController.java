package com.example.demo.controller;

import com.example.demo.service.MatchGameService;
import com.example.demo.service.VenueService;
import com.example.demo.team.MatchGame;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/matches")
public class MatchGameWebController {

    private final MatchGameService matchService;
    private final VenueService venueService;

    public MatchGameWebController(MatchGameService matchService,
                                  VenueService venueService) {
        this.matchService = matchService;
        this.venueService = venueService;
    }

    @GetMapping
    public String showMatchList(Model model) {
        model.addAttribute("matches", matchService.getAll());
        return "matches";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("match", new MatchGame());
        model.addAttribute("venues", venueService.getByType("MATCH"));
        return "add-match";
    }

    @PostMapping("/save")
    public String saveMatch(@ModelAttribute("match") MatchGame match) {
        matchService.create(match);
        return "redirect:/ui/matches";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("match", matchService.getById(id));
        model.addAttribute("venues", venueService.getByType("MATCH"));
        return "edit-match";
    }

    @PostMapping("/update/{id}")
    public String updateMatch(@PathVariable("id") Long id,
                              @ModelAttribute("match") MatchGame match) {
        matchService.update(id, match);
        return "redirect:/ui/matches";
    }

    @GetMapping("/delete/{id}")
    public String deleteMatch(@PathVariable("id") Long id) {
        matchService.delete(id);
        return "redirect:/ui/matches";
    }
}
