package com.example.demo.controller;

import com.example.demo.team.VolleyballTeam;
import com.example.demo.service.VolleyballTeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class VolleyballTeamController {

    private final VolleyballTeamService teamService;

    public VolleyballTeamController(VolleyballTeamService teamService) {
        this.teamService = teamService;
    }

    // GET
    @GetMapping
    public List<VolleyballTeam> getAll() {
        return teamService.getAll();
    }

    // GET
    @GetMapping("/{id}")
    public VolleyballTeam getById(@PathVariable Long id) {
        return teamService.getById(id);
    }

    // POST
    @PostMapping
    public VolleyballTeam create(@RequestBody VolleyballTeam team) {
        return teamService.create(team);
    }

    // PUT
    @PutMapping("/{id}")
    public VolleyballTeam update(
            @PathVariable Long id,
            @RequestBody VolleyballTeam team) {
        return teamService.update(id, team);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        teamService.delete(id);
        return "Team deleted successfully";
    }
    // GET: Find teams by name
    @GetMapping("/search")
    public List<VolleyballTeam> findByName(@RequestParam String name) {
        return teamService.findByName(name);
    }
    @GetMapping("/search/coach")
    public List<VolleyballTeam> findByCoach(@RequestParam String coach) {
        return teamService.findByCoach(coach);
    }
}