package com.example.soccermatch;

import java.io.Serializable;

public class Player implements SoccerEntity, Serializable {
    private String name;
    private String position;

    public Player(String name, String position) {
        if (name == null || position == null) throw new IllegalArgumentException("Invalid player data");
        this.name = name;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    @Override
    public String getDisplayName() {
        return name + " - " + position;
    }
}
