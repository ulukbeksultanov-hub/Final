package com.example.demo.service;

import com.example.demo.team.MatchGame;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

@Service
public class MatchGameService {

    private final JdbcTemplate jdbcTemplate;

    public MatchGameService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String SELECT_WITH_VENUE =
            "SELECT m.id, m.match_date, m.opponent, m.venue_id, v.name AS venue_name "
                    + "FROM match_game m JOIN venue v ON m.venue_id = v.id ";

    public List<MatchGame> getAll() {
        return jdbcTemplate.query(SELECT_WITH_VENUE + "ORDER BY m.match_date",
                new BeanPropertyRowMapper<>(MatchGame.class));
    }

    public MatchGame getById(Long id) {
        List<MatchGame> result = jdbcTemplate.query(
                SELECT_WITH_VENUE + "WHERE m.id = ?",
                new BeanPropertyRowMapper<>(MatchGame.class), id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Match not found");
        }
        return result.get(0);
    }

    public MatchGame create(MatchGame match) {
        validate(match);
        String sql = "INSERT INTO match_game (match_date, opponent, venue_id) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);
            ps.setTimestamp(1, Timestamp.valueOf(match.getMatchDate()));
            ps.setString(2, match.getOpponent());
            ps.setLong(3, match.getVenueId());
            return ps;
        }, keyHolder);
        match.setId(keyHolder.getKey().longValue());
        return match;
    }

    public MatchGame update(Long id, MatchGame match) {
        validate(match);
        int rows = jdbcTemplate.update(
                "UPDATE match_game SET match_date = ?, opponent = ?, venue_id = ? WHERE id = ?",
                Timestamp.valueOf(match.getMatchDate()), match.getOpponent(),
                match.getVenueId(), id);
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Match not found");
        }
        match.setId(id);
        return match;
    }

    public void delete(Long id) {
        if (jdbcTemplate.update("DELETE FROM match_game WHERE id = ?", id) == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Match not found");
        }
    }

    // Business rules
    private void validate(MatchGame match) {
        if (match.getOpponent() == null || match.getOpponent().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Opponent must not be empty");
        }
        if (match.getMatchDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Match date must be specified");
        }
        if (match.getVenueId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Venue must be specified");
        }
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM venue WHERE id = ? AND type = 'MATCH'",
                Integer.class, match.getVenueId());
        if (count == null || count == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Matches can only be held in a MATCH venue");
        }
    }
}