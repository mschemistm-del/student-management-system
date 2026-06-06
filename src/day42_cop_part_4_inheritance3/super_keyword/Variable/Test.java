package day42_cop_part_4_inheritance3.super_keyword.Variable;

public class Test {
    public static void main(String[] args) {
        PrivateClient privateClient=new PrivateClient();
        System.out.println("privateClient.creditRate = " + privateClient.creditRate);
        System.out.println("privateClient.getNonPrivateClientRate() = " + privateClient.getNonPrivateClientRate());
    }

}
