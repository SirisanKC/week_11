package com.example.soccermatch;

import java.util.Arrays;
import java.util.List;

public class DataProvider {

    public static List<Team> getTeams() {
        return Arrays.asList(
                new Team("FC Barcelona",  "La Liga"),
                new Team("Manchester City", "Coach Pep"),
                new Team("Liverpool FC", "Coach Mourinho")
        );
    }

    public static List<Player> getPlayers() {
        return Arrays.asList(
                new Player("Lionel Messi", "Forward Striker"),
                new Player("Kevin De Bruyne", "Midfielder"),
                new Player("Luka Modric", "Midfielder"),
                new Player("Kylian Mbappé", "Forward"),
                new Player("Manuel Neuer", "Goalkeeper")
        );
    }

    public static List<Match> getMatches() {
        return Arrays.asList(
                new Match("Liverpool FC", "Manchester United", "2024-03-20"),
                new Match("Manchester City", "Liverpool FC", "2024-04-19"),
                new Match("Manchester United", "Manchester City", "2024-05-25")
        );
    }
}
