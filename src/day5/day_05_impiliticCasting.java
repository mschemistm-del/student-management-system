package day5;

public class day_05_impiliticCasting {
    public static void main(String[] args){

        int i=128;
        byte b=(byte) i;
        System.out.println(b);

        double gercekTutar=10.5;

        System.out.println(gercekTutar);

        int alinanMiktar=(int) gercekTutar;

        System.out.println(alinanMiktar+1);


    }
}
