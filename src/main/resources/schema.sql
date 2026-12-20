CREATE TABLE IF NOT EXISTS volleyball_team (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    coach VARCHAR(255) NOT NULL,
    players_count INT NOT NULL,
    status VARCHAR(50) NOT NULL
);

CREATE TABLE venue (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(200),
    type VARCHAR(20) NOT NULL
);

CREATE TABLE player (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    shirt_number INT,
    position VARCHAR(50),
    team_id BIGINT NOT NULL,
    FOREIGN KEY (team_id) REFERENCES volleyball_team(id)
);

CREATE TABLE training (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    training_date TIMESTAMP NOT NULL,
    venue_id BIGINT NOT NULL,
    FOREIGN KEY (venue_id) REFERENCES venue(id)
);

CREATE TABLE player_training (
    player_id BIGINT NOT NULL,
    training_id BIGINT NOT NULL,
    PRIMARY KEY (player_id, training_id),
    FOREIGN KEY (player_id) REFERENCES player(id),
    FOREIGN KEY (training_id) REFERENCES training(id)
);

CREATE TABLE match_game (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    match_date TIMESTAMP NOT NULL,
    opponent VARCHAR(100) NOT NULL,
    venue_id BIGINT NOT NULL,
    FOREIGN KEY (venue_id) REFERENCES venue(id)
);
