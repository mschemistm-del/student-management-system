package day47_oop_part7_polynorphizm.apps;

public class Distagram extends App implements HasVoiceChannel,PostPicture{
    //// App sınıfından türetildi ve iki farklı interface uygulandı
    //String name =getClass().getSimpleName(Distagram);
    public Distagram(String version, String name, String publisher, String logo) {
        // Super constructor çağrısı. Name direkt "Distagram" olarak gönderildi.
        super(version, "Distagram", "BORWSER", logo);
    }

    @Override
    public void download() {
        System.out.println("dowland pro our borovser");
    }
    // PostPicture interface'inden gelen metodun uygulanması
    public void PostPicture(){
        System.out.println("Posting a picture on Distagram...");

    }
    // HasVoiceChannel interface'inden gelen metodun uygulanması

}
