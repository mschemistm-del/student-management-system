package day52_generics_enums.Team;

public class FootballPlayer extends Player {
   public String name;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("FootballPlayer{");
        sb.append("name='").append(name).append('\'');
        sb.append('}');
        return sb.toString();
    }

    public FootballPlayer(String name) {
        super("nm");
        this.name = name;

    }
}
