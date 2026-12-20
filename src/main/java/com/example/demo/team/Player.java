package com.example.demo.team;

import java.util.Objects;

public class Player {
    private Long id;
    private String name;
    private int shirtNumber;
    private String position;
    private Long teamId;

    public Player() {
    }

    public Player(Long id, String name, int shirtNumber, String position, Long teamId) {
        this.id = id;
        this.name = name;
        this.shirtNumber = shirtNumber;
        this.position = position;
        this.teamId = teamId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getShirtNumber() { return shirtNumber; }
    public void setShirtNumber(int shirtNumber) { this.shirtNumber = shirtNumber; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(id, player.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Player{id=" + id + ", name='" + name + "', shirtNumber=" + shirtNumber
                + ", position='" + position + "', teamId=" + teamId + "}";
    }
}