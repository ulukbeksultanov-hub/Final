package com.example.demo.team;

public class VolleyballTeam {
    private Long id;
    private String name;
    private String city;
    private String coach;
    private int playersCount;
    private String status;

    public VolleyballTeam() {
    }

    public VolleyballTeam(Long id, String name, String city,
                          String coach, int playersCount, String status) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.coach = coach;
        this.playersCount = playersCount;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCoach() { return coach; }
    public void setCoach(String coach) { this.coach = coach; }

    public int getPlayersCount() { return playersCount; }
    public void setPlayersCount(int playersCount) { this.playersCount = playersCount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

