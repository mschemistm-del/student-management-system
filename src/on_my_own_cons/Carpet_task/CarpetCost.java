package on_my_own_cons.Carpet_task;

public class CarpetCost {


    public CarpetCost(double v, double v1, int i) {
    }

    public static void main(String[] args) {
        Carpet mycarpet=new Carpet(12.0,7.1);
        CarpetCost mycarpetCost = new CarpetCost(12.0, 7.1, 8);

        System.out.println(mycarpet);
        System.out.println(mycarpetCost);
        System.out.println("Toplam Maliyet: " + mycarpet.getTotalCost());
        System.out.println("Odanın Alanı: " + mycarpet.getArea());

    }}
