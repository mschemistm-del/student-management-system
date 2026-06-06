package day47_oop_part7_polynorphizm.apps;

public class Discord extends App{
    public Discord(String version, String name, String publisher, String logo) {
        super(version, "Discord", "İG HOLDİNG" +
                "", logo);
    }

    @Override
    public void download() {
        System.out.println("dowlond from appstore");

    }
}
