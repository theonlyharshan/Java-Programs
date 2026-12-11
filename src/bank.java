class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn successfully.");
        }
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }
}

public class bank {
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount(1001, "Harshan", 5000);

        System.out.println("Account Number: " +
                           account.getAccountNumber());

        System.out.println("Account Holder: " +
                           account.getAccountHolderName());

        System.out.println("Balance: " +
                           account.getBalance());

        account.deposit(2000);
        account.withdraw(1500);

        System.out.println("\nUpdated Balance: " +
                           account.getBalance());

        account.withdraw(10000);
    }
}