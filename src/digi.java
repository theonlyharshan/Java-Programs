class DigitalWallet {
    private int walletId;
    private String customerName;
    private String mobileNumber;
    private double walletBalance;

    // Constructor
    DigitalWallet(int walletId, String customerName,
                  String mobileNumber, double walletBalance) {

        this.walletId = walletId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;

        if (walletBalance >= 0) {
            this.walletBalance = walletBalance;
        } else {
            this.walletBalance = 0;
        }
    }

    // Add money
    public void addMoney(double amount) {
        if (amount > 0) {
            walletBalance += amount;
            System.out.println("Money added successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Make payment
    public void makePayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
        } else if (amount > walletBalance) {
            System.out.println("Insufficient wallet balance.");
        } else {
            walletBalance -= amount;
            System.out.println("Payment successful.");
        }
    }

    // Getters
    public int getWalletId() {
        return walletId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public double getWalletBalance() {
        return walletBalance;
    }
}

public class digi {
    public static void main(String[] args) {

        DigitalWallet wallet = new DigitalWallet(
            101,
            "Harshan",
            "9876543210",
            2000
        );

        System.out.println("Wallet ID: " +
                           wallet.getWalletId());

        System.out.println("Customer Name: " +
                           wallet.getCustomerName());

        System.out.println("Mobile Number: " +
                           wallet.getMobileNumber());

        System.out.println("Balance: " +
                           wallet.getWalletBalance());

        wallet.addMoney(1000);
        wallet.makePayment(500);

        System.out.println("\nUpdated Balance: " +
                           wallet.getWalletBalance());

        wallet.makePayment(5000);
    }
}