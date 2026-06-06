package homeworks.hw02_password;

public class PasswordTest {
    public static void main(String[] args) {
       Password password=new Password();
        System.out.println("password = " + password);
               password.setUsername("munevver");
        System.out.println("password = " + password);
        System.out.println("password.getUsername() = " + password.getUsername("mun"));
password.setPassword("mun234");
        System.out.println("password.getPassword() = " + password.getPassword("munevver"));
    }

}
