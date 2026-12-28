package Encapsulation;

class BankAccounts{
private double balance;
public void deposite(int amount){
    balance += amount;
}
public void withdraw (int amount) {
    balance -= amount;

}
public double getBalance(){
    return balance;
}

}


public class Bank_Ac {
    public static void main(String[] args) {
        BankAccounts ba = new BankAccounts();
        ba.deposite(5000);
        ba.withdraw(4000);
        System.out.println("Available Balance: " + ba.getBalance());
    }
}
