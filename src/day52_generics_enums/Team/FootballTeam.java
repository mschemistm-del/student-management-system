package day52_generics_enums.Team;

import java.util.ArrayList;
import java.util.List;



    public class FootballTeam {
        private String teamName;
        private List<FootballPlayer> players = new ArrayList<>(); // ✅ initialize edildi

        public FootballTeam(String teamName) {
            this.teamName = teamName;
        }

        public boolean add(FootballPlayer player) {
            if (players.contains(player)) {
                return false;
            }
            players.add(player);
            return true;
        }

        @Override
        public String toString() {
            return "FootballTeam{name='" + teamName + "', players=" + players + "}";
        }
    }
