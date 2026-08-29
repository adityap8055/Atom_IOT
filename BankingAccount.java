public class BankAccount {

    private String accountNumber;
    private String bankName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String bankName, double balance) {
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Withdraw
    public boolean withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
            return true;
        } else {
            System.out.println("Insufficient balance!");
            return false;
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create BankAccount object
        BankAccount account =
                new BankAccount("123456", "SBI", 2000);

        // Display details
        System.out.println("Account Number: "
                + account.getAccountNumber());

        System.out.println("Bank Name: "
                + account.getBankName());

        System.out.println("Initial Balance: ₹"
                + account.getBalance());

        // Deposit
        account.deposit(500);

        // Withdraw
        account.withdraw(200);

        // Final balance
        System.out.println("Final Balance: ₹"
                + account.getBalance());
    }
}