
import java.util.Scanner;

class bankaccount{
    private String accountHolder;
    private double balance;

    public String getAccountHolder() {
        return accountHolder;
    }
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    public double getBalance() {
        return balance;
    }

  public void deposit(double amount){
    
        if(amount > 0){
            balance = balance + amount;
        System.out.println("Deposited: " + amount+ " New Balance: " + balance);
        }
        else{
            System.out.println("Invalid amount");
        }
    }

  
  public void withdraw(double amount){
      if(amount > 0 && amount <= balance){
          balance = balance - amount;
          System.out.println("Withdrawn: " + amount+ " New Balance: " + balance);
      }
      else{
          System.out.println("Invalid withdraw amount");
      }
  }
}


public class Incapsulationdemo {
    
    public static void main(String[] args) {
        bankaccount obj = new bankaccount();
        obj.setAccountHolder("Ritik");
        System.out.println("Account Holder: " + obj.getAccountHolder());
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter amount to deposit: ");
       double depositAmount = sc.nextDouble();
       obj.deposit(depositAmount);
       System.out.print("Enter amount to withdraw: ");
       double withdrawAmount = sc.nextDouble();
       obj.withdraw(withdrawAmount);
    }
}
