package practices;

class Customber {

    private int accNo = 1221;
    private int balance = 2000;
    private int pin = 7890;
    int userPinNo;
    // withdraw() to withdraw a specific amount. check pin and then banalce for sufficient amount is the
    public void withdraw(int userPinNo, int amount){
        if(userPinNo == pin){
            if(amount>0 && amount<= balance){
                balance = balance - amount;
                System.out.println("Withdrawal successfull");
                System.out.println("Remaning Balance: " + balance);
            }
            else {
                System.out.println("insificient amount");
            }
        }else{
            System.out.println("Incorrect Pin");
        }
    }
    // deposite() to put money but amount should be only a positive value. show the remaining.

    public void deposit(int amount) {

        if (amount > 0) {

            balance = balance + amount;

            System.out.println("Deposit successful");
            System.out.println("Remaining Balance: " + balance);

        } else {
            System.out.println("Enter a positive amount");
        }
    }

    // Getter method
    public int getBalance() {
        return balance;
    }
}


public class main {

    public static void main(String[] args) {
        Customber c = new Customber();
        c.withdraw(7890, 2000);
        c.deposit(2500);  
        c.getBalance();

    }
}
