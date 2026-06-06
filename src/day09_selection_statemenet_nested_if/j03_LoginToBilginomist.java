package day09_selection_statemenet_nested_if;

public class j03_LoginToBilginomist {

    public static void main(String[] args) {
        String url="asyaaydinakademi";
        String username="admin";
        String password="1234";


        if (url=="asyaaydinakadem"){
            if (username=="admin" && password=="1234") {
                System.out.println("sisteme giriş başarılı");
            }else{
                System.out.println("şifreniz  ya da kullanıcı adınız yanlış");
            }
        }else{
            System.out.println("yanlış adreste olabilir misiniz?");
        }









    }


}
