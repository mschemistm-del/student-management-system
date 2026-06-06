package day52_generics_enums.Team;

import java.util.ArrayList;
import java.util.List;

public class BasketballTeam {

    private List<BasketballPlayer> players= new ArrayList<>();

    public String name;

    // ✅ initialize edildi

    public BasketballTeam(String name) {
        this.players = players;
        this.name = name;
    }
    public  void add(BasketballPlayer player){
        players.add(player);
    }
}
