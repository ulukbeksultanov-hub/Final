package com.example.demo.controller;

import com.example.demo.service.VenueService;
import com.example.demo.team.Venue;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/venues")
public class VenueWebController {

    private final VenueService venueService;

    public VenueWebController(VenueService venueService) {
        this.venueService = venueService;
    }

    @GetMapping
    public String showVenueList(Model model) {
        model.addAttribute("venues", venueService.getAll());
        return "venues";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("venue", new Venue());
        return "add-venue";
    }

    @PostMapping("/save")
    public String saveVenue(@ModelAttribute("venue") Venue venue) {
        venueService.create(venue);
        return "redirect:/ui/venues";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("venue", venueService.getById(id));
        return "edit-venue";
    }

    @PostMapping("/update/{id}")
    public String updateVenue(@PathVariable("id") Long id,
                              @ModelAttribute("venue") Venue venue) {
        venueService.update(id, venue);
        return "redirect:/ui/venues";
    }

    @GetMapping("/delete/{id}")
    public String deleteVenue(@PathVariable("id") Long id) {
        venueService.delete(id);
        return "redirect:/ui/venues";
    }
}