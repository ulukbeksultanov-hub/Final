package com.example.demo.service;

import com.example.demo.team.Player;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Service
public class PlayerService {

    private final JdbcTemplate jdbcTemplate;

    public PlayerService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Get all players
    public List<Player> getAll() {
        String sql = "SELECT * FROM player";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Player.class));
    }

    // Get player by ID
    public Player getById(Long id) {
        String sql = "SELECT * FROM player WHERE id = ?";
        List<Player> result = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Player.class), id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Player not found");
        }
        return result.get(0);
    }

    // Get all players of one team
    public List<Player> getByTeamId(Long teamId) {
        String sql = "SELECT * FROM player WHERE team_id = ?";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Player.class), teamId);
    }

    // Create a new player
    @Transactional
    public Player create(Player player) {
        validate(player);
        String sql = "INSERT INTO player (name, shirt_number, position, team_id) "
                + "VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, player.getName());
            ps.setInt(2, player.getShirtNumber());
            ps.setString(3, player.getPosition());
            ps.setLong(4, player.getTeamId());
            return ps;
        }, keyHolder);
        player.setId(keyHolder.getKey().longValue());
        refreshPlayersCount(player.getTeamId());
        return player;
    }

    // Update an existing player
    @Transactional
    public Player update(Long id, Player player) {
        validate(player);
        Long oldTeamId = getById(id).getTeamId();
        String sql = "UPDATE player SET name = ?, shirt_number = ?, "
                + "position = ?, team_id = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql, player.getName(),
                player.getShirtNumber(), player.getPosition(),
                player.getTeamId(), id);
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Player not found");
        }
        player.setId(id);
        refreshPlayersCount(player.getTeamId());
        if (!oldTeamId.equals(player.getTeamId())) {
            refreshPlayersCount(oldTeamId);
        }
        return player;
    }

    // Delete a player
    @Transactional
    public void delete(Long id) {
        Player player = getById(id);
        jdbcTemplate.update("DELETE FROM player_training WHERE player_id = ?", id);
        jdbcTemplate.update("DELETE FROM player WHERE id = ?", id);
        refreshPlayersCount(player.getTeamId());
    }

    // Business rule: simple validation
    private void validate(Player player) {
        if (player.getName() == null || player.getName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Player name must not be empty");
        }
        if (player.getShirtNumber() < 1 || player.getShirtNumber() > 99) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Shirt number must be between 1 and 99");
        }
        if (player.getTeamId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Team must be specified");
        }
    }

    // Recalculates the number of players of a team from the player table
    private void refreshPlayersCount(Long teamId) {
        jdbcTemplate.update(
                "UPDATE volleyball_team SET players_count = "
                        + "(SELECT COUNT(*) FROM player WHERE team_id = ?) WHERE id = ?",
                teamId, teamId);
    }
}