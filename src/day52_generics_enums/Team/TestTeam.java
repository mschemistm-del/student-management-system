package day52_generics_enums.Team;

public class TestTeam {

    public static void main(String[] args) {
        BasketballPlayer basketballPlayer = new BasketballPlayer("sml");
        BasketballTeam basketballTeam = new BasketballTeam("winners");
        basketballTeam.add(basketballPlayer);

        FootballPlayer footballPlayer=new FootballPlayer("semih");
        FootballTeam footballTeam=new FootballTeam("winner");


        Team<FootballPlayer> footballPlayerTeam = new Team<>("BİLGİ");
        footballPlayerTeam.add(footballPlayer);
        Team<BasketballPlayer> basketballPlayerTeam = new Team<>("winner");
        System.out.println(footballPlayerTeam);
        //car oyuncu olamaz, ondan iptal
        //Car car =new Car();
                //Team <Car> carTeam=new Team<>("araba");






    }








}
