package day44_oob_oart5_abstraction.J04;

public  abstract class Manager {

    public void enterTime(){

        System.out.println("Lütfen saat 08:00'de giriş yapın.");

    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Manager{");
        sb.append('}');
        return sb.toString();
    }
}
