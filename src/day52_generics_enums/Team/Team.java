package day52_generics_enums.Team;

import java.util.ArrayList;
import java.util.List;
//? extends Player
public class Team <T extends Player> {
    private String name;
    private List<T> players = new ArrayList<>(); // ✅ burada initialize et


    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Team{");
        sb.append("players=").append(players);
        sb.append(", name='").append(name).append('\'');
        sb.append('}');
        return sb.toString();
    }

    public Team(String name) {

        this.name = name;
    }

    public void add(T player) {
        players.add(player);

    }

    public T search(String name) {
        for (T player : players) {
            if (player instanceof BasketballPlayer) {

                if (((BasketballPlayer) player).equals(name)) {
                    return (T) player;

                }
            }
        }

   return null;
    }
}
