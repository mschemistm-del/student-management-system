package on_my_own_cons.cons;

public class BankAccountMain {
    public static void main(String[] args) {

      BankAccount bankAccount1=new BankAccount(12345678,0.0);
      BankAccount bankAccount2=new BankAccount(98765431,2500.0);
      BankAccount bankAccount3=new BankAccount(12345678,100.0);

        System.out.println("bankAccount1="+bankAccount1.accountNumber);
        System.out.println("bankAccount1 balance="+bankAccount1.balance);


        System.out.println("bankAccount2="+bankAccount2.accountNumber);
        System.out.println("bankAccount2 balance="+bankAccount2.balance);

        System.out.println("bankAccount3="+bankAccount3.accountNumber);
        System.out.println("bankAccount3 balance="+bankAccount3.balance);
       bankAccount1.balance+=500.0;
       bankAccount2.balance-=200;


        System.out.println("bankAccount1 After deposit balance="+bankAccount1.balance);

        System.out.println("bankAccount2 After WithDraw balance="+bankAccount2.balance);
    }
}
