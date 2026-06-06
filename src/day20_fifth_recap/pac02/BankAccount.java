package day20_fifth_recap.pac02;

public class BankAccount {
    public double balance;
    public String accountHolder;

    public long accountNumber;


    //hesaba para yatırma
    public void deposit(double amount) {
        balance=balance+amount;
        System.out.println(accountNumber+"no'lu hesabınıza"+amount+"yatırdınız");


     }
    //hesaptan para çekme

   public void withdraw(double amount){
      if (amount>balance){
          System.out.println("yetersiz bakiye");
      }else{
          balance=balance-amount;
          System.out.println("paranızı alın");
      }


   }
  //hesap bilgileri
   public void showBalance(){
       System.out.println("AccountHolder:"+accountHolder);
       System.out.println("AcoountNumber:"+accountNumber);
       System.out.println("Balance:"+ balance);


   }

    @Override
    public String toString() {
        return "BankAccount{" +
                "balance=" + balance +
                ", accountHolder='" + accountHolder + '\'' +
                ", accountNumber=" + accountNumber +
                '}';
    }

    //hesaptan harcama yapma
   public void charge(String item,double price){
     if (price>balance){
         System.out.println("yetersiz bakiye");
     }else {
         balance=balance-price;
         System.out.println("item ürününüzü alabilirsiniz");
     }


   }



}
