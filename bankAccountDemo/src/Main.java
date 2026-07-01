abstract class BankAccount {

    protected String accountHolder;
    protected double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Common method 
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: Rs" + amount);
        System.out.println("Current Balance: Rs" + balance);
    }

    // Common method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: Rs" + amount);
            System.out.println("Current Balance: Rs" + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Common method
    public void displayAccountInfo() {
        System.out.println("\nAccount Holder: " + accountHolder);
        System.out.println("Balance: Rs" + balance);
    }

    // Abstract method
    public abstract void calculateInterest();
}

// Savings Account
class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.05; // 5%
        System.out.println("Savings Account Interest (5%): Rs" + interest);
    }
}

// Current Account
class CurrentAccount extends BankAccount {

    public CurrentAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.02; // 2%
        System.out.println("Current Account Interest (2%): Rs" + interest);
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new SavingsAccount("Ram Sharma", 10000);
        BankAccount account2 = new CurrentAccount("Hari Khatri", 15000);

        System.out.println("===== Savings Account =====");
        account1.displayAccountInfo();
        account1.deposit(2000);
        account1.withdraw(1500);
        account1.calculateInterest();

        System.out.println("\n============================\n");

        System.out.println("===== Current Account =====");
        account2.displayAccountInfo();
        account2.deposit(5000);
        account2.withdraw(3000);
        account2.calculateInterest();
    }
}