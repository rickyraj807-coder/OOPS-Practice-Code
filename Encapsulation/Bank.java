
package Encapsulation;

class BankAccount {

    // Private instance variable
    private int balance;

    // Constructor to initialize balance
    BankAccount(int balance) {
        this.balance = balance;
    }

    // Setter method without parameter
    public void setBalance() {
        this.balance = 8000;
    }

    // Getter method to retrieve balance
    public int getBalance() {
        return balance;
    }
}

// Main class
public class Bank {

    public static void main(String[] args) {

        // Creating object and initializing balance
        BankAccount account = new BankAccount(5000);

        // Updating balance using setter
        account.setBalance();

        // Displaying updated balance
        System.out.println("Balance: " + account.getBalance());
    }
}
