package day47_oop_part7_polynorphizm.apps;

public abstract class App {

    String version;
    String name;
    String publisher;
    String logo;

    public App(String version, String name, String publisher, String logo) {
        this.version = version;
        this.name = name;
        this.publisher = publisher;
        this.logo = logo;
    }

    public abstract void download();





}
