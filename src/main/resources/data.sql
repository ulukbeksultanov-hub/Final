INSERT INTO volleyball_team (name, city, coach, players_count, status)
VALUES ('JTEKT Stings Aichi', 'Aichi', 'Koichiro Shimbo', 16, 'Active');

-- Venues
INSERT INTO venue (name, address, type) VALUES ('Okazaki Central Park Gymnasium', '1 Takaryuji-cho Toge, Okazaki, Aichi', 'MATCH');
INSERT INTO venue (name, address, type) VALUES ('Ookini Arena Maiko', 'Maishima, Osaka', 'MATCH');
INSERT INTO venue (name, address, type) VALUES ('Toyoda Gosei Memorial Gymnasium ENTRIO', '1-16-4 Shimotsu Kitayama, Inazawa, Aichi', 'MATCH');
INSERT INTO venue (name, address, type) VALUES ('JTEKT Stings training gym', 'Aichi', 'TRAINING');

-- Players (roster 2026-27)
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Yuto Fujinaka', 1, 'Outside Hitter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Kentaro Takahashi', 2, 'Middle Blocker', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Sayato Sakai', 3, 'Middle Blocker', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Shuto Kawaguchi', 4, 'Middle Blocker', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Yudai Kawahigashi', 6, 'Setter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Takuma Araki', 7, 'Libero', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Stephen Boyer', 9, 'Opposite Hitter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Kenya Fujinaka', 10, 'Outside Hitter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Judson Nunes', 11, 'Middle Blocker', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Naoya Fujiwara', 12, 'Outside Hitter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Mitsuki Demizu', 16, 'Outside Hitter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Issei Maeda', 17, 'Setter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Kazuyuki Takahashi', 21, 'Libero', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Daigo Iwamoto', 22, 'Middle Blocker', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Torey Defalco', 23, 'Outside Hitter', 1);
INSERT INTO player (name, shirt_number, position, team_id) VALUES ('Keihan Takahashi', 24, 'Opposite Hitter', 1);

-- Matches
INSERT INTO match_game (match_date, opponent, venue_id) VALUES ('2025-12-27 14:05:00', 'Hiroshima Thunders', 1);
INSERT INTO match_game (match_date, opponent, venue_id) VALUES ('2026-11-07 14:35:00', 'Wolfdogs Nagoya', 3);
INSERT INTO match_game (match_date, opponent, venue_id) VALUES ('2026-11-08 13:35:00', 'Wolfdogs Nagoya', 3);
INSERT INTO match_game (match_date, opponent, venue_id) VALUES ('2026-11-14 13:05:00', 'Suntory Sunbirds Osaka', 2);

-- Trainings (sample data)
INSERT INTO training (training_date, venue_id) VALUES ('2026-12-22 10:00:00', 4);
INSERT INTO training (training_date, venue_id) VALUES ('2026-12-24 10:00:00', 4);

-- Players in trainings (N:M)
INSERT INTO player_training (player_id, training_id) VALUES (1, 1);
INSERT INTO player_training (player_id, training_id) VALUES (2, 1);
INSERT INTO player_training (player_id, training_id) VALUES (5, 1);
INSERT INTO player_training (player_id, training_id) VALUES (7, 1);
INSERT INTO player_training (player_id, training_id) VALUES (13, 1);
INSERT INTO player_training (player_id, training_id) VALUES (15, 1);
INSERT INTO player_training (player_id, training_id) VALUES (3, 2);
INSERT INTO player_training (player_id, training_id) VALUES (4, 2);
INSERT INTO player_training (player_id, training_id) VALUES (9, 2);
INSERT INTO player_training (player_id, training_id) VALUES (12, 2);
INSERT INTO player_training (player_id, training_id) VALUES (14, 2);
INSERT INTO player_training (player_id, training_id) VALUES (16, 2);