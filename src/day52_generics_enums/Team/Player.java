package day52_generics_enums.Team;

public abstract class Player {
    String name;

    public Player(String name) {
        this.name = name;


    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Player{");
        sb.append("name='").append(name).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
