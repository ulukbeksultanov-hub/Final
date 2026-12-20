package com.example.demo.service;

import com.example.demo.team.VolleyballTeam;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Service
public class VolleyballTeamService {

    private final JdbcTemplate jdbcTemplate;

    public VolleyballTeamService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Get all teams
    public List<VolleyballTeam> getAll() {
        String sql = "SELECT * FROM volleyball_team";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(VolleyballTeam.class));
    }

    // Get team by ID
    public VolleyballTeam getById(Long id) {
        String sql = "SELECT * FROM volleyball_team WHERE id = ?";
        List<VolleyballTeam> result = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(VolleyballTeam.class), id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Team not found");
        }
        return result.get(0);
    }

    // Create a new team
    public VolleyballTeam create(VolleyballTeam team) {
        String sql = "INSERT INTO volleyball_team "
                + "(name, city, coach, players_count, status) "
                + "VALUES (?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, team.getName());
            ps.setString(2, team.getCity());
            ps.setString(3, team.getCoach());
            ps.setInt(4, team.getPlayersCount());
            ps.setString(5, team.getStatus());
            return ps;
        }, keyHolder);
        team.setId(keyHolder.getKey().longValue());
        return team;
    }

    // Update an existing team
    public VolleyballTeam update(Long id, VolleyballTeam team) {
        String sql = "UPDATE volleyball_team SET name = ?, city = ?, "
                + "coach = ?, players_count = ?, status = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql, team.getName(), team.getCity(),
                team.getCoach(), team.getPlayersCount(), team.getStatus(), id);
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Team not found");
        }
        team.setId(id);
        return team;
    }

    // Delete a team
    public void delete(Long id) {
        String sql = "DELETE FROM volleyball_team WHERE id = ?";
        if (jdbcTemplate.update(sql, id) == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Team not found");
        }
    }
    // Find teams by name
    public List<VolleyballTeam> findByName(String name) {
        String sql = "SELECT * FROM volleyball_team WHERE LOWER(name) LIKE ?";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(VolleyballTeam.class),
                "%" + name.toLowerCase() + "%");
    }
    public List<VolleyballTeam> findByCoach(String coach) {
        String sql = "SELECT * FROM volleyball_team WHERE LOWER(coach) LIKE ?";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(VolleyballTeam.class),
                "%" + coach.toLowerCase() + "%");
    }
}

