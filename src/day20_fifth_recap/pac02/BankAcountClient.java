package day20_fifth_recap.pac02;

public class BankAcountClient {
    public static void main(String[] args) {

        BankAccount bankAccount1=new BankAccount();
        bankAccount1.accountHolder="munevver";
        bankAccount1.accountNumber=12345678L;
        System.out.println(bankAccount1);
        bankAccount1.deposit(1000);
        System.out.println(bankAccount1);
        bankAccount1.deposit(200);
        System.out.println(bankAccount1);
        bankAccount1.withdraw(1234);
        bankAccount1.withdraw(356);
        bankAccount1.withdraw(356);
        bankAccount1.withdraw(356);
        bankAccount1.withdraw(356);
        bankAccount1.deposit(100);
        bankAccount1.charge("su",23);
        bankAccount1.showBalance();



    }










}
