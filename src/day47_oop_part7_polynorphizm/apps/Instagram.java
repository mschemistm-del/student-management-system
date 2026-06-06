package day47_oop_part7_polynorphizm.apps;

public class Instagram extends App {

    public Instagram(String version, String logo) {
        super(version, "Instagram", "META", logo);
    }

    @Override
    public void download() {
        System.out.println("dowload from store");
    }
}
