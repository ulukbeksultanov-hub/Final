package com.example.demo.service;

import com.example.demo.team.Training;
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
import java.sql.Timestamp;
import java.util.List;

@Service
public class TrainingService {

    private final JdbcTemplate jdbcTemplate;

    public TrainingService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String SELECT_WITH_VENUE =
            "SELECT t.id, t.training_date, t.venue_id, v.name AS venue_name "
                    + "FROM training t JOIN venue v ON t.venue_id = v.id ";

    public List<Training> getAll() {
        List<Training> list = jdbcTemplate.query(
                SELECT_WITH_VENUE + "ORDER BY t.training_date",
                new BeanPropertyRowMapper<>(Training.class));
        for (Training t : list) {
            loadPlayers(t);
        }
        return list;
    }

    public Training getById(Long id) {
        List<Training> result = jdbcTemplate.query(
                SELECT_WITH_VENUE + "WHERE t.id = ?",
                new BeanPropertyRowMapper<>(Training.class), id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Training not found");
        }
        Training training = result.get(0);
        loadPlayers(training);
        return training;
    }

    // Загружает игроков тренировки из таблицы player_training (N:M)
    private void loadPlayers(Training training) {
        List<Long> ids = jdbcTemplate.queryForList(
                "SELECT player_id FROM player_training WHERE training_id = ?",
                Long.class, training.getId());
        List<String> names = jdbcTemplate.queryForList(
                "SELECT p.name FROM player p "
                        + "JOIN player_training pt ON p.id = pt.player_id "
                        + "WHERE pt.training_id = ? ORDER BY p.name",
                String.class, training.getId());
        training.setPlayerIds(ids);
        training.setPlayerNames(names);
    }

    @Transactional
    public Training create(Training training) {
        validate(training);
        String sql = "INSERT INTO training (training_date, venue_id) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);
            ps.setTimestamp(1, Timestamp.valueOf(training.getTrainingDate()));
            ps.setLong(2, training.getVenueId());
            return ps;
        }, keyHolder);
        training.setId(keyHolder.getKey().longValue());
        savePlayers(training);
        return training;
    }

    @Transactional
    public Training update(Long id, Training training) {
        validate(training);
        int rows = jdbcTemplate.update(
                "UPDATE training SET training_date = ?, venue_id = ? WHERE id = ?",
                Timestamp.valueOf(training.getTrainingDate()),
                training.getVenueId(), id);
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Training not found");
        }
        training.setId(id);
        jdbcTemplate.update("DELETE FROM player_training WHERE training_id = ?", id);
        savePlayers(training);
        return training;
    }

    @Transactional
    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM player_training WHERE training_id = ?", id);
        if (jdbcTemplate.update("DELETE FROM training WHERE id = ?", id) == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Training not found");
        }
    }

    // Записывает связи тренировка-игрок в таблицу player_training
    private void savePlayers(Training training) {
        if (training.getPlayerIds() == null) {
            return;
        }
        for (Long playerId : training.getPlayerIds()) {
            jdbcTemplate.update(
                    "INSERT INTO player_training (player_id, training_id) VALUES (?, ?)",
                    playerId, training.getId());
        }
    }

    // Business rules
    private void validate(Training training) {
        if (training.getTrainingDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Training date must be specified");
        }
        if (training.getVenueId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Venue must be specified");
        }
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM venue WHERE id = ? AND type = 'TRAINING'",
                Integer.class, training.getVenueId());
        if (count == null || count == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Trainings can only be held in a TRAINING venue");
        }
    }
}