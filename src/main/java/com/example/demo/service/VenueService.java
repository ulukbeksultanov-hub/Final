package com.example.demo.service;

import com.example.demo.team.Venue;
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
public class VenueService {

    private final JdbcTemplate jdbcTemplate;

    public VenueService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Venue> getAll() {
        return jdbcTemplate.query("SELECT * FROM venue",
                new BeanPropertyRowMapper<>(Venue.class));
    }

    public Venue getById(Long id) {
        List<Venue> result = jdbcTemplate.query(
                "SELECT * FROM venue WHERE id = ?",
                new BeanPropertyRowMapper<>(Venue.class), id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Venue not found");
        }
        return result.get(0);
    }

    public Venue create(Venue venue) {
        validate(venue);
        String sql = "INSERT INTO venue (name, address, type) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, venue.getName());
            ps.setString(2, venue.getAddress());
            ps.setString(3, venue.getType());
            return ps;
        }, keyHolder);
        venue.setId(keyHolder.getKey().longValue());
        return venue;
    }

    public Venue update(Long id, Venue venue) {
        validate(venue);
        int rows = jdbcTemplate.update(
                "UPDATE venue SET name = ?, address = ?, type = ? WHERE id = ?",
                venue.getName(), venue.getAddress(), venue.getType(), id);
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Venue not found");
        }
        venue.setId(id);
        return venue;
    }

    // Business rule: a venue that is used by matches or trainings cannot be deleted
    public void delete(Long id) {
        Integer used = jdbcTemplate.queryForObject(
                "SELECT (SELECT COUNT(*) FROM match_game WHERE venue_id = ?) "
                        + "+ (SELECT COUNT(*) FROM training WHERE venue_id = ?)",
                Integer.class, id, id);
        if (used != null && used > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Venue is used by matches or trainings and cannot be deleted");
        }
        if (jdbcTemplate.update("DELETE FROM venue WHERE id = ?", id) == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Venue not found");
        }
    }

    // Business rule: validation
    private void validate(Venue venue) {
        if (venue.getName() == null || venue.getName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Venue name must not be empty");
        }
        if (!"TRAINING".equals(venue.getType()) && !"MATCH".equals(venue.getType())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Venue type must be TRAINING or MATCH");
        }
    }

    public List<Venue> getByType(String type) {
        return jdbcTemplate.query("SELECT * FROM venue WHERE type = ?",
                new BeanPropertyRowMapper<>(Venue.class), type);
    }
}